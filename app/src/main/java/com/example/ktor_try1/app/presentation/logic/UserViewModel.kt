    package com.example.ktor_try1.app.presentation.logic

    import androidx.lifecycle.ViewModel
    import androidx.lifecycle.viewModelScope
    import com.example.ktor_try1.app.domain.use_case.GetUsersUseCase
    import com.example.ktor_try1.core.domain.NetworkResult
    import com.example.ktor_try1.core.presentation.util.toUiText
    import kotlinx.coroutines.channels.Channel
    import kotlinx.coroutines.flow.MutableStateFlow
    import kotlinx.coroutines.flow.asStateFlow
    import kotlinx.coroutines.flow.receiveAsFlow
    import kotlinx.coroutines.flow.update
    import kotlinx.coroutines.launch

    class UserViewModel(
        private val getUsersUseCase: GetUsersUseCase
    ) : ViewModel(){

        private val _state = MutableStateFlow(UserState())
        val state = _state.asStateFlow()
        private val _event = Channel<UserEvent>()
        val event = _event.receiveAsFlow()
        init {
            getUsers()
        }
        fun getUsers(){
        viewModelScope.launch {
            _state.update { it.copy(
                loading =true
            ) }
            when(val result = getUsersUseCase()) {

                is NetworkResult.Error -> {
                    _state.update { it.copy(loading = false) }
                    val errorMessage = result.error.toUiText()
                    _event.send(UserEvent.ShowError(errorMessage))
                }
                is NetworkResult.Success -> {

                    _state.update { it.copy(
                        user = result.data,
                        loading = false
                    ) }
                }
            }
        }
        }
    }