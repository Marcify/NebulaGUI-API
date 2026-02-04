/**
 * NebulaGUI API - A powerful and easy-to-use GUI API for Minecraft plugins.
 * 
 * <h2>Overview</h2>
 * <p>NebulaGUI provides a fluent API for creating inventory-based GUIs in Minecraft.
 * It supports regular GUIs, paginated GUIs, and confirmation dialogs out of the box.</p>
 * 
 * <h2>Quick Start</h2>
 * <pre>{@code
 * // Initialize in onEnable()
 * NebulaGUI.init(this);
 * 
 * // Create a simple GUI
 * GUI gui = NebulaGUI.create(27, "&6My Menu")
 *     .fillBorder()
 *     .setItem(13, NebulaGUI.createItem(Material.DIAMOND)
 *         .name("&bDiamond")
 *         .onClick((player, click, item) -> {
 *             player.sendMessage("Clicked!");
 *         }));
 * 
 * NebulaGUI.open(player, gui);
 * }</pre>
 * 
 * <h2>Main Classes</h2>
 * <ul>
 *   <li>{@link me.marcify.nebula.gui.api.NebulaGUI} - Main entry point with static factory methods</li>
 *   <li>{@link me.marcify.nebula.gui.api.GUI} - Regular inventory GUI builder</li>
 *   <li>{@link me.marcify.nebula.gui.api.GUIItem} - Item builder with click handlers</li>
 *   <li>{@link me.marcify.nebula.gui.api.PaginatedGUI} - Multi-page GUI builder</li>
 *   <li>{@link me.marcify.nebula.gui.api.ConfirmationGUI} - Confirmation dialog builder</li>
 *   <li>{@link me.marcify.nebula.gui.api.ClickHandler} - Click event handler interface</li>
 *   <li>{@link me.marcify.nebula.gui.api.GUIUtils} - Utility methods for slot calculations</li>
 * </ul>
 * 
 * @author Marcify
 * @version 1.0.0
 * @since 1.0.0
 */
package me.marcify.nebula.gui.api;
