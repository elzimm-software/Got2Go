package com.elzimm.got2go

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.elzimm.got2go.database.AppDatabase
import com.elzimm.got2go.database.StudentRepository
import com.elzimm.got2go.ui.Edit
import com.elzimm.got2go.ui.EditScreen
import com.elzimm.got2go.ui.Home
import com.elzimm.got2go.ui.HomeScreen
import com.elzimm.got2go.ui.theme.Got2GoTheme
import com.elzimm.got2go.viewmodel.SortDirViewModel
import com.elzimm.got2go.viewmodel.SortTypeViewModel
import com.elzimm.got2go.viewmodel.StudentViewModel
import com.elzimm.got2go.viewmodel.StudentViewModelFactory

class MainActivity : ComponentActivity() {
    private lateinit var studentViewModel: StudentViewModel
    private lateinit var sortDirViewModel: SortDirViewModel
    private lateinit var sortTypeViewModel: SortTypeViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val studentDao = AppDatabase.getDatabase(application).studentDAO()
        val studentRepository = StudentRepository(studentDao)
        setContent {
            Got2GoTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    sortDirViewModel = viewModel()
                    sortTypeViewModel = viewModel()
                    studentViewModel = viewModel(
                        factory = StudentViewModelFactory(studentRepository)
                    )
                    val navController = rememberNavController()
                    NavHost(navController, startDestination = Home) {
                        composable<Home> {
                            HomeScreen(
                                sortDirViewModel = sortDirViewModel,
                                sortTypeViewModel = sortTypeViewModel,
                                studentViewModel = studentViewModel,
                                onNavigateToEditScreen = { navController.navigate(route = Edit) }
                            )
                        }
                        composable<Edit> {
                            EditScreen(
                                sortDirViewModel = sortDirViewModel,
                                sortTypeViewModel = sortTypeViewModel,
                                studentViewModel = studentViewModel,
                                onNavigateToHomeScreen = { navController.navigate(route = Home) }
                            )
                        }
                    }
                }
            }
        }
    }
}
