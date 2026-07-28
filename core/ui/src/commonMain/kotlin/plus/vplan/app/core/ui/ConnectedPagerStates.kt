package plus.vplan.app.core.ui

import androidx.compose.foundation.interaction.collectIsDraggedAsState
import androidx.compose.foundation.pager.PagerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue

@Composable
fun <T> ConnectedPagerStates(
    vararg pagerStates: Pair<PagerState, T>,
    lastPagerInteractionKey: MutableState<T?>,
) {
    require(pagerStates.isNotEmpty()) { "At least one pager state must be supplied" }
    require(pagerStates.all { (pager, _) -> pager.pageCount == pagerStates[0].first.pageCount }) { "All pager states must share the same number of pages" }
    pagerStates.forEach { (state, key) ->
        val isUserDraggingThisState by state.interactionSource.collectIsDraggedAsState()
        LaunchedEffect(isUserDraggingThisState) {
            lastPagerInteractionKey.value = key
        }

        LaunchedEffect(state.currentPageOffsetFraction) {
            if (lastPagerInteractionKey.value != key) return@LaunchedEffect
            pagerStates
                .filterNot { it.second == key }
                .also { println("Updating ${it.joinToString { it.second.toString() }} to ${state.currentPageOffsetFraction}") }
                .forEach { it.first.scrollToPage(
                    state.currentPage,
                    state.currentPageOffsetFraction
                ) }
        }
    }
}