package net.torosamy.torosamyItem.scheduler

import net.torosamy.torosamyItem.api.TorosamyItemAPI
import net.torosamy.torosamyItem.api.TorosamyItemAPI.isTorosamyItem
import org.bukkit.Bukkit
import org.bukkit.scheduler.BukkitRunnable

class TimerTask : BukkitRunnable() {
    override fun run() {
        for (player in Bukkit.getOnlinePlayers()) {
            for (slot in TorosamyItemAPI.EQUIPMENT_SLOTS) {
                val item =  player.equipment.getItem(slot)

                val customItem = TorosamyItemAPI.getCustomItem(item) ?: continue

                customItem.timer.runCommands(player, slot)
            }
        }
    }
}