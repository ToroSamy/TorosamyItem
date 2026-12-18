package net.torosamy.torosamyItem.pojo.command

import net.torosamy.torosamyCore.api.TorosamyCoreAPI
import org.bukkit.configuration.ConfigurationSection
import org.bukkit.entity.Player

class SubCommand {
    private val commands: ArrayList<String> = arrayListOf()

    private val denyCommands: HashMap<String, List<String>> = hashMapOf()
    
    private val holders: HashMap<String, String> = hashMapOf()

    private val conditionsCommands: ArrayList<String> = arrayListOf()
    
    constructor(config: ConfigurationSection?) {
        if (config == null) {
            return
        }
        this.conditionsCommands.addAll(config.getStringList("conditions"))
        this.commands.addAll(config.getStringList("commands"))
        this.holders.putAll(initHolders(config))
        this.denyCommands.putAll(initDenyCommands(config))
    }

    fun conditions(player: Player): Boolean {
        return TorosamyCoreAPI.runScripts(player, this.conditionsCommands, this.denyCommands, this.holders)
    }

    fun runCommands(player: Player) {
        TorosamyCoreAPI.runScripts(player, this.commands, this.denyCommands, this.holders)
    }

    fun runCommands(player: Player, holders: HashMap<String, String>) {
        holders.putAll(this.holders)
        TorosamyCoreAPI.runScripts(player, this.commands, this.denyCommands, holders)
    }

    private fun initHolders(config: ConfigurationSection): HashMap<String, String> {
        val map = HashMap<String, String>()

        val section = config.getConfigurationSection("holder") ?: return map

        section.getKeys(false).forEach{
            val value = section.getString(it) ?: return@forEach
            map[it] = value
        }

        return map
    }

    private fun initDenyCommands(config: ConfigurationSection): HashMap<String, List<String>> {
        val map = HashMap<String, List<String>>()

        val section = config.getConfigurationSection("denyCommands") ?: return map

        section.getKeys(false).forEach{
            val value = section.getStringList(it)
            map[it] = value
        }

        return map
    }
}