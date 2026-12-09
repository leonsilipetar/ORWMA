package com.example.lv7

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

private object Routes {
    const val TASK_LIST = "task_list"
    const val TASK_DETAILS = "task_details/{taskId}"

    fun taskDetails(taskId: Int) = "task_details/$taskId"
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.TASK_LIST
    ) {
        composable(route = Routes.TASK_LIST) {
            TaskListScreen(
                onTaskClick = { task ->
                    navController.navigate(Routes.taskDetails(task.id))
                }
            )
        }

        composable(
            route = Routes.TASK_DETAILS,
            arguments = listOf(navArgument("taskId") { type = NavType.IntType })
        ) { backStackEntry ->
            val taskId = backStackEntry.arguments?.getInt("taskId") ?: return@composable
            val task = allTasks.find { it.id == taskId } ?: return@composable

            TaskDetailsScreen(
                task = task,
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}