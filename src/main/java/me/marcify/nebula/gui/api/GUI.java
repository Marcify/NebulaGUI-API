package me.marcify.nebula.gui.api;

import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import java.util.Map;
import java.util.function.Consumer;

/**
 * A fluent builder interface for creating GUI inventories.
 * Provides easy-to-use methods for building complex GUIs.
 * 
 * <h2>Usage Example</h2>
 * <pre>{@code
 * GUI gui = NebulaGUI.create(27, "&6My Menu")
 *     .fillBorder()
 *     .setItem(13, NebulaGUI.createItem(Material.DIAMOND)
 *         .name("&bDiamond")
 *         .lore("&7Click to select")
 *         .onClick((player, click, item) -> {
 *             player.sendMessage("Selected diamond!");
 *         }))
 *     .closeButton(22);
 * 
 * NebulaGUI.open(player, gui);
 * }</pre>
 * 
 * @author Marcify
 * @since 1.0.0
 */
public interface GUI {

    // ==================== ITEM PLACEMENT ====================

    /**
     * Sets an item at the specified slot.
     *
     * @param slot The slot index
     * @param item The GUIItem to place
     * @return This GUI for chaining
     */
    GUI setItem(int slot, GUIItem item);

    /**
     * Sets an item at the specified slot with a click handler.
     *
     * @param slot    The slot index
     * @param item    The ItemStack to place
     * @param handler The click handler
     * @return This GUI for chaining
     */
    GUI setItem(int slot, ItemStack item, ClickHandler handler);

    /**
     * Sets an item at the specified slot (no click handler).
     *
     * @param slot The slot index
     * @param item The ItemStack to place
     * @return This GUI for chaining
     */
    GUI setItem(int slot, ItemStack item);

    /**
     * Sets an item at the specified row and column.
     *
     * @param row    The row (0-5)
     * @param column The column (0-8)
     * @param item   The GUIItem to place
     * @return This GUI for chaining
     */
    GUI setItem(int row, int column, GUIItem item);

    /**
     * Sets items in multiple slots.
     *
     * @param item  The GUIItem to place
     * @param slots The slots to fill
     * @return This GUI for chaining
     */
    GUI setItems(GUIItem item, int... slots);

    // ==================== FILL METHODS ====================

    /**
     * Fills all empty slots with the specified item.
     *
     * @param item The GUIItem to fill with
     * @return This GUI for chaining
     */
    GUI fillEmpty(GUIItem item);

    /**
     * Fills all empty slots with gray glass pane.
     *
     * @return This GUI for chaining
     */
    GUI fillEmpty();

    /**
     * Fills all empty slots with the specified material.
     *
     * @param material The material to fill with
     * @return This GUI for chaining
     */
    GUI fillEmpty(Material material);

    /**
     * Fills the border (edges) of the inventory.
     *
     * @param item The GUIItem to fill with
     * @return This GUI for chaining
     */
    GUI fillBorder(GUIItem item);

    /**
     * Fills the border with gray glass pane.
     *
     * @return This GUI for chaining
     */
    GUI fillBorder();

    /**
     * Fills a specific row with an item.
     *
     * @param row  The row to fill (0-based)
     * @param item The GUIItem to fill with
     * @return This GUI for chaining
     */
    GUI fillRow(int row, GUIItem item);

    /**
     * Fills a specific column with an item.
     *
     * @param column The column to fill (0-8)
     * @param item   The GUIItem to fill with
     * @return This GUI for chaining
     */
    GUI fillColumn(int column, GUIItem item);

    // ==================== COMMON PATTERNS ====================

    /**
     * Adds a back button at the specified slot.
     *
     * @param slot    The slot for the back button
     * @param handler The click handler for going back
     * @return This GUI for chaining
     */
    GUI backButton(int slot, ClickHandler handler);

    /**
     * Adds a close button at the specified slot.
     *
     * @param slot The slot for the close button
     * @return This GUI for chaining
     */
    GUI closeButton(int slot);

    /**
     * Adds a back button at the bottom center.
     *
     * @param handler The click handler for going back
     * @return This GUI for chaining
     */
    GUI backButton(ClickHandler handler);

    // ==================== CONFIGURATION ====================

    /**
     * Sets whether all clicks should be cancelled.
     *
     * @param cancel Whether to cancel clicks
     * @return This GUI for chaining
     */
    GUI cancelClicks(boolean cancel);

    /**
     * Sets a handler to be called when the GUI is closed.
     *
     * @param handler The close handler
     * @return This GUI for chaining
     */
    GUI onClose(Consumer<Player> handler);

    // ==================== GETTERS ====================

    /**
     * Gets the underlying inventory.
     *
     * @return The inventory
     */
    Inventory getInventory();

    /**
     * Gets the click handler for a specific slot.
     *
     * @param slot The slot index
     * @return The click handler, or empty handler if none set
     */
    ClickHandler getClickHandler(int slot);

    /**
     * Gets all click handlers.
     *
     * @return Map of slot to click handler
     */
    Map<Integer, ClickHandler> getClickHandlers();

    /**
     * Gets the close handler.
     *
     * @return The close handler, or null if none set
     */
    Consumer<Player> getOnClose();

    /**
     * Returns whether clicks should be cancelled.
     *
     * @return True if clicks should be cancelled
     */
    boolean shouldCancelClicks();

    /**
     * Gets the size of the inventory.
     *
     * @return The inventory size
     */
    int getSize();

    // ==================== OPEN ====================

    /**
     * Opens this GUI for the specified player.
     * Note: For proper click handling, use {@link NebulaGUI#open(Player, GUI)} instead.
     *
     * @param player The player to open the GUI for
     */
    void open(Player player);

    // ==================== STATIC FACTORY METHODS ====================

    /**
     * Creates a new GUI with the specified size and title.
     * Note: Use {@link NebulaGUI#create(int, String)} instead for proper implementation.
     *
     * @param size  The inventory size (must be multiple of 9, max 54)
     * @param title The title with legacy color codes (&amp;)
     * @return A new GUI builder
     */
    static GUI create(int size, String title) {
        return NebulaGUI.create(size, title);
    }

    /**
     * Creates a new GUI with the specified size and title Component.
     * Note: Use {@link NebulaGUI#create(int, Component)} instead for proper implementation.
     *
     * @param size  The inventory size (must be multiple of 9, max 54)
     * @param title The title component
     * @return A new GUI builder
     */
    static GUI create(int size, Component title) {
        return NebulaGUI.create(size, title);
    }

    /**
     * Creates a new GUI with rows and title.
     * Note: Use {@link NebulaGUI#createRows(int, String)} instead for proper implementation.
     *
     * @param rows  The number of rows (1-6)
     * @param title The title with legacy color codes
     * @return A new GUI builder
     */
    static GUI createRows(int rows, String title) {
        return NebulaGUI.createRows(rows, title);
    }
}
