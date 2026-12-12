package net.torosamy.torosamyItem.commands

import net.torosamy.torosamyCore.menu.MenuHolder
import net.torosamy.torosamyCore.utils.MessageUtil
import net.torosamy.torosamyItem.api.TorosamyItemAPI
import net.torosamy.torosamyItem.pojo.Catalog
import net.torosamy.torosamyItem.utils.ConfigUtil
import org.bukkit.command.CommandSender
import org.bukkit.entity.Player
import org.incendo.cloud.annotations.Argument
import org.incendo.cloud.annotations.Command
import org.incendo.cloud.annotations.CommandDescription
import org.incendo.cloud.annotations.Permission
import org.incendo.cloud.annotations.suggestion.Suggestions
import org.incendo.cloud.context.CommandContext
import org.incendo.cloud.context.CommandInput

class PlayerCommands {
    @Command("ti catalog <catalog>")
    @Permission("torosamyitem.catalog")
    @CommandDescription("打开图鉴")
    fun catalogPage(player: Player, @Argument(value = "catalog", suggestions = "catalog") catalogName: String) {
        val catalog = MenuHolder.getMenu(catalogName, Catalog::class.java)

        if (catalog == null) {
            player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.pageError))
            return
        }

        player.openInventory(catalog.inventory)
    }

    @Suggestions("catalog")
    fun catalogSuggest(context: CommandContext<CommandSender>, input: CommandInput): List<String> {
        return MenuHolder.getMenuNames(Catalog::class.java)
    }

    @Suggestions("item")
    fun itemSuggest(context: CommandContext<CommandSender>, input: CommandInput): List<String> {
        return TorosamyItemAPI.getItemNames();
    }
}