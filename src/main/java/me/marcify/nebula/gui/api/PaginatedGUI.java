package me.marcify.nebula.gui.api;

import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import java.util.List;
import java.util.function.Consumer;

/**
 * A paginated GUI interface that supports multiple pages of items.
 * Useful for displaying lists of items that don't fit in a single inventory.
 * 
 * <h2>Usage Example</h2>
 * <pre>{@code
 * PaginatedGUI gui = NebulaGUI.createPaginatedGUI("&6Items - Page {page}/{pages}", 6)
 *     .filler(NebulaGUI.createFiller(Material.BLACK_STAINED_GLASS_PANE));
 * 
 * // Add items dynamically
 * for (ItemStack item : items) {
 *     gui.addItem(NebulaGUI.createItem(item)
 *         .onClick((player, click, clicked) -> {
 *             player.sendMessage("Selected: " + item.getType().name());
 *         }));
 * }
 * 
 * NebulaGUI.open(player, gui);
 * }</pre>
 * 
 * @author Marcify
 * @since 1.0.0
 */
public interface PaginatedGUI {

    // ==================== CONTENT MANAGEMENT ====================

    /**
     * Adds an item to the paginated content.
     *
     * @param item The item to add
     * @return This GUI for chaining
     */
    PaginatedGUI addItem(GUIItem item);

    /**
     * Adds multiple items to the paginated content.
     *
     * @param items The items to add
     * @return This GUI for chaining
     */
    PaginatedGUI addItems(List<GUIItem> items);

    /**
     * Clears all paginated content items.
     *
     * @return This GUI for chaining
     */
    PaginatedGUI clearItems();

    /**
     * Sets a static item that appears on all pages.
     *
     * @param slot The slot for the item
     * @param item The item
     * @return This GUI for chaining
     */
    PaginatedGUI setStaticItem(int slot, GUIItem item);

    // ==================== NAVIGATION ====================

    /**
     * Sets the previous page button.
     *
     * @param slot The slot for the button
     * @param item The button item
     * @return This GUI for chaining
     */
    PaginatedGUI previousButton(int slot, GUIItem item);

    /**
     * Sets the next page button.
     *
     * @param slot The slot for the button
     * @param item The button item
     * @return This GUI for chaining
     */
    PaginatedGUI nextButton(int slot, GUIItem item);

    /**
     * Sets the page info display slot.
     *
     * @param slot The slot for the page info
     * @return This GUI for chaining
     */
    PaginatedGUI pageInfoSlot(int slot);

    // ==================== CONFIGURATION ====================

    /**
     * Sets the filler item for empty slots.
     *
     * @param item The filler item
     * @return This GUI for chaining
     */
    PaginatedGUI filler(GUIItem item);

    /**
     * Sets the close handler.
     *
     * @param handler The close handler
     * @return This GUI for chaining
     */
    PaginatedGUI onClose(Consumer<Player> handler);

    // ==================== PAGINATION ====================

    /**
     * Gets the total number of pages.
     *
     * @return The number of pages
     */
    int getTotalPages();

    /**
     * Gets the current page (0-indexed).
     *
     * @return The current page
     */
    int getCurrentPage();

    /**
     * Sets the current page.
     *
     * @param page The page to set (0-indexed)
     */
    void setCurrentPage(int page);

    /**
     * Goes to the next page if available.
     *
     * @return True if the page changed
     */
    boolean nextPage();

    /**
     * Goes to the previous page if available.
     *
     * @return True if the page changed
     */
    boolean previousPage();

    // ==================== DISPLAY ====================

    /**
     * Opens the GUI for a player.
     * Note: For proper click handling, use {@link NebulaGUI#open(Player, PaginatedGUI)} instead.
     *
     * @param player The player
     */
    void open(Player player);

    /**
     * Refreshes the GUI for a player (updates content without closing).
     *
     * @param player The player
     */
    void refresh(Player player);

    // ==================== CLICK HANDLING ====================

    /**
     * Handles a click in the paginated GUI.
     * This is called internally by the GUI manager.
     *
     * @param player    The player who clicked
     * @param slot      The slot that was clicked
     * @param clickType The type of click
     * @param item      The item that was clicked
     */
    void handleClick(Player player, int slot, ClickType clickType, ItemStack item);

    // ==================== GETTERS ====================

    /**
     * Gets the close handler.
     *
     * @return The close handler
     */
    Consumer<Player> getOnClose();

    /**
     * Gets the current inventory.
     *
     * @return The current inventory
     */
    Inventory getInventory();

    /**
     * Gets all content items.
     *
     * @return The list of content items
     */
    List<GUIItem> getItems();

    // ==================== STATIC FACTORY METHODS ====================

    /**
     * Creates a paginated GUI with a standard layout.
     * Note: Use {@link NebulaGUI#createPaginatedGUI(String, int)} instead for proper implementation.
     *
     * @param titleFormat The title format with {page} and {pages} placeholders
     * @param rows        The number of rows (3-6)
     * @return A new PaginatedGUI builder
     */
    static PaginatedGUI createStandard(String titleFormat, int rows) {
        return NebulaGUI.createPaginatedGUI(titleFormat, rows);
    }

    /**
     * Creates a paginated GUI with custom content slots.
     * Note: Use {@link NebulaGUI#createPaginatedGUI(String, int, int[])} instead for proper implementation.
     *
     * @param titleFormat  The title format with {page} and {pages} placeholders
     * @param size         The inventory size
     * @param contentSlots The slots where content items will be placed
     * @return A new PaginatedGUI builder
     */
    static PaginatedGUI create(String titleFormat, int size, int[] contentSlots) {
        return NebulaGUI.createPaginatedGUI(titleFormat, size, contentSlots);
    }
}
