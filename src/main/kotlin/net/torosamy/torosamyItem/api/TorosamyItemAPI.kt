package net.torosamy.torosamyItem.api

import io.papermc.paper.datacomponent.DataComponentTypes
import net.kyori.adventure.resource.ResourcePackInfo
import net.kyori.adventure.resource.ResourcePackRequest
import net.kyori.adventure.text.Component
import net.torosamy.torosamyCore.api.TorosamyCoreAPI
import net.torosamy.torosamyCore.menu.MenuHolder
import net.torosamy.torosamyCore.utils.MessageUtil
import net.torosamy.torosamyCore.utils.NbtUtil
import net.torosamy.torosamyItem.TorosamyItem
import net.torosamy.torosamyItem.pojo.Catalog
import net.torosamy.torosamyItem.pojo.CustomItem
import net.torosamy.torosamyItem.utils.ConfigUtil
import org.bukkit.*
import org.bukkit.entity.Player
import org.bukkit.inventory.EquipmentSlot
import org.bukkit.inventory.ItemStack
import java.net.URI
import java.util.*

object TorosamyItemAPI {
    private val items = HashMap<String, CustomItem>()

    const val TOROSAMY_ITEM_KEY: String = "TorosamyItem"

    const val TOROSAMY_HASH_CODE_KEY: String = "HashCode"

    val EQUIPMENT_SLOTS = listOf(EquipmentSlot.HEAD,
        EquipmentSlot.CHEST,
        EquipmentSlot.LEGS,
        EquipmentSlot.FEET, 
        EquipmentSlot.HAND, 
        EquipmentSlot.OFF_HAND
    )

    fun updatePlayerResourcePack(player: Player) {
        val packInfo = ResourcePackInfo.resourcePackInfo(
            UUID.fromString(ConfigUtil.mainConfig.resourcePackUuid),
            URI.create(ConfigUtil.mainConfig.resourcePackUrl),
            ConfigUtil.mainConfig.resourcePackSha
        )

        val request = ResourcePackRequest.resourcePackRequest()
            .packs(packInfo)
            .required(true)
            .prompt(Component.text(ConfigUtil.langConfig.resourcePack))
            .build()

        player.sendResourcePacks(request)
    }


    fun getItemNames(): List<String> {
        return items.keys.toList()
    }

    fun canPlayAnimation(item: ItemStack): Boolean {
        val customItem = getCustomItem(item) ?: return false
        return customItem.cloneItem().hasData(DataComponentTypes.DEATH_PROTECTION)
    }

    fun getCustomItem(itemKey: String) : CustomItem?{
        return items[itemKey]
    }

    fun getCustomItem(itemStack: ItemStack): CustomItem? {
        val itemKey = NbtUtil.getString(itemStack, TOROSAMY_ITEM_KEY) ?: return null
        return getCustomItem(itemKey)
    }

    fun isTorosamyItem(itemStack: ItemStack?): Boolean {
        val itemKey = NbtUtil.getString(itemStack, TOROSAMY_ITEM_KEY)
        return itemKey != null
    }

    fun loadItems(){
        items.clear()

        Bukkit.getOnlinePlayers().forEach {
            if (it.openInventory.topInventory.holder is Catalog) {
                it.closeInventory()
            }
        }

        MenuHolder.clearMenus(Catalog::class.java)

        TorosamyCoreAPI.getConfigs(TorosamyItem.plugin, listOf("Item")).values.forEach{
            val catalog = Catalog.get(it)

            val itemListSection = it.getConfigurationSection("items") ?: return@forEach

            itemListSection.getKeys(false).forEach { itemName: String ->
                val itemConfig = itemListSection.getConfigurationSection(itemName) ?: return@forEach

                val customItem = CustomItem(itemConfig, itemName)

                catalog?.addItem(customItem.cloneItem(), itemConfig.getConfigurationSection("catalog"))

                if (itemConfig.getBoolean("ignore", false)) {
                    return@forEach
                }

                items[itemName] = customItem
            }
        }

        Bukkit.getConsoleSender().sendMessage(MessageUtil.component(ConfigUtil.langConfig.loadItemsMessage.replace("%amount%", items.size.toString())))
    }
}