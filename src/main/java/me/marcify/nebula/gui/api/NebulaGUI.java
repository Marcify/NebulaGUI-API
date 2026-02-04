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
 * Main entry point for the NebulaGUI API.
 * Provides static methods for creating and managing GUIs.
 * 
 * <h2>Getting Started</h2>
 * <p>First, initialize the API in your plugin's onEnable():</p>
 * <pre>{@code
 * public class MyPlugin extends JavaPlugin {
 *     @Override
 *     public void onEnable() {
 *         // Initialize NebulaGUI for your plugin
 *         NebulaGUI.init(this);
 *     }
 *     
 *     @Override
 *     public void onDisable() {
 *         // Clean up (optional but recommended)
 *         NebulaGUI.shutdown();
 *     }
 * }
 * }</pre>
 * 
 * <h2>Creating a Simple GUI</h2>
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
 * <h2>Creating a Paginated GUI</h2>
 * <pre>{@code
 * PaginatedGUI gui = NebulaGUI.createPaginatedGUI("&6Items - Page {page}/{pages}", 6);
 * 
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
 * <h2>Creating a Confirmation Dialog</h2>
 * <pre>{@code
 * NebulaGUI.createConfirmation("&cDelete Item?")
 *     .description("&7Are you sure?")
 *     .onConfirm(player -> player.sendMessage("Deleted!"))
 *     .onCancel(player -> player.sendMessage("Cancelled."))
 *     .open(player);
 * }</pre>
 * 
 * @author Marcify
 * @version 1.0.0
 * @since 1.0.0
 */
public final class NebulaGUI {

    private static NebulaGUIProvider provider;

    private NebulaGUI() {
        // Prevent instantiation
    }

    // ==================== INITIALIZATION ====================

    /**
     * Initializes the NebulaGUI API for your plugin.
     * Call this in your plugin's onEnable() method.
     *
     * @param plugin Your plugin instance
     * @throws IllegalStateException if already initialized
     */
    public static void init(Plugin plugin) {
        if (provider != null) {
            throw new IllegalStateException("NebulaGUI is already initialized! " +
                    "Call shutdown() first if you need to reinitialize.");
        }
        provider = NebulaGUIProvider.create(plugin);
    }

    /**
     * Shuts down the NebulaGUI API.
     * Call this in your plugin's onDisable() method.
     */
    public static void shutdown() {
        provider = null;
    }

    /**
     * Checks if the API is initialized.
     *
     * @return true if initialized
     */
    public static boolean isInitialized() {
        return provider != null;
    }

    /**
     * Gets the current provider instance.
     *
     * @return The provider
     * @throws IllegalStateException if not initialized
     */
    public static NebulaGUIProvider getProvider() {
        if (provider == null) {
            throw new IllegalStateException("NebulaGUI is not initialized! " +
                    "Call NebulaGUI.init(plugin) in your onEnable() first.");
        }
        return provider;
    }

    /**
     * Sets a custom provider implementation.
     * For advanced use cases where you want to provide your own implementation.
     *
     * @param customProvider The custom provider
     */
    public static void setProvider(NebulaGUIProvider customProvider) {
        provider = customProvider;
    }

    // ==================== GUI CREATION ====================

    /**
     * Creates a new GUI with the specified size and title.
     *
     * @param size  The inventory size (must be multiple of 9, max 54)
     * @param title The title with legacy color codes (&amp;)
     * @return A new GUI builder
     */
    public static GUI create(int size, String title) {
        return getProvider().createGUI(size, title);
    }

    /**
     * Creates a new GUI with the specified size and title Component.
     *
     * @param size  The inventory size (must be multiple of 9, max 54)
     * @param title The title component
     * @return A new GUI builder
     */
    public static GUI create(int size, Component title) {
        return getProvider().createGUI(size, title);
    }

    /**
     * Creates a new GUI with rows and title.
     *
     * @param rows  The number of rows (1-6)
     * @param title The title with legacy color codes
     * @return A new GUI builder
     */
    public static GUI createRows(int rows, String title) {
        return getProvider().createGUIRows(rows, title);
    }

    // ==================== ITEM CREATION ====================

    /**
     * Creates a new GUIItem with the specified material.
     *
     * @param material The material for the item
     * @return A new GUIItem builder
     */
    public static GUIItem createItem(Material material) {
        return getProvider().createItem(material);
    }

    /**
     * Creates a new GUIItem from an existing ItemStack.
     *
     * @param itemStack The item stack to copy
     * @return A new GUIItem builder
     */
    public static GUIItem createItem(ItemStack itemStack) {
        return getProvider().createItem(itemStack);
    }

    /**
     * Creates a filler item (gray stained glass pane with no name).
     *
     * @return A filler GUIItem
     */
    public static GUIItem createFiller() {
        return getProvider().createFiller();
    }

    /**
     * Creates a filler item with a custom material.
     *
     * @param material The material for the filler
     * @return A filler GUIItem
     */
    public static GUIItem createFiller(Material material) {
        return getProvider().createFiller(material);
    }

    /**
     * Creates a back button item.
     *
     * @return A back button GUIItem
     */
    public static GUIItem createBackButton() {
        return getProvider().createBackButton();
    }

    /**
     * Creates a close button item.
     *
     * @return A close button GUIItem
     */
    public static GUIItem createCloseButton() {
        return getProvider().createCloseButton();
    }

    /**
     * Creates a player head item.
     *
     * @param player The player whose head to display
     * @return A player head GUIItem
     */
    public static GUIItem createPlayerHead(OfflinePlayer player) {
        return getProvider().createPlayerHead(player);
    }

    // ==================== PAGINATED GUI ====================

    /**
     * Creates a paginated GUI with a standard layout.
     *
     * @param titleFormat The title format with {page} and {pages} placeholders
     * @param rows        The number of rows (3-6)
     * @return A new PaginatedGUI builder
     */
    public static PaginatedGUI createPaginatedGUI(String titleFormat, int rows) {
        return getProvider().createPaginatedGUI(titleFormat, rows);
    }

    /**
     * Creates a paginated GUI with custom content slots.
     *
     * @param titleFormat  The title format with {page} and {pages} placeholders
     * @param size         The inventory size
     * @param contentSlots The slots where content items will be placed
     * @return A new PaginatedGUI builder
     */
    public static PaginatedGUI createPaginatedGUI(String titleFormat, int size, int[] contentSlots) {
        return getProvider().createPaginatedGUI(titleFormat, size, contentSlots);
    }

    // ==================== CONFIRMATION GUI ====================

    /**
     * Creates a confirmation GUI.
     *
     * @param title The title of the confirmation dialog
     * @return A new ConfirmationGUI builder
     */
    public static ConfirmationGUI createConfirmation(String title) {
        return getProvider().createConfirmation(title);
    }

    /**
     * Opens a quick confirmation dialog.
     *
     * @param player      The player to show the dialog to
     * @param title       The title
     * @param description The description lines
     * @param onConfirm   Action to run on confirm
     * @param onCancel    Action to run on cancel (can be null)
     */
    public static void openConfirmation(Player player, String title, List<String> description,
                                        Consumer<Player> onConfirm, Consumer<Player> onCancel) {
        getProvider().openConfirmation(player, title, description, onConfirm, onCancel);
    }

    // ==================== GUI MANAGEMENT ====================

    /**
     * Opens a GUI for a player.
     *
     * @param player The player
     * @param gui    The GUI to open
     */
    public static void open(Player player, GUI gui) {
        getProvider().openGUI(player, gui);
    }

    /**
     * Opens a paginated GUI for a player.
     *
     * @param player The player
     * @param gui    The paginated GUI to open
     */
    public static void open(Player player, PaginatedGUI gui) {
        getProvider().openGUI(player, gui);
    }

    /**
     * Closes any managed GUI for a player.
     *
     * @param player The player
     */
    public static void close(Player player) {
        getProvider().closeGUI(player);
    }

    /**
     * Checks if a player has a managed GUI open.
     *
     * @param player The player
     * @return True if the player has a managed GUI open
     */
    public static boolean hasGUIOpen(Player player) {
        return getProvider().hasGUIOpen(player);
    }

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
    public static String createProgressBar(int current, int max, int length, String color) {
        return getProvider().createProgressBar(current, max, length, color);
    }

    /**
     * Plays a click sound for the player.
     *
     * @param player The player
     */
    public static void playClickSound(Player player) {
        getProvider().playClickSound(player);
    }

    /**
     * Plays a success sound for the player.
     *
     * @param player The player
     */
    public static void playSuccessSound(Player player) {
        getProvider().playSuccessSound(player);
    }

    /**
     * Plays an error sound for the player.
     *
     * @param player The player
     */
    public static void playErrorSound(Player player) {
        getProvider().playErrorSound(player);
    }

    /**
     * Plays a page turn sound for the player.
     *
     * @param player The player
     */
    public static void playPageSound(Player player) {
        getProvider().playPageSound(player);
    }
}
