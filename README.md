# TorosamyItem

用 YAML 定义自定义物品，按文件夹分类成图鉴，并让物品支持交互脚本、食用脚本、定时脚本、攻击 / 受击脚本与自动更新。

## 功能特性

- **配置即物品**：`Item/*.yml` 中的每个条目生成一件自定义物品，物品外观与属性由 TorosamyCore 的物品生成器解析。
- **图鉴分类**：同一文件可用 `catalog-name` / `size` / `title` 声明一个图鉴界面，条目通过 `catalog` 子节点加入图鉴。
- **NBT 标识**：物品写入 `TorosamyItem`（物品键）与 `HashCode` 两个 NBT 标签，插件据此识别自定义物品、判断配置是否变更。
- **自动更新**：`update: true` 时，玩家切换手持会自动把旧物品同步到最新配置（材质、名称、Lore 等）。
- **失效清理**：`disappear` 脚本返回失败（例如缺少权限）会销毁该物品；配置中已删除的物品在 `remove-unload-item: true` 时也会被销毁。
- **交互脚本**：`commands` 下每个子节点是一组左键 / 右键脚本，支持冷却、潜行条件与仅主手限制。
- **食用脚本**：`consume` 可在吃 / 喝该物品时执行脚本，并可选择是否真正消耗物品。
- **定时脚本**：`timer` 按 `seconds` 周期执行脚本，可用 `slot` 限定生效槽位。
- **攻击 / 受击脚本**：`attack`、`defense` 在攻击或受击时执行脚本，同样支持槽位限定。
- **容器黑名单**：`black-container` 中的容器不允许放入自定义物品，同时拦截漏斗吸取。
- **资源包推送**：可配置强制推送服务器材质包。

## 环境要求

| 项目 | 要求 |
| --- | --- |
| 服务端 | Paper（使用 paper-api 编译） |
| 前置插件 | TorosamyCore（必需） |

## 安装

1. 将 TorosamyCore 放入 `plugins/` 并启动一次服务端。
2. 将 `TorosamyItem.jar` 放入 `plugins/`。
3. 启动服务端，插件会生成 `plugins/TorosamyItem/config.yml`、`lang.yml` 与 `Item/` 目录（含示例物品）。
4. 在 `Item/` 中编写物品与图鉴，执行 `/ti reload` 生效。

## 指令

| 指令 | 说明 | 所需权限 |
| --- | --- | --- |
| `/ti reload [resourced]` | 重载配置与物品；带 `resourced` 时同时重新推送资源包 | `torosamyitem.reload` |
| `/ti give <物品> [玩家] [数量] [messaged]` | 把物品放入玩家背包（省略玩家为自己） | `torosamyitem.give` |
| `/ti drop <物品> <玩家>` | 在玩家位置掉落物品 | `torosamyitem.give` |
| `/ti set-hand <物品> <玩家>` | 把物品放到玩家主手 | `torosamyitem.give` |
| `/ti catalog <图鉴>` | 打开指定图鉴界面 | `torosamyitem.catalog` |
| `/ti animation <玩家>` | 播放玩家主手 / 副手物品的装备动画 | `torosamyitem.animation` |
| `/ti look base <玩家>` | 以 YAML 形式输出玩家主手物品的物品配置 | `torosamyitem.look` |
| `/ti look nbt string <键> <玩家>` | 查看主手物品指定字符串 NBT | `torosamyitem.look` |
| `/ti look nbt int <键> <玩家>` | 查看主手物品指定整数 NBT | `torosamyitem.look` |
| `/ti nbt string <玩家> <键> <值>` | 设置主手物品的字符串 NBT | `torosamyitem.nbt` |
| `/ti nbt int <玩家> <键> <值>` | 设置主手物品的整数 NBT | `torosamyitem.nbt` |
| `/ti set tool <玩家> <规则,规则>` | 设置主手物品的工具挖掘规则（逗号分隔） | `torosamyitem.set.tool` |
| `/ti remove tool <玩家>` | 移除主手物品的工具挖掘属性 | `torosamyitem.remove.tool` |
| `/ti trim <玩家> <纹饰>` | 设置主手盔甲的纹饰 | `torosamyitem.trim` |
| `/ti remove trim <玩家>` | 移除主手盔甲的纹饰 | `torosamyitem.remove.trim` |
| `/ti display <玩家> <文本>` | 设置主手物品的显示名 | `torosamyitem.material` |
| `/ti material <玩家> <材质>` | 修改主手物品的材质 | `torosamyitem.material` |
| `/ti custom-model-data <玩家> <数值>` | 设置主手物品的 CustomModelData | `torosamyitem.custom-model-data` |
| `/ti key <玩家> <物品键>` | 把主手物品标记为指定自定义物品 | `torosamyitem.key` |

> 物品参数按名称匹配 `Item/*.yml` 中 `items` 下的键名，图鉴参数按 `catalog-name` 匹配。

## 权限

| 权限节点 | 说明 | 默认 |
| --- | --- | --- |
| `torosamyitem.reload` | 重载插件 | OP |
| `torosamyitem.give` | 发放物品 | OP |
| `torosamyitem.catalog` | 打开图鉴 | OP |
| `torosamyitem.animation` | 播放装备动画 | OP |
| `torosamyitem.look` | 查看物品配置与 NBT | OP |
| `torosamyitem.nbt` | 修改物品 NBT | OP |
| `torosamyitem.set.tool` / `remove.tool` | 设置 / 移除工具挖掘属性 | OP |
| `torosamyitem.trim` / `remove.trim` | 设置 / 移除纹饰 | OP |
| `torosamyitem.material` | 修改显示名与材质 | OP |
| `torosamyitem.custom-model-data` | 设置 CustomModelData | OP |
| `torosamyitem.key` | 修改物品键 | OP |

插件未在 `plugin.yml` 中声明权限，默认只有 OP 拥有。

## 配置文件

| 文件 | 说明 |
| --- | --- |
| `config.yml` | 容器黑名单、失效物品清理、资源包设置 |
| `lang.yml` | 全部提示文本 |
| `Item/*.yml` | 物品与图鉴定义 |

### config.yml

```yaml
# 自定义物品禁止进入的容器类型
black-container:
  - ANVIL
  - BEACON
  - FURNACE
  - HOPPER

# 配置中已删除的物品，玩家手持时直接销毁
remove-unload-item: true

resource-pack-enable: false
resource-pack-url: "https://example.com/pack.zip"
resource-pack-sha: "47c13982d45c5264c1705cef974b5704010313c7"
resource-pack-uuid: "d6e16dcf-3f21-3a5f-83f7-c3fd8da45da6"
```

- `black-container` 填 Bukkit `InventoryType` 名称；`HOPPER` 出现在列表中时，漏斗也无法吸取自定义物品。
- `resource-pack-enable: true` 时，玩家进服会被强制推送 `resource-pack-url` 指向的材质包。

### 物品与图鉴 `Item/*.yml`

```yaml
catalog-name: furniture_page_1
size: 54
title: "&9家具图鉴"

items:
  主菜单:
    display: "&6主菜单"
    material: CLOCK
    lore:
      - '&e➤右键打开菜单'
    unbreakable: true
    enchantment:
      - DURABILITY:1
    item-flag-list:
      - "HIDE_ATTRIBUTES"
      - "HIDE_UNENCHANTED"
    update: true
    interact: false
    commands:
      menu:
        cooldown: 0
        leftClick: false
        sneak: false
        onlyMainHand: true
        commands:
          - '[console] dm open 主菜单 %player_name%'
```

物品外观字段（`material`、`display`、`lore`、`unbreakable`、`enchantment`、`item-flag-list` 等）由 TorosamyCore 的物品生成器解析，完整写法见 TorosamyCore README 的“物品生成”一节。

插件额外读取以下字段：

| 字段 | 说明 |
| --- | --- |
| `update` | 是否在切换手持时自动更新为新配置，默认 `true` |
| `interact` | 是否允许原版右键行为；`false`（默认）时右键会被取消 |
| `preventShoot` | 是否禁止射出该物品（默认十字弩为 `true`） |
| `disappear` | 切换手持时执行的脚本；脚本失败则物品被销毁 |
| `catalog` | 加入图鉴时的展示配置（槽位等） |
| `consume` | 食用脚本：`consume`（是否消耗）、`commands`、`denyCommands`、`holder` |
| `timer` | 定时脚本：`seconds`、`slot`、`commands`、`denyCommands`、`holder` |
| `commands` | 交互脚本组：`cooldown`、`leftClick`、`sneak`、`onlyMainHand`、`commands`、`denyCommands`、`holder` |
| `attack` / `defense` | 攻击 / 受击脚本：`slot`、`commands`、`denyCommands`、`holder` |

说明：

- `commands` 下的每个子节点是一个独立的交互动作；`leftClick: false` 表示右键触发。
- `onlyMainHand: true` 时只有主手操作才会触发，`sneak: true` 时要求潜行。
- `slot` 可填 `HAND`、`OFF_HAND`、`HEAD`、`CHEST`、`LEGS`、`FEET`。
- 图鉴界面中 OP 左键可复制物品，其余玩家只能查看；每个槽位的左 / 右键脚本由该物品的 `catalog` 配置提供。

## 常见问题

**Q：物品改了配置但玩家手上的还是旧样子？**
确认该物品 `update` 未设为 `false`，然后让玩家切换手持触发同步；也可以 `/ti reload` 后重新发放。

**Q：物品突然消失了？**
通常是 `disappear` 脚本条件不满足（例如权限被移除），或该物品已从配置中删除且 `remove-unload-item: true`。后台会输出销毁提示。

**Q：为什么物品放不进箱子 / 熔炉？**
`black-container` 中列出的容器会拦截自定义物品，按需删除对应类型即可。

**Q：右键自定义物品没有反应？**
交互脚本由 `commands` 下的子节点驱动，需确认 `leftClick`、`sneak`、`onlyMainHand` 与操作一致；若 `interact: false`，物品的原版右键行为也会被取消。

**Q：图鉴里看不到新物品？**
条目的 `catalog` 只决定展示位置，图鉴本身由 `catalog-name` / `size` / `title` 声明，修改后执行 `/ti reload`。

## 开源协议

[GPL-3.0 license](./LICENSE)