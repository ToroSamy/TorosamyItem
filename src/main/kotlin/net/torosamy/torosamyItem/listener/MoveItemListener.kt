package net.torosamy.torosamyItem.listener

import net.torosamy.torosamyItem.api.TorosamyItemAPI
import net.torosamy.torosamyItem.utils.ConfigUtil
import org.bukkit.Material
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.inventory.InventoryClickEvent
import org.bukkit.event.inventory.InventoryDragEvent
import org.bukkit.event.inventory.InventoryMoveItemEvent
import org.bukkit.event.inventory.InventoryPickupItemEvent
import org.bukkit.event.inventory.InventoryType

class MoveItemListener : Listener {
    // 判断当前打开的容器是否属于黑名单容器
    private fun isBlackContainer(inventoryType: InventoryType): Boolean {
        if (inventoryType == InventoryType.CRAFTING) {
            return false
        }
        return ConfigUtil.mainConfig.blackContainer.contains(inventoryType.name)
    }

    // 阻止玩家在"黑名单容器"中点击/移动 Torosamy 物品
    @EventHandler
    fun onClickCurrent(event: InventoryClickEvent) {
        val item = event.currentItem ?: return

        if (item.type == Material.AIR) {
            return
        }

        if (!TorosamyItemAPI.isTorosamyItem(item)) {
            return
        }

        if (isBlackContainer(event.inventory.type)) {
            event.isCancelled = true
        }
    }

    // 阻止玩家把光标上拿着的 Torosamy 物品放进黑名单容器
    @EventHandler
    fun onClick(event: InventoryClickEvent) {
        val item = event.cursor

        if (item.type == Material.AIR) {
            return
        }

        if (!TorosamyItemAPI.isTorosamyItem(item)) {
            return
        }

        // 当前打开的容器类型在黑名单中则取消
        if (isBlackContainer(event.inventory.type)) {
            event.isCancelled = true
        }
    }

    // 阻止玩家通过拖拽把 Torosamy 物品放进黑名单容器
    @EventHandler
    fun onDrag(event: InventoryDragEvent) {
        val topInventory = event.view.topInventory

        if (!isBlackContainer(topInventory.type)) {
            return
        }

        if (event.rawSlots.none { it < topInventory.size }) {
            return
        }

        val isCustomItem = TorosamyItemAPI.isTorosamyItem(event.oldCursor) ||
            event.newItems.values.any { TorosamyItemAPI.isTorosamyItem(it) }

        if (isCustomItem) {
            event.isCancelled = true
        }
    }

    // 阻止漏斗等容器间转移 Torosamy 物品
    @EventHandler
    fun onInventoryMoveItem(event: InventoryMoveItemEvent) {
        if (!TorosamyItemAPI.isTorosamyItem(event.item)) {
            return
        }

        if (isBlackContainer(event.source.type) || isBlackContainer(event.destination.type)) {
            event.isCancelled = true
        }
    }

    // 阻止漏斗吸取 Torosamy 物品
    @EventHandler
    fun onHopperGetItem(event: InventoryPickupItemEvent) {
        val itemStack = event.item.itemStack

        if (!TorosamyItemAPI.isTorosamyItem(itemStack)) {
            return
        }

        if (ConfigUtil.mainConfig.blackContainer.contains("HOPPER")) {
            event.isCancelled = true
        }
    }
}