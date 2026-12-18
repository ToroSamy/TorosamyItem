package net.torosamy.torosamyItem.pojo

import net.torosamy.torosamyCore.api.TorosamyCoreAPI
import net.torosamy.torosamyCore.utils.NbtUtil
import net.torosamy.torosamyItem.api.TorosamyItemAPI
import net.torosamy.torosamyItem.pojo.command.sub.Consume
import net.torosamy.torosamyItem.pojo.command.sub.Interact
import net.torosamy.torosamyItem.pojo.command.sub.SlotCommand
import net.torosamy.torosamyItem.pojo.command.sub.Timer
import org.bukkit.Material
import org.bukkit.configuration.ConfigurationSection
import org.bukkit.inventory.ItemStack

class CustomItem {
    private val itemStack: ItemStack

    val update: Boolean
    
    val interact: Boolean
    
    val disappear: ArrayList<String> = arrayListOf()
    
    val preventShoot: Boolean

    val consume: Consume

    val timer: Timer

    val interactGroup = HashMap<String, Interact>()
    
    val attack: SlotCommand
    
    val defense: SlotCommand

    val hashCode: Int

    val itemKey: String

    constructor(config: ConfigurationSection, key: String) {
        this.itemKey = key

        this.hashCode = TorosamyCoreAPI.saveString(config).hashCode()

        val item = TorosamyCoreAPI.generateItem(config)
        NbtUtil.setInteger(item, TorosamyItemAPI.TOROSAMY_HASH_CODE_KEY, this.hashCode)
        NbtUtil.setString(item, TorosamyItemAPI.TOROSAMY_ITEM_KEY, this.itemKey)
        this.itemStack = item

        this.preventShoot = config.getBoolean("preventShoot", this.itemStack.type == Material.CROSSBOW)

        this.update = config.getBoolean("update", true)

        this.interact = config.getBoolean("interact", false)

        this.disappear.addAll(config.getStringList("disappear"))

        this.consume = Consume(config.getConfigurationSection("consume"))

        this.timer = Timer(config.getConfigurationSection("timer"))

        this.attack = SlotCommand(config.getConfigurationSection("attack"))

        this.defense = SlotCommand(config.getConfigurationSection("defense"))

        initInteractGroup(config)
    }
    private fun initInteractGroup(config: ConfigurationSection) {
        val commandListSection = config.getConfigurationSection("commands") ?: return

        for (it in commandListSection.getKeys(false)) {
            val section = commandListSection.getConfigurationSection(it) ?: continue

            this.interactGroup[it] = Interact(it, section)
        }
    }


    fun cloneItem(): ItemStack {
        return itemStack.clone()
    }
}