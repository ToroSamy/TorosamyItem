package net.torosamy.torosamyItem.listener

import net.torosamy.torosamyItem.api.TorosamyItemAPI
import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageByEntityEvent

class AttackDefenseListener : Listener {
    @EventHandler
    fun onDefense(event: EntityDamageByEntityEvent) {
        val player = event.entity as? Player ?: return

        val holders = HashMap<String, String>()
        holders["%defenser%"] = event.entity.name
        holders["%attacker%"] = event.damager.name

        run(player, holders)
    }

    @EventHandler
    fun onAttack(event: EntityDamageByEntityEvent) {
        val player = event.damager as? Player ?: return

        val holders = HashMap<String, String>()
        holders["%defenser%"] = event.entity.name
        holders["%attacker%"] = event.damager.name

        run(player, holders)
    }

    private fun run(player: Player, holders: HashMap<String, String>) {
        val equipment = player.equipment

        for (slot in TorosamyItemAPI.EQUIPMENT_SLOTS) {
            val item = equipment.getItem(slot)

            val customItem = TorosamyItemAPI.getCustomItem(item) ?: continue

            customItem.attack.runCommands(player, slot, holders)
        }
    }
}