package net.torosamy.torosamyItem.pojo

import net.torosamy.torosamyCore.menu.MenuHolder
import net.torosamy.torosamyItem.api.TorosamyItemAPI
import net.torosamy.torosamyItem.utils.ConfigUtil
import org.bukkit.configuration.ConfigurationSection
import org.bukkit.entity.Player
import org.bukkit.event.inventory.InventoryClickEvent
import org.bukkit.event.inventory.InventoryCloseEvent

class Catalog : MenuHolder {
    private constructor(config: ConfigurationSection, catalogName: String) :
        super(catalogName, config.getString("title", ConfigUtil.langConfig.catalogTitle), 54, true) {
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

            val catalog = getMenu(catalogName, Catalog::class.java) ?: return Catalog(config, catalogName)

            return catalog
        }
    }
}