package com.example.ktor_try1.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ktor_try1.app.presentation.logic.UserEvent
import com.example.ktor_try1.app.presentation.logic.UserViewModel
import com.example.ktor_try1.core.presentation.util.ObserveAsEvents
import com.example.ktor_try1.core.presentation.util.ToastUtils
import com.example.ktor_try1.core.ui.theme.Ktor_try1Theme
import org.koin.androidx.compose.koinViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Ktor_try1Theme {
                val viewModel = koinViewModel<UserViewModel>()

                // نشغل الشاشة ونمرر لها الـ ViewModel
                UserScreen(viewModel = viewModel)
            }
        }
    }
}

@Composable
fun UserScreen(viewModel: UserViewModel) {
    // 1. مراقبة الـ State
    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current

    // 2. مراقبة الأحداث (مثل الأخطاء)
    ObserveAsEvents(flow = viewModel.event) { event ->
        when (event) {
            is UserEvent.ShowError -> {
                // تحويل الرسالة إلى نص وعرضها كـ Toast
                ToastUtils.showToast(context, event.error.asString(context))
            }
        }
    }

    // 3. بناء الواجهة
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        if (state.loading) {
            CircularProgressIndicator()
        } else {
            LazyColumn(modifier = Modifier.fillMaxSize()) {
                // استخدمنا state.user لأنك أسميت المتغير بهذا الاسم في UserState
                items(state.user) { currentUser ->
                    Text(
                        text = currentUser.name,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    )
                }
            }
        }
    }
}