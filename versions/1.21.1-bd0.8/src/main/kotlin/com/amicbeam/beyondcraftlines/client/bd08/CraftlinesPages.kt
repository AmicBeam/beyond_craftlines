package com.amicbeam.beyondcraftlines.client.bd08

import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.runtime.Composable
import com.amicbeam.beyondcraftlines.common.network.OpenDashboardStatusMenuPayload
import com.amicbeam.beyondcraftlines.common.network.OpenOrderStatusMenuPayload
import com.wintercogs.beyonddimensions.api.ui.page.BdPage
import com.wintercogs.beyonddimensions.api.ui.page.BdPageContext
import com.wintercogs.beyonddimensions.api.ui.page.BdPageScope
import com.wintercogs.beyonddimensions.api.ui.page.BdPages
import com.wintercogs.beyonddimensions.client.ui.theme.Bd
import com.wintercogs.beyonddimensions.client.ui.kit.BdChip
import com.wintercogs.beyonddimensions.client.ui.theme.BdColors
import com.wintercogs.beyonddimensions.client.ui.kit.BdIcons
import com.wintercogs.beyonddimensions.common.menu.DimensionsNetMenu
import dev.compixel.ui.ore.display.OreText
import net.minecraft.network.chat.Component
import net.minecraft.resources.ResourceLocation
import net.neoforged.neoforge.network.PacketDistributor

/** Uses BD's supported extension API; actions run on the Minecraft thread. */
object CraftlinesPages {
    @JvmStatic
    fun register() {
        BdPages.register<DimensionsNetMenu>(
            ResourceLocation.fromNamespaceAndPath("beyond_craftlines", "status"),
            StatusPage,
        )
    }

    private object StatusPage : BdPage<DimensionsNetMenu> {
        override val icon = BdIcons.Crafting
        override fun title(context: BdPageContext<DimensionsNetMenu>) = Component.translatable("itemGroup.beyond_craftlines")

        @Composable
        override fun ColumnScope.Content(context: BdPageContext<DimensionsNetMenu>, scope: BdPageScope) {
            // The server validates the open network menu before switching to the status menu.
            BdChip(
                { scope.gameThread.post { PacketDistributor.sendToServer(OpenOrderStatusMenuPayload()) } },
                enabled = scope.shown,
            ) {
                OreText(
                    Component.translatable("tooltip.beyond_craftlines.open_crafting_status").string,
                    color = Bd.colors[BdColors.text],
                )
            }
            BdChip(
                { scope.gameThread.post { PacketDistributor.sendToServer(OpenDashboardStatusMenuPayload()) } },
                enabled = scope.shown,
            ) {
                OreText(
                    Component.translatable("tooltip.beyond_craftlines.open_dashboard_status").string,
                    color = Bd.colors[BdColors.text],
                )
            }
        }
    }
}
