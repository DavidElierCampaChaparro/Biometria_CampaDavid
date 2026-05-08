package campa.david.biometrics_campadavid

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import campa.david.biometrics_campadavid.datastore.DataStoreManager
import campa.david.biometrics_campadavid.screens.HomeScreen
import campa.david.biometrics_campadavid.screens.LoginScreen
import campa.david.biometrics_campadavid.ui.theme.Biometrics_CampaDavidTheme
import campa.david.biometrics_campadavid.viemodels.LoginViewMovel

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val dataStoreManager = DataStoreManager(this)
        val viewModel = LoginViewMovel(dataStoreManager)
        
        enableEdgeToEdge()
        setContent {
            Biometrics_CampaDavidTheme {
                val isLoggedIn by viewModel.isLoggedIn.collectAsState(initial = false)
                
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    if (isLoggedIn) {
                        HomeScreen(viewModel)
                    } else {
                        LoginScreen(innerPadding, this, viewModel)
                    }
                }
            }
        }
    }
}
