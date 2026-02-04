package me.marcify.nebula.gui.api;

import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.List;
import java.util.Map;

/**
 * Builder interface for creating GUI items with a fluent API.
 * 
 * <h2>Usage Example</h2>
 * <pre>{@code
 * GUIItem item = NebulaGUI.createItem(Material.DIAMOND_SWORD)
 *     .name("&6Legendary Sword")
 *     .lore("&7A powerful weapon", "&7Click to equip")
 *     .glow()
 *     .onClick((player, click, item) -> {
 *         player.sendMessage("You selected the sword!");
 *     });
 * }</pre>
 * 
 * @author Marcify
 * @since 1.0.0
 */
public interface GUIItem {

    // ==================== DISPLAY NAME ====================

    /**
     * Sets the display name using legacy color codes (&amp;).
     *
     * @param name The name with color codes
     * @return This GUIItem for chaining
     */
    GUIItem name(String name);

    /**
     * Sets the display name using a Component.
     *
     * @param name The name component
     * @return This GUIItem for chaining
     */
    GUIItem name(Component name);

    // ==================== LORE ====================

    /**
     * Sets the lore using legacy color codes (&amp;).
     *
     * @param lines The lore lines with color codes
     * @return This GUIItem for chaining
     */
    GUIItem lore(String... lines);

    /**
     * Sets the lore using a list of strings with legacy color codes.
     *
     * @param lines The lore lines with color codes
     * @return This GUIItem for chaining
     */
    GUIItem lore(List<String> lines);

    /**
     * Sets the lore using Components.
     *
     * @param lore The lore components
     * @return This GUIItem for chaining
     */
    GUIItem loreComponents(List<Component> lore);

    /**
     * Sets the lore using Components (varargs).
     *
     * @param lore The lore components
     * @return This GUIItem for chaining
     */
    GUIItem loreComponents(Component... lore);

    /**
     * Adds additional lore lines.
     *
     * @param lines The lines to add
     * @return This GUIItem for chaining
     */
    GUIItem addLore(String... lines);

    /**
     * Adds additional lore components.
     *
     * @param components The components to add
     * @return This GUIItem for chaining
     */
    GUIItem addLore(Component... components);

    /**
     * Sets the lore with placeholder replacement.
     *
     * @param lines        The lore lines with color codes and placeholders
     * @param placeholders The placeholder map (key without %, value is replacement)
     * @return This GUIItem for chaining
     */
    GUIItem lore(List<String> lines, Map<String, String> placeholders);

    // ==================== ITEM PROPERTIES ====================

    /**
     * Sets the item amount.
     *
     * @param amount The amount (1-64)
     * @return This GUIItem for chaining
     */
    GUIItem amount(int amount);

    /**
     * Adds a glow effect (enchantment with hidden flag).
     *
     * @return This GUIItem for chaining
     */
    GUIItem glow();

    /**
     * Adds a glow effect conditionally.
     *
     * @param condition Whether to add the glow
     * @return This GUIItem for chaining
     */
    GUIItem glowIf(boolean condition);

    /**
     * Hides all item flags (enchants, attributes, etc.).
     *
     * @return This GUIItem for chaining
     */
    GUIItem hideFlags();

    /**
     * Adds specific item flags.
     *
     * @param flags The flags to add
     * @return This GUIItem for chaining
     */
    GUIItem addFlags(ItemFlag... flags);

    /**
     * Sets the custom model data.
     *
     * @param data The custom model data value
     * @return This GUIItem for chaining
     */
    GUIItem customModelData(int data);

    // ==================== CLICK HANDLER ====================

    /**
     * Sets the click handler for this item.
     *
     * @param handler The click handler
     * @return This GUIItem for chaining
     */
    GUIItem onClick(ClickHandler handler);

    /**
     * Gets the click handler for this item.
     *
     * @return The click handler
     */
    ClickHandler getClickHandler();

    // ==================== BUILD ====================

    /**
     * Builds and returns the final ItemStack.
     *
     * @return The built ItemStack
     */
    ItemStack build();

    /**
     * Gets the ItemMeta for advanced modifications.
     *
     * @return The ItemMeta
     */
    ItemMeta getMeta();

    // ==================== STATIC FACTORY METHODS ====================

    /**
     * Creates a new GUIItem with the specified material.
     * Note: Use {@link NebulaGUI#createItem(Material)} instead for proper implementation.
     *
     * @param material The material for the item
     * @return A new GUIItem builder
     */
    static GUIItem of(Material material) {
        return NebulaGUI.createItem(material);
    }

    /**
     * Creates a new GUIItem from an existing ItemStack.
     * Note: Use {@link NebulaGUI#createItem(ItemStack)} instead for proper implementation.
     *
     * @param itemStack The item stack to copy
     * @return A new GUIItem builder
     */
    static GUIItem of(ItemStack itemStack) {
        return NebulaGUI.createItem(itemStack);
    }

    /**
     * Creates a filler item (gray stained glass pane with no name).
     * Note: Use {@link NebulaGUI#createFiller()} instead for proper implementation.
     *
     * @return A filler GUIItem
     */
    static GUIItem filler() {
        return NebulaGUI.createFiller();
    }

    /**
     * Creates a filler item with a custom material.
     * Note: Use {@link NebulaGUI#createFiller(Material)} instead for proper implementation.
     *
     * @param material The material for the filler
     * @return A filler GUIItem
     */
    static GUIItem filler(Material material) {
        return NebulaGUI.createFiller(material);
    }

    /**
     * Creates a back button item.
     * Note: Use {@link NebulaGUI#createBackButton()} instead for proper implementation.
     *
     * @return A back button GUIItem
     */
    static GUIItem backButton() {
        return NebulaGUI.createBackButton();
    }

    /**
     * Creates a close button item.
     * Note: Use {@link NebulaGUI#createCloseButton()} instead for proper implementation.
     *
     * @return A close button GUIItem
     */
    static GUIItem closeButton() {
        return NebulaGUI.createCloseButton();
    }

    /**
     * Creates a player head item.
     * Note: Use {@link NebulaGUI#createPlayerHead(OfflinePlayer)} instead for proper implementation.
     *
     * @param player The player whose head to display
     * @return A player head GUIItem
     */
    static GUIItem playerHead(OfflinePlayer player) {
        return NebulaGUI.createPlayerHead(player);
    }
}
