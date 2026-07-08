package com.example.collegeinfoapp.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController) {

    val drawerState = rememberDrawerState(DrawerValue.Closed)

    val scope = rememberCoroutineScope()

    val tabs = listOf(
        "Courses",
        "Faculty",
        "Events"
    )

    var selectedTab by remember {

        mutableStateOf(0)

    }

    ModalNavigationDrawer(

        drawerState = drawerState,

        drawerContent = {

            ModalDrawerSheet {

                Spacer(modifier = Modifier.height(20.dp))

                NavigationDrawerItem(
                    label = { Text("Home") },
                    selected = true,
                    onClick = {
                        scope.launch {
                            drawerState.close()
                        }
                    }
                )

                NavigationDrawerItem(
                    label = { Text("About") },
                    selected = false,
                    onClick = {
                        scope.launch {
                            drawerState.close()
                            navController.navigate("about")
                        }
                    }
                )

            }

        }

    ) {

        Scaffold(

            topBar = {

                TopAppBar(

                    title = {

                        Text("College App")

                    },

                    navigationIcon = {

                        IconButton(

                            onClick = {

                                scope.launch {

                                    drawerState.open()

                                }

                            }

                        ) {

                            Icon(Icons.Default.Menu, null)

                        }

                    }

                )

            }

        ) { padding ->

            Column(

                modifier = Modifier.padding(padding)

            ) {

                TabRow(

                    selectedTabIndex = selectedTab

                ) {

                    tabs.forEachIndexed { index, title ->

                        Tab(

                            selected = selectedTab == index,

                            onClick = {

                                selectedTab = index

                            },

                            text = {

                                Text(title)

                            }

                        )

                    }

                }

                when (selectedTab) {

                    0 -> CoursesScreen()

                    1 -> FacultyScreen()

                    2 -> EventsScreen()

                }

            }

        }

    }

}