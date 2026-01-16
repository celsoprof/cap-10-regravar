package br.com.fiap.meuimc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import br.com.fiap.meuimc.dao.ImcDb
import br.com.fiap.meuimc.factory.TelaInicialViewModelFactory
import br.com.fiap.meuimc.repository.PesagemRepository
import br.com.fiap.meuimc.ui.screens.TelaInicial
import br.com.fiap.meuimc.ui.screens.TelaInicialViewModel
import br.com.fiap.meuimc.ui.theme.MeuIMCTheme

class MainActivity : ComponentActivity() {

    private val viewModel: TelaInicialViewModel by viewModels {
        TelaInicialViewModelFactory(
            repository = PesagemRepository(
                pesagemDao = ImcDb
                    .getDatabase(context = this)
                    .pesagemDao()
            )
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MeuIMCTheme {
                TelaInicial(viewModel = viewModel)
            }
        }
    }
}
