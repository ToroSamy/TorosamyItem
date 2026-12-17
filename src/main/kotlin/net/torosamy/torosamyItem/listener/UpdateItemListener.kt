package net.torosamy.torosamyItem.listener


import net.torosamy.torosamyCore.api.TorosamyCoreAPI
import net.torosamy.torosamyCore.utils.MessageUtil
import net.torosamy.torosamyCore.utils.NbtUtil
import net.torosamy.torosamyItem.api.TorosamyItemAPI
import net.torosamy.torosamyItem.utils.ConfigUtil
import org.bukkit.Bukkit
import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.player.PlayerItemHeldEvent
import org.bukkit.inventory.ItemStack


class UpdateItemListener : Listener {
    @EventHandler
    fun onPlayerItemHeld(event: PlayerItemHeldEvent) {
        val oldItem: ItemStack = event.player.inventory.getItem(event.newSlot) ?: return

        val displayName = TorosamyCoreAPI.getDisplayName(oldItem)

        if (!TorosamyItemAPI.isTorosamyItem(oldItem)) {
            return
        }

        val customItem = TorosamyItemAPI.getCustomItem(oldItem)

        if (customItem == null) {
            if (ConfigUtil.mainConfig.removeUnloadItem) {
                sendRemoveMessage(event.player, displayName)
                oldItem.amount = 0
            }
            return
        }

        if (!TorosamyCoreAPI.runScripts(event.player, customItem.disappear)) {
            sendRemoveMessage(event.player, displayName)
            oldItem.amount = 0
            return
        }

        if(!customItem.update) {
            return
        }

        val oldHashCode = NbtUtil.getInteger(oldItem, TorosamyItemAPI.TOROSAMY_HASH_CODE_KEY)

        if(customItem.hashCode == oldHashCode) {
            return
        }

        val newItem = customItem.cloneItem()

        newItem.amount = oldItem.amount.coerceAtMost(newItem.maxStackSize)
        event.player.inventory.setItem(event.newSlot, newItem)
    }

    private fun sendRemoveMessage(player: Player, itemName: String) {
        val message = ConfigUtil.langConfig.removeItem
            .replace("%player_name%", player.name)
            .replace("%item%", itemName)

        val component = MessageUtil.component(message)

        Bukkit.getConsoleSender().sendMessage(component)
    }
}