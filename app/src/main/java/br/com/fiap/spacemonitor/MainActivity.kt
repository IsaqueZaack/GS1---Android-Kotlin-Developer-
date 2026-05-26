package br.com.fiap.spacemonitor

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import br.com.fiap.spacemonitor.screens.AboutScreen
import br.com.fiap.spacemonitor.screens.DetailScreen
import br.com.fiap.spacemonitor.screens.EventsScreen
import br.com.fiap.spacemonitor.screens.HomeScreen
import br.com.fiap.spacemonitor.screens.SatellitesScreen
import br.com.fiap.spacemonitor.ui.theme.SpaceMonitorTheme
import br.com.fiap.spacemonitor.viewmodel.SpaceViewModel

/**
 * Ponto de entrada principal — Space Monitor
 *
 * Padrão de navegação aprendido em aula (navigation-between-screens):
 * - NavHost com NavController ✅
 * - 4 rotas principais + 1 com argumento ✅
 * - ViewModel compartilhado entre telas via by viewModels() ✅
 *
 * Telas:
 * 1. home         → HomeScreen (tela inicial com identidade visual)
 * 2. satellites   → SatellitesScreen (lista + filtros)
 * 3. detail/{id}  → DetailScreen (detalhes + telemetria)
 * 4. events       → EventsScreen (eventos espaciais)
 * 5. about        → AboutScreen (sobre o projeto)
 */
class MainActivity : ComponentActivity() {

    // ViewModel compartilhado entre todas as telas — sobrevive a rotações
    private val viewModel: SpaceViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SpaceMonitorTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    val navController = rememberNavController()

                    NavHost(
                        navController = navController,
                        startDestination = "home"
                    ) {

                        // ── Tela 1: Home ──────────────────────────────
                        composable(route = "home") {
                            HomeScreen(
                                navController = navController,
                                viewModel = viewModel
                            )
                        }

                        // ── Tela 2: Lista de Satélites ────────────────
                        composable(route = "satellites") {
                            SatellitesScreen(
                                navController = navController,
                                viewModel = viewModel
                            )
                        }

                        // ── Tela 3: Detalhes do Satélite (com argumento)
                        composable(
                            route = "detail/{satelliteId}",
                            arguments = listOf(
                                navArgument("satelliteId") { type = NavType.IntType }
                            )
                        ) { backStackEntry ->
                            val satelliteId = backStackEntry.arguments?.getInt("satelliteId") ?: 1
                            DetailScreen(
                                navController = navController,
                                viewModel = viewModel,
                                satelliteId = satelliteId
                            )
                        }

                        // ── Tela 4: Eventos Espaciais ─────────────────
                        composable(route = "events") {
                            EventsScreen(
                                navController = navController,
                                viewModel = viewModel
                            )
                        }

                        // ── Tela 5: Sobre o Projeto ───────────────────
                        composable(route = "about") {
                            AboutScreen(
                                navController = navController
                            )
                        }
                    }
                }
            }
        }
    }
}
