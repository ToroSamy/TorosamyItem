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

        run(player, holders, false)
    }

    @EventHandler
    fun onAttack(event: EntityDamageByEntityEvent) {
        val player = event.damager as? Player ?: return

        val holders = HashMap<String, String>()
        holders["%defenser%"] = event.entity.name
        holders["%attacker%"] = event.damager.name

        run(player, holders, true)
    }

    private fun run(player: Player, holders: HashMap<String, String>, attack: Boolean) {
        val equipment = player.equipment

        for (slot in TorosamyItemAPI.EQUIPMENT_SLOTS) {
            val item = equipment.getItem(slot)

            val customItem = TorosamyItemAPI.getCustomItem(item) ?: continue

            if (attack) {
                customItem.attack.runCommands(player, slot, holders)
                continue
            }
            customItem.defense.runCommands(player, slot, holders)
        }
    }
}