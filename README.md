# NebulaGUI API

A powerful and easy-to-use GUI API for Minecraft plugins. Create beautiful inventory GUIs with minimal code.

[![](https://jitpack.io/v/Marcify/NebulaGUI-API.svg)](https://jitpack.io/#Marcify/NebulaGUI-API)

## Features

- 🎨 **Fluent Builder API** - Create GUIs with clean, readable code
- 📄 **Paginated GUIs** - Built-in pagination support for large item lists
- ✅ **Confirmation Dialogs** - Pre-built confirmation GUIs for dangerous actions
- 🎯 **Click Handlers** - Easy-to-use click event handling
- 🔧 **Utility Methods** - Helper methods for common GUI patterns
- 📦 **Lightweight** - Minimal dependencies, just Paper API

## Installation

### Maven

Add the JitPack repository to your `pom.xml`:

```xml
<repositories>
    <repository>
        <id>jitpack.io</id>
        <url>https://jitpack.io</url>
    </repository>
</repositories>
```

Add the dependency:

```xml
<dependency>
    <groupId>com.github.Marcify</groupId>
    <artifactId>NebulaGUI-API</artifactId>
    <version>1.0.0</version>
    <scope>provided</scope>
</dependency>
```

### Gradle

Add the JitPack repository:

```groovy
repositories {
    maven { url 'https://jitpack.io' }
}
```

Add the dependency:

```groovy
dependencies {
    compileOnly 'com.github.Marcify:NebulaGUI-API:1.0.0'
}
```

## Quick Start

### Initialize the API

In your plugin's `onEnable()` method:

```java
import me.marcify.nebula.gui.api.NebulaGUI;

public class MyPlugin extends JavaPlugin {
    @Override
    public void onEnable() {
        // Initialize NebulaGUI
        NebulaGUI.init(this);
    }
    
    @Override
    public void onDisable() {
        // Clean up (optional but recommended)
        NebulaGUI.shutdown();
    }
}
```

### Create a Simple GUI

```java
import me.marcify.nebula.gui.api.*;
import org.bukkit.Material;

// Create a 3-row GUI
GUI gui = NebulaGUI.create(27, "&6My Menu")
    .fillBorder()  // Fill border with gray glass panes
    .setItem(13, NebulaGUI.createItem(Material.DIAMOND)
        .name("&bDiamond")
        .lore("&7Click to select")
        .glow()
        .onClick((player, clickType, item) -> {
            player.sendMessage("You selected the diamond!");
            NebulaGUI.playClickSound(player);
        }))
    .closeButton(22);  // Add close button at slot 22

// Open for a player
NebulaGUI.open(player, gui);
```

### Create a Paginated GUI

```java
// Create a paginated GUI with 6 rows
PaginatedGUI gui = NebulaGUI.createPaginatedGUI("&6Items - Page {page}/{pages}", 6);

// Add items dynamically
for (ItemStack item : myItems) {
    gui.addItem(NebulaGUI.createItem(item)
        .onClick((player, click, clicked) -> {
            player.sendMessage("Selected: " + item.getType().name());
        }));
}

// Add a static back button on all pages
gui.setStaticItem(49, NebulaGUI.createBackButton()
    .onClick((player, click, item) -> {
        // Go back to main menu
        openMainMenu(player);
    }));

NebulaGUI.open(player, gui);
```

### Create a Confirmation Dialog

```java
NebulaGUI.createConfirmation("&cDelete Item?")
    .description("&7Are you sure you want to delete this item?")
    .description("&7This action cannot be undone!")
    .onConfirm(player -> {
        // Delete the item
        deleteItem();
        player.sendMessage("&aItem deleted!");
        NebulaGUI.playSuccessSound(player);
    })
    .onCancel(player -> {
        player.sendMessage("&7Cancelled.");
    })
    .open(player);
```

## API Reference

### NebulaGUI (Main Entry Point)

| Method | Description |
|--------|-------------|
| `init(Plugin)` | Initialize the API for your plugin |
| `shutdown()` | Clean up resources |
| `create(int, String)` | Create a new GUI with size and title |
| `createRows(int, String)` | Create a GUI with row count and title |
| `createItem(Material)` | Create a new GUIItem |
| `createFiller()` | Create a filler item (gray glass pane) |
| `createBackButton()` | Create a back button item |
| `createCloseButton()` | Create a close button item |
| `createPaginatedGUI(String, int)` | Create a paginated GUI |
| `createConfirmation(String)` | Create a confirmation dialog |
| `open(Player, GUI)` | Open a GUI for a player |
| `close(Player)` | Close any open GUI for a player |
| `hasGUIOpen(Player)` | Check if player has a GUI open |

### GUI

| Method | Description |
|--------|-------------|
| `setItem(int, GUIItem)` | Set an item at a slot |
| `setItem(int, int, GUIItem)` | Set an item at row/column |
| `fillEmpty()` | Fill empty slots with filler |
| `fillBorder()` | Fill border with filler |
| `fillRow(int, GUIItem)` | Fill a row with an item |
| `fillColumn(int, GUIItem)` | Fill a column with an item |
| `backButton(int, ClickHandler)` | Add a back button |
| `closeButton(int)` | Add a close button |
| `onClose(Consumer<Player>)` | Set close handler |
| `cancelClicks(boolean)` | Enable/disable click cancellation |

### GUIItem

| Method | Description |
|--------|-------------|
| `name(String)` | Set display name with color codes |
| `lore(String...)` | Set lore lines |
| `addLore(String...)` | Add additional lore lines |
| `amount(int)` | Set item amount |
| `glow()` | Add enchantment glow |
| `glowIf(boolean)` | Conditionally add glow |
| `hideFlags()` | Hide all item flags |
| `customModelData(int)` | Set custom model data |
| `onClick(ClickHandler)` | Set click handler |
| `build()` | Build the ItemStack |

### GUIUtils

| Method | Description |
|--------|-------------|
| `slot(int, int)` | Convert row/column to slot index |
| `centerSlot(int)` | Get center slot of a row |
| `centeredSlots(int, int)` | Get centered slots for items |
| `rowSlots(int)` | Get all slots in a row |
| `columnSlots(int, int)` | Get all slots in a column |
| `borderSlots(int)` | Get border slots |
| `innerSlots(int)` | Get inner (non-border) slots |
| `coloredGlass(String)` | Get colored glass pane material |
| `coloredWool(String)` | Get colored wool material |
| `progressBar(...)` | Create progress bar components |

## Examples

### Player Stats Menu

```java
public void openStatsMenu(Player player) {
    GUI gui = NebulaGUI.create(45, "&6" + player.getName() + "'s Stats")
        .fillBorder(NebulaGUI.createFiller(Material.BLUE_STAINED_GLASS_PANE));
    
    // Player head
    gui.setItem(4, NebulaGUI.createPlayerHead(player)
        .name("&e" + player.getName())
        .lore("&7Level: &f" + player.getLevel(),
              "&7Health: &c" + (int) player.getHealth() + "❤",
              "&7Food: &6" + player.getFoodLevel() + "🍖"));
    
    // Stats items
    gui.setItem(20, NebulaGUI.createItem(Material.DIAMOND_SWORD)
        .name("&cCombat Stats")
        .lore("&7Kills: &f" + getKills(player),
              "&7Deaths: &f" + getDeaths(player)));
    
    gui.setItem(24, NebulaGUI.createItem(Material.GOLD_INGOT)
        .name("&6Economy")
        .lore("&7Balance: &a$" + getBalance(player)));
    
    gui.closeButton(40);
    
    NebulaGUI.open(player, gui);
}
```

### Shop with Categories

```java
public void openShop(Player player) {
    GUI gui = NebulaGUI.createRows(3, "&6Shop")
        .fillEmpty();
    
    // Category buttons
    gui.setItem(11, NebulaGUI.createItem(Material.DIAMOND_SWORD)
        .name("&cWeapons")
        .lore("&7Click to browse weapons")
        .onClick((p, click, item) -> openWeaponsShop(p)));
    
    gui.setItem(13, NebulaGUI.createItem(Material.DIAMOND_CHESTPLATE)
        .name("&bArmor")
        .lore("&7Click to browse armor")
        .onClick((p, click, item) -> openArmorShop(p)));
    
    gui.setItem(15, NebulaGUI.createItem(Material.GOLDEN_APPLE)
        .name("&6Consumables")
        .lore("&7Click to browse consumables")
        .onClick((p, click, item) -> openConsumablesShop(p)));
    
    NebulaGUI.open(player, gui);
}
```

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## Support

- **Issues**: [GitHub Issues](https://github.com/Marcify/NebulaGUI-API/issues)
- **Discord**: [Join our Discord](https://discord.gg/your-discord)

## Credits

Created by **Marcify**
