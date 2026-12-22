package com.example.mypeepoapp

import com.example.mypeepoapp.model.PeepoFlavor
import com.example.mypeepoapp.viewmodel.PeepoViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class PeepoViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var viewModel: PeepoViewModel

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        viewModel = PeepoViewModel()
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun initialFlavor_isDefaultFirstFlavor() {
        val state = viewModel.uiState.value
        assertEquals("strawberry", state.selectedFlavor.id)
        assertEquals(0, state.totalPeeled)
    }

    @Test
    fun selectFlavor_updatesSelectedFlavor() {
        val grapeFlavor = PeepoFlavor.ALL_FLAVORS.first { it.id == "grape" }
        viewModel.selectFlavor(grapeFlavor)

        val state = viewModel.uiState.value
        assertEquals("grape", state.selectedFlavor.id)
        assertTrue(state.feedbackMessage.contains("รสองุ่น"))
    }

    @Test
    fun peelPeepo_incrementsTotalPeeledCount() = runTest {
        val initialCount = viewModel.uiState.value.totalPeeled

        viewModel.peelPeepo()
        advanceTimeBy(400) // advance past the 300ms delay in peelPeepo

        val state = viewModel.uiState.value
        assertEquals(initialCount + 1, state.totalPeeled)
        assertTrue(state.isLidPeeled)
    }

    @Test
    fun favoriteFlavor_returnsMostPeeledFlavor() = runTest {
        val grape = PeepoFlavor.ALL_FLAVORS.first { it.id == "grape" }

        viewModel.selectFlavor(grape)
        viewModel.peelPeepo()
        advanceTimeBy(400)

        viewModel.peelPeepo()
        advanceTimeBy(400)

        val favorite = viewModel.getFavoriteFlavor()
        assertNotNull(favorite)
        assertEquals("grape", favorite?.id)
    }

    @Test
    fun resetStats_clearsAllCounts() = runTest {
        viewModel.peelPeepo()
        advanceTimeBy(400)

        viewModel.resetStats()

        val state = viewModel.uiState.value
        assertEquals(0, state.totalPeeled)
        assertTrue(state.flavorPeeledCounts.isEmpty())
    }
}
