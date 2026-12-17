package net.torosamy.torosamyItem.pojo

import net.torosamy.torosamyCore.menu.MenuHolder
import net.torosamy.torosamyItem.api.TorosamyItemAPI
import net.torosamy.torosamyItem.utils.ConfigUtil
import org.bukkit.configuration.ConfigurationSection
import org.bukkit.entity.Player
import org.bukkit.event.inventory.InventoryClickEvent
import org.bukkit.event.inventory.InventoryCloseEvent

class Catalog : MenuHolder {
    private constructor(config: ConfigurationSection, catalogName: String, size: Int) :
        super(catalogName, config.getString("title", ConfigUtil.langConfig.catalogTitle), size, true) {
        register(false)
    }

    override fun handleClick(event: InventoryClickEvent, player: Player) {
        if (player.isOp) {
            val item = inventory.getItem(event.slot)
            if (item != null && TorosamyItemAPI.isTorosamyItem(item)) {
                player.inventory.addItem(item)
            }
        }

        if (event.isLeftClick) {
            runLeftScript(player, event.slot)
            return
        }

        if (event.isRightClick) {
            runRightScript( player, event.slot)
            return
        }
    }

    override fun handleCloseGUI(event: InventoryCloseEvent, player: Player) {
        return
    }

    companion object {
        fun get(config: ConfigurationSection): Catalog? {
            val catalogName = config.getString("catalog-name", null) ?: return null

            val rawSize = config.getInt("size", 54)
            val size = if (rawSize in 1..54) rawSize else 54

            val catalog = getMenu(catalogName, Catalog::class.java) ?: return Catalog(config, catalogName, size)

            return catalog
        }
    }
}