package me.marcify.nebula.gui.api;

import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;

/**
 * Functional interface for handling GUI click events.
 * 
 * <h2>Usage Example</h2>
 * <pre>{@code
 * GUIItem item = NebulaGUI.createItem(Material.DIAMOND)
 *     .name("&bClick Me!")
 *     .onClick((player, clickType, item) -> {
 *         if (clickType == ClickType.LEFT) {
 *             player.sendMessage("Left clicked!");
 *         } else if (clickType == ClickType.RIGHT) {
 *             player.sendMessage("Right clicked!");
 *         }
 *     });
 * }</pre>
 * 
 * @author Marcify
 * @since 1.0.0
 */
@FunctionalInterface
public interface ClickHandler {

    /**
     * Called when a player clicks an item in the GUI.
     *
     * @param player    The player who clicked
     * @param clickType The type of click (LEFT, RIGHT, SHIFT_LEFT, etc.)
     * @param item      The item that was clicked
     */
    void onClick(Player player, ClickType clickType, ItemStack item);

    /**
     * Creates a handler that does nothing (for decorative items).
     *
     * @return An empty click handler
     */
    static ClickHandler empty() {
        return (player, clickType, item) -> {};
    }

    /**
     * Creates a handler that closes the inventory.
     *
     * @return A click handler that closes the inventory
     */
    static ClickHandler close() {
        return (player, clickType, item) -> player.closeInventory();
    }

    /**
     * Creates a handler that runs a command as the player.
     *
     * @param command The command to run (without leading /)
     * @return A click handler that runs the command
     */
    static ClickHandler command(String command) {
        return (player, clickType, item) -> {
            player.closeInventory();
            player.performCommand(command);
        };
    }

    /**
     * Creates a handler that sends a message to the player.
     *
     * @param message The message to send
     * @return A click handler that sends the message
     */
    static ClickHandler message(String message) {
        return (player, clickType, item) -> player.sendMessage(message);
    }
}
