package me.marcify.nebula.gui.api;

import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;

import java.util.List;
import java.util.function.Consumer;

/**
 * Provider interface for the NebulaGUI API implementation.
 * This interface is implemented by the actual GUI library and provides
 * all the functionality exposed through the {@link NebulaGUI} static methods.
 * 
 * <h2>For Plugin Developers</h2>
 * <p>You typically don't need to interact with this interface directly.
 * Use the static methods in {@link NebulaGUI} instead.</p>
 * 
 * <h2>For Library Implementers</h2>
 * <p>Implement this interface to provide the actual GUI functionality.
 * Register your implementation using {@link NebulaGUI#setProvider(NebulaGUIProvider)}.</p>
 * 
 * @author Marcify
 * @since 1.0.0
 */
public interface NebulaGUIProvider {

    /**
     * Creates a new provider instance for the specified plugin.
     * This is the default factory method that implementations should override.
     *
     * @param plugin The plugin instance
     * @return A new provider instance
     * @throws UnsupportedOperationException if no implementation is available
     */
    static NebulaGUIProvider create(Plugin plugin) {
        // This will be overridden by the actual implementation
        // When using the API without the implementation, this throws an exception
        throw new UnsupportedOperationException(
                "No NebulaGUI implementation found! " +
                "Make sure you have the NebulaGUI plugin installed, or " +
                "include the implementation library in your project."
        );
    }

    // ==================== GUI CREATION ====================

    /**
     * Creates a new GUI with the specified size and title.
     *
     * @param size  The inventory size (must be multiple of 9, max 54)
     * @param title The title with legacy color codes (&amp;)
     * @return A new GUI builder
     */
    GUI createGUI(int size, String title);

    /**
     * Creates a new GUI with the specified size and title Component.
     *
     * @param size  The inventory size (must be multiple of 9, max 54)
     * @param title The title component
     * @return A new GUI builder
     */
    GUI createGUI(int size, Component title);

    /**
     * Creates a new GUI with rows and title.
     *
     * @param rows  The number of rows (1-6)
     * @param title The title with legacy color codes
     * @return A new GUI builder
     */
    GUI createGUIRows(int rows, String title);

    // ==================== ITEM CREATION ====================

    /**
     * Creates a new GUIItem with the specified material.
     *
     * @param material The material for the item
     * @return A new GUIItem builder
     */
    GUIItem createItem(Material material);

    /**
     * Creates a new GUIItem from an existing ItemStack.
     *
     * @param itemStack The item stack to copy
     * @return A new GUIItem builder
     */
    GUIItem createItem(ItemStack itemStack);

    /**
     * Creates a filler item (gray stained glass pane with no name).
     *
     * @return A filler GUIItem
     */
    GUIItem createFiller();

    /**
     * Creates a filler item with a custom material.
     *
     * @param material The material for the filler
     * @return A filler GUIItem
     */
    GUIItem createFiller(Material material);

    /**
     * Creates a back button item.
     *
     * @return A back button GUIItem
     */
    GUIItem createBackButton();

    /**
     * Creates a close button item.
     *
     * @return A close button GUIItem
     */
    GUIItem createCloseButton();

    /**
     * Creates a player head item.
     *
     * @param player The player whose head to display
     * @return A player head GUIItem
     */
    GUIItem createPlayerHead(OfflinePlayer player);

    // ==================== PAGINATED GUI ====================

    /**
     * Creates a paginated GUI with a standard layout.
     *
     * @param titleFormat The title format with {page} and {pages} placeholders
     * @param rows        The number of rows (3-6)
     * @return A new PaginatedGUI builder
     */
    PaginatedGUI createPaginatedGUI(String titleFormat, int rows);

    /**
     * Creates a paginated GUI with custom content slots.
     *
     * @param titleFormat  The title format with {page} and {pages} placeholders
     * @param size         The inventory size
     * @param contentSlots The slots where content items will be placed
     * @return A new PaginatedGUI builder
     */
    PaginatedGUI createPaginatedGUI(String titleFormat, int size, int[] contentSlots);

    // ==================== CONFIRMATION GUI ====================

    /**
     * Creates a confirmation GUI.
     *
     * @param title The title of the confirmation dialog
     * @return A new ConfirmationGUI builder
     */
    ConfirmationGUI createConfirmation(String title);

    /**
     * Opens a quick confirmation dialog.
     *
     * @param player      The player to show the dialog to
     * @param title       The title
     * @param description The description lines
     * @param onConfirm   Action to run on confirm
     * @param onCancel    Action to run on cancel (can be null)
     */
    void openConfirmation(Player player, String title, List<String> description,
                          Consumer<Player> onConfirm, Consumer<Player> onCancel);

    // ==================== GUI MANAGEMENT ====================

    /**
     * Opens a GUI for a player.
     *
     * @param player The player
     * @param gui    The GUI to open
     */
    void openGUI(Player player, GUI gui);

    /**
     * Opens a paginated GUI for a player.
     *
     * @param player The player
     * @param gui    The paginated GUI to open
     */
    void openGUI(Player player, PaginatedGUI gui);

    /**
     * Closes any managed GUI for a player.
     *
     * @param player The player
     */
    void closeGUI(Player player);

    /**
     * Checks if a player has a managed GUI open.
     *
     * @param player The player
     * @return True if the player has a managed GUI open
     */
    boolean hasGUIOpen(Player player);

    // ==================== UTILITIES ====================

    /**
     * Creates a text-based progress bar.
     *
     * @param current The current value
     * @param max     The maximum value
     * @param length  The length of the bar in characters
     * @param color   The color code for filled portion (e.g., "a" for green)
     * @return A progress bar string with color codes
     */
    String createProgressBar(int current, int max, int length, String color);

    /**
     * Plays a click sound for the player.
     *
     * @param player The player
     */
    void playClickSound(Player player);

    /**
     * Plays a success sound for the player.
     *
     * @param player The player
     */
    void playSuccessSound(Player player);

    /**
     * Plays an error sound for the player.
     *
     * @param player The player
     */
    void playErrorSound(Player player);

    /**
     * Plays a page turn sound for the player.
     *
     * @param player The player
     */
    void playPageSound(Player player);

    /**
     * Gets the plugin this provider belongs to.
     *
     * @return The plugin
     */
    Plugin getPlugin();
}
