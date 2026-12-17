package net.torosamy.torosamyItem.pojo.command.sub

import org.bukkit.configuration.ConfigurationSection
import org.bukkit.entity.Player
import org.bukkit.inventory.EquipmentSlot

class Timer{
    val countdown = HashMap<String, Int>()
    
    val seconds: Int
    
    val command: SlotCommand
    
    constructor(config: ConfigurationSection?) {
        this.command = SlotCommand(config)
        
        if (config == null) {
            this.seconds = -1
            return
        }

        this.seconds = config.getInt("seconds", -1)
    }

    fun runCommands(player: Player, slot: EquipmentSlot) {
        if (!player.isOnline) {
            return
        }

        val counter = countdown.getOrDefault(player.name, 0) + 1

        if (counter < seconds) {
            countdown[player.name] = counter
            return
        }

        countdown[player.name] = 0
        command.runCommands(player, slot)
    }
}