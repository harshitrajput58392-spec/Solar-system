package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material.icons.outlined.RecordVoiceOver
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.RecordVoiceOver
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.SolarSystemCatalog
import com.example.ui.AstroKidsViewModel
import com.example.ui.screens.ExploreScreen
import com.example.ui.screens.PlanetDetailScreen
import com.example.ui.screens.QuizScreen
import com.example.ui.screens.VoiceStudioScreen
import com.example.ui.theme.AstroKidsTheme
import com.example.ui.theme.CosmicAbyss
import com.example.ui.theme.CosmicCard
import com.example.ui.theme.CosmicNight
import com.example.ui.theme.CosmicOutlineSoft
import com.example.ui.theme.CreamText
import com.example.ui.theme.MistText
import com.example.ui.theme.StarlightGold
import com.example.ui.theme.StarlightGoldDark

private const val ROUTE_EXPLORE = "explore"
private const val ROUTE_PLANET = "planet/{planetId}"
private const val ROUTE_QUIZ = "quiz"
private const val ROUTE_STUDIO = "studio"

private data class BottomNavTab(
    val route: String,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

private val mainTabs = listOf(
    BottomNavTab(
        route = ROUTE_EXPLORE,
        labelRes = R.string.nav_explore,
        selectedIcon = Icons.Rounded.Explore,
        unselectedIcon = Icons.Outlined.Explore,
        testTag = "nav_explore"
    ),
    BottomNavTab(
        route = ROUTE_QUIZ,
        labelRes = R.string.nav_quiz,
        selectedIcon = Icons.Rounded.Quiz,
        unselectedIcon = Icons.Outlined.Quiz,
        testTag = "nav_quiz"
    ),
    BottomNavTab(
        route = ROUTE_STUDIO,
        labelRes = R.string.nav_studio,
        selectedIcon = Icons.Rounded.RecordVoiceOver,
        unselectedIcon = Icons.Outlined.RecordVoiceOver,
        testTag = "nav_studio"
    )
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(CosmicNight.toArgb()),
            navigationBarStyle = SystemBarStyle.dark(CosmicAbyss.toArgb())
        )
        setContent {
            AstroKidsTheme {
                AstroKidsApp()
            }
        }
    }
}

@Composable
private fun AstroKidsApp(
    viewModel: AstroKidsViewModel = viewModel()
) {
    val navController = rememberNavController()
    val progress by viewModel.progress.collectAsStateWithLifecycle()
    val voiceState by viewModel.voiceState.collectAsStateWithLifecycle()
    val quizState by viewModel.quizState.collectAsStateWithLifecycle()
    val newlyDiscoveredId by viewModel.newlyDiscoveredPlanetId.collectAsStateWithLifecycle()

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val showChrome = currentRoute in mainTabs.map { it.route }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(CosmicNight)
    ) {
        val useRail = maxWidth >= 840.dp

        if (useRail) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .windowInsetsPadding(WindowInsets.safeDrawing)
            ) {
                if (showChrome) {
                    NavigationRail(
                        containerColor = CosmicAbyss,
                        modifier = Modifier.fillMaxHeight()
                    ) {
                        mainTabs.forEach { tab ->
                            val selected = backStackEntry?.destination?.hierarchy?.any { it.route == tab.route } == true
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateToTab(navController, tab.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = stringResource(tab.labelRes)
                                    )
                                },
                                label = { Text(stringResource(tab.labelRes)) },
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = StarlightGoldDark,
                                    selectedTextColor = StarlightGold,
                                    indicatorColor = StarlightGold,
                                    unselectedIconColor = MistText,
                                    unselectedTextColor = MistText
                                ),
                                modifier = Modifier.testTag(tab.testTag)
                            )
                        }
                    }
                }
                AppNavHost(
                    navController = navController,
                    viewModel = viewModel,
                    progress = progress,
                    voiceState = voiceState,
                    quizState = quizState,
                    newlyDiscoveredId = newlyDiscoveredId,
                    modifier = Modifier.weight(1f)
                )
            }
        } else {
            Scaffold(
                containerColor = CosmicNight,
                contentWindowInsets = WindowInsets.safeDrawing,
                bottomBar = {
                    if (showChrome) {
                        NavigationBar(
                            containerColor = CosmicAbyss.copy(alpha = 0.96f),
                            tonalElevation = 8.dp,
                            windowInsets = WindowInsets.navigationBars,
                            modifier = Modifier
                                .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
                                .border(
                                    width = 1.dp,
                                    color = CosmicOutlineSoft,
                                    shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
                                )
                        ) {
                            mainTabs.forEach { tab ->
                                val selected = backStackEntry?.destination?.hierarchy?.any { it.route == tab.route } == true
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { navigateToTab(navController, tab.route) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                            contentDescription = stringResource(tab.labelRes)
                                        )
                                    },
                                    label = {
                                        Text(
                                            text = stringResource(tab.labelRes),
                                            style = MaterialTheme.typography.labelMedium
                                        )
                                    },
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = StarlightGoldDark,
                                        selectedTextColor = StarlightGold,
                                        indicatorColor = StarlightGold,
                                        unselectedIconColor = MistText,
                                        unselectedTextColor = MistText
                                    ),
                                    modifier = Modifier.testTag(tab.testTag)
                                )
                            }
                        }
                    }
                }
            ) { innerPadding ->
                Box(modifier = Modifier.padding(innerPadding)) {
                    AppNavHost(
                        navController = navController,
                        viewModel = viewModel,
                        progress = progress,
                        voiceState = voiceState,
                        quizState = quizState,
                        newlyDiscoveredId = newlyDiscoveredId,
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }
    }
}

private fun navigateToTab(navController: NavHostController, route: String) {
    navController.navigate(route) {
        popUpTo(navController.graph.findStartDestination().id) {
            saveState = true
        }
        launchSingleTop = true
        restoreState = true
    }
}

@Composable
private fun AppNavHost(
    navController: NavHostController,
    viewModel: AstroKidsViewModel,
    progress: com.example.data.AppProgress,
    voiceState: com.example.voice.VoiceUiState,
    quizState: com.example.ui.QuizSessionState,
    newlyDiscoveredId: String?,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = ROUTE_EXPLORE,
        modifier = modifier,
        enterTransition = { fadeIn(tween(220)) },
        exitTransition = { fadeOut(tween(180)) }
    ) {
        composable(ROUTE_EXPLORE) {
            ExploreScreen(
                bodies = viewModel.allBodies,
                progress = progress,
                voiceState = voiceState,
                onPlanetSelected = { body ->
                    navController.navigate("planet/${body.id}")
                },
                onQuickListen = { body -> viewModel.speakQuickPreview(body) },
                onHearWelcome = { viewModel.speakWelcome() },
                onStopVoice = { viewModel.stopSpeaking() },
                onCycleVoice = { viewModel.cycleVoicePreset() }
            )
        }

        composable(
            route = ROUTE_PLANET,
            arguments = listOf(navArgument("planetId") { type = NavType.StringType }),
            enterTransition = {
                slideIntoContainer(AnimatedContentTransitionScope.SlideDirection.Left, tween(260)) + fadeIn(tween(220))
            },
            exitTransition = {
                slideOutOfContainer(AnimatedContentTransitionScope.SlideDirection.Right, tween(240)) + fadeOut(tween(180))
            }
        ) { entry ->
            val planetId = entry.arguments?.getString("planetId") ?: "earth"
            val body = SolarSystemCatalog.findById(planetId)
            val idx = viewModel.allBodies.indexOfFirst { it.id == body.id }

            PlanetDetailScreen(
                body = body,
                progress = progress,
                voiceState = voiceState,
                showDiscoveryBanner = newlyDiscoveredId == body.id,
                hasPrevious = idx > 0,
                hasNext = idx in 0 until viewModel.allBodies.lastIndex,
                onBack = {
                    viewModel.stopSpeaking()
                    navController.popBackStack()
                },
                onOpened = { viewModel.onPlanetOpened(body) },
                onDismissDiscovery = { viewModel.clearDiscoveryBanner() },
                onPlanetTapHello = { viewModel.speakPlanetHello(body) },
                onReadStory = { viewModel.speakPlanetStory(body) },
                onReadSingleParagraph = { pIdx -> viewModel.speakSingleStoryParagraph(body, pIdx) },
                onReadFact = { fact -> viewModel.speakFact(fact) },
                onReadAllFacts = { viewModel.speakAllFacts(body) },
                onReadStat = { stat, sIdx -> viewModel.speakStat(stat, body.id, sIdx) },
                onStopVoice = { viewModel.stopSpeaking() },
                onSpeedSelected = { viewModel.selectSpeed(it) },
                onCycleVoice = { viewModel.cycleVoicePreset() },
                onPreviousWorld = {
                    if (idx > 0) {
                        val prev = viewModel.allBodies[idx - 1]
                        navController.navigate("planet/${prev.id}") {
                            popUpTo(ROUTE_PLANET) { inclusive = true }
                        }
                    }
                },
                onNextWorld = {
                    if (idx in 0 until viewModel.allBodies.lastIndex) {
                        val next = viewModel.allBodies[idx + 1]
                        navController.navigate("planet/${next.id}") {
                            popUpTo(ROUTE_PLANET) { inclusive = true }
                        }
                    }
                }
            )
        }

        composable(ROUTE_QUIZ) {
            QuizScreen(
                quizState = quizState,
                progress = progress,
                voiceState = voiceState,
                onTopicSelected = { viewModel.selectQuizTopic(it) },
                onStartQuiz = { viewModel.startQuiz(it) },
                onRepeatQuestion = { viewModel.repeatQuizQuestion() },
                onSelectOption = { viewModel.submitQuizAnswer(it) },
                onNextQuestion = { viewModel.nextQuizQuestion() }
            )
        }

        composable(ROUTE_STUDIO) {
            VoiceStudioScreen(
                progress = progress,
                voiceState = voiceState,
                onSelectPreset = { viewModel.selectVoicePreset(it) },
                onSelectSpeed = { viewModel.selectSpeed(it) },
                onToggleAutoRead = { viewModel.toggleAutoRead(it) },
                onSelectDeviceVoice = { viewModel.selectDeviceVoice(it) },
                onTestVoice = { viewModel.testCurrentVoice() },
                onResetProgress = { viewModel.resetProgress() }
            )
        }
    }
}
