package me.marcify.nebula.gui.api;

import org.bukkit.Material;
import org.bukkit.entity.Player;

import java.util.List;
import java.util.function.Consumer;

/**
 * A pre-built confirmation GUI interface with confirm/cancel buttons.
 * Useful for dangerous actions that require user confirmation.
 * 
 * <h2>Usage Example</h2>
 * <pre>{@code
 * NebulaGUI.createConfirmation("&cDelete Item?")
 *     .description("&7Are you sure you want to delete this item?")
 *     .description("&7This action cannot be undone!")
 *     .onConfirm(player -> {
 *         // Delete the item
 *         player.sendMessage("&aItem deleted!");
 *     })
 *     .onCancel(player -> {
 *         player.sendMessage("&7Cancelled.");
 *     })
 *     .open(player);
 * }</pre>
 * 
 * @author Marcify
 * @since 1.0.0
 */
public interface ConfirmationGUI {

    // ==================== DESCRIPTION ====================

    /**
     * Adds a description line.
     *
     * @param line The description line
     * @return This GUI for chaining
     */
    ConfirmationGUI description(String line);

    /**
     * Sets multiple description lines.
     *
     * @param lines The description lines
     * @return This GUI for chaining
     */
    ConfirmationGUI description(List<String> lines);

    // ==================== ACTIONS ====================

    /**
     * Sets the confirm action.
     *
     * @param action The action to run on confirm
     * @return This GUI for chaining
     */
    ConfirmationGUI onConfirm(Consumer<Player> action);

    /**
     * Sets the cancel action.
     *
     * @param action The action to run on cancel
     * @return This GUI for chaining
     */
    ConfirmationGUI onCancel(Consumer<Player> action);

    // ==================== CUSTOMIZATION ====================

    /**
     * Sets the confirm button material.
     *
     * @param material The material
     * @return This GUI for chaining
     */
    ConfirmationGUI confirmMaterial(Material material);

    /**
     * Sets the cancel button material.
     *
     * @param material The material
     * @return This GUI for chaining
     */
    ConfirmationGUI cancelMaterial(Material material);

    /**
     * Sets the info item material.
     *
     * @param material The material
     * @return This GUI for chaining
     */
    ConfirmationGUI infoMaterial(Material material);

    /**
     * Sets the confirm button text.
     *
     * @param text The text with color codes
     * @return This GUI for chaining
     */
    ConfirmationGUI confirmText(String text);

    /**
     * Sets the cancel button text.
     *
     * @param text The text with color codes
     * @return This GUI for chaining
     */
    ConfirmationGUI cancelText(String text);

    // ==================== BUILD & OPEN ====================

    /**
     * Builds and returns the GUI.
     *
     * @return The built GUI
     */
    GUI build();

    /**
     * Opens the confirmation GUI for a player.
     * This method handles registration with the GUI manager automatically.
     *
     * @param player The player
     */
    void open(Player player);

    // ==================== STATIC FACTORY ====================

    /**
     * Creates a new confirmation GUI.
     * Note: Use {@link NebulaGUI#createConfirmation(String)} instead for proper implementation.
     *
     * @param title The title of the GUI
     * @return A new ConfirmationGUI builder
     */
    static ConfirmationGUI create(String title) {
        return NebulaGUI.createConfirmation(title);
    }
}
