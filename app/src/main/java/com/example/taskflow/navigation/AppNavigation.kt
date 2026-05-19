package com.example.taskflow.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.taskflow.ui.theme.screen.DetailScreen
import com.example.taskflow.ui.theme.screen.EditScreen
import com.example.taskflow.ui.theme.screen.ListScreen
import com.example.taskflow.viewmodel.TaskViewModel

object Routes {
    const val LIST = "list"
    const val DETAIL = "detail/{taskId}"
    const val EDIT = "edit/{taskId}"

    fun detail(taskId: Int) = "detail/$taskId"
    fun edit(taskId: Int) = "edit/$taskId"
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val taskViewModel: TaskViewModel = viewModel()

    NavHost(navController = navController, startDestination = Routes.LIST) {
        composable(Routes.LIST) {
            ListScreen(
                taskViewModel = taskViewModel,
                onOpen = { id -> navController.navigate(Routes.detail(id)) },
                onCreate = { navController.navigate(Routes.edit(-1)) }
            )
        }

        composable(
            route = Routes.DETAIL,
            arguments = listOf(navArgument("taskId") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("taskId") ?: -1
            DetailScreen(
                taskId = id,
                taskViewModel = taskViewModel,
                onEdit = { navController.navigate(Routes.edit(id)) },
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Routes.EDIT,
            arguments = listOf(navArgument("taskId") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("taskId") ?: -1
            EditScreen(
                taskId = id,
                taskViewModel = taskViewModel,
                onDone = { navController.popBackStack() },
                onCancel = { navController.popBackStack() }
            )
        }
    }
}

