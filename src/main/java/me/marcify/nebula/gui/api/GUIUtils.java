package me.marcify.nebula.gui.api;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Material;

import java.util.ArrayList;
import java.util.List;

/**
 * Utility methods for creating common GUI elements.
 * These are static helper methods that don't require initialization.
 * 
 * @author Marcify
 * @since 1.0.0
 */
public final class GUIUtils {

    private GUIUtils() {
        // Utility class
    }

    // ==================== SLOT CALCULATIONS ====================

    /**
     * Converts row and column to slot index.
     *
     * @param row    The row (0-5)
     * @param column The column (0-8)
     * @return The slot index
     */
    public static int slot(int row, int column) {
        return row * 9 + column;
    }

    /**
     * Gets the center slot of a row.
     *
     * @param row The row (0-5)
     * @return The center slot of that row
     */
    public static int centerSlot(int row) {
        return row * 9 + 4;
    }

    /**
     * Gets slots for a centered row of items.
     *
     * @param row   The row (0-5)
     * @param count The number of items (1-9)
     * @return Array of slot indices
     */
    public static int[] centeredSlots(int row, int count) {
        count = Math.max(1, Math.min(9, count));
        int[] slots = new int[count];
        int start = (9 - count) / 2;
        for (int i = 0; i < count; i++) {
            slots[i] = row * 9 + start + i;
        }
        return slots;
    }

    /**
     * Gets all slots in a row.
     *
     * @param row The row (0-5)
     * @return Array of slot indices for that row
     */
    public static int[] rowSlots(int row) {
        int[] slots = new int[9];
        int start = row * 9;
        for (int i = 0; i < 9; i++) {
            slots[i] = start + i;
        }
        return slots;
    }

    /**
     * Gets all slots in a column.
     *
     * @param column The column (0-8)
     * @param rows   The number of rows in the inventory
     * @return Array of slot indices for that column
     */
    public static int[] columnSlots(int column, int rows) {
        int[] slots = new int[rows];
        for (int i = 0; i < rows; i++) {
            slots[i] = i * 9 + column;
        }
        return slots;
    }

    /**
     * Gets border slots for an inventory.
     *
     * @param rows The number of rows
     * @return Array of border slot indices
     */
    public static int[] borderSlots(int rows) {
        List<Integer> slots = new ArrayList<>();
        int size = rows * 9;

        for (int i = 0; i < size; i++) {
            int row = i / 9;
            int col = i % 9;

            if (row == 0 || row == rows - 1 || col == 0 || col == 8) {
                slots.add(i);
            }
        }

        return slots.stream().mapToInt(Integer::intValue).toArray();
    }

    /**
     * Gets inner slots (non-border) for an inventory.
     *
     * @param rows The number of rows
     * @return Array of inner slot indices
     */
    public static int[] innerSlots(int rows) {
        List<Integer> slots = new ArrayList<>();

        for (int row = 1; row < rows - 1; row++) {
            for (int col = 1; col < 8; col++) {
                slots.add(row * 9 + col);
            }
        }

        return slots.stream().mapToInt(Integer::intValue).toArray();
    }

    /**
     * Gets content slots for a standard paginated GUI layout.
     * Content fills the middle rows, leaving top and bottom for navigation.
     *
     * @param rows The number of rows (3-6)
     * @return Array of content slot indices
     */
    public static int[] paginatedContentSlots(int rows) {
        rows = Math.max(3, Math.min(6, rows));
        List<Integer> slots = new ArrayList<>();

        for (int row = 1; row < rows - 1; row++) {
            for (int col = 0; col < 9; col++) {
                slots.add(row * 9 + col);
            }
        }

        return slots.stream().mapToInt(Integer::intValue).toArray();
    }

    // ==================== LORE HELPERS ====================

    /**
     * Creates a status lore line.
     *
     * @param label The label
     * @param value The value
     * @param color The color for the value
     * @return A formatted component
     */
    public static Component statusLine(String label, String value, NamedTextColor color) {
        return Component.text(label + ": ", NamedTextColor.GRAY)
                .append(Component.text(value, color));
    }

    /**
     * Creates a status lore line with bold value.
     *
     * @param label The label
     * @param value The value
     * @param color The color for the value
     * @return A formatted component
     */
    public static Component statusLineBold(String label, String value, NamedTextColor color) {
        return Component.text(label + ": ", NamedTextColor.GRAY)
                .append(Component.text(value, color, TextDecoration.BOLD));
    }

    /**
     * Creates an "unlocked" status component.
     *
     * @return A green "✓ UNLOCKED" component
     */
    public static Component unlockedStatus() {
        return Component.text("✓ UNLOCKED", NamedTextColor.GREEN);
    }

    /**
     * Creates a "locked" status component.
     *
     * @return A red "✗ LOCKED" component
     */
    public static Component lockedStatus() {
        return Component.text("✗ LOCKED", NamedTextColor.RED);
    }

    /**
     * Creates a "click to" action hint.
     *
     * @param action The action (e.g., "view", "select", "confirm")
     * @return A formatted hint component
     */
    public static Component clickHint(String action) {
        return Component.text("Click to " + action, NamedTextColor.YELLOW);
    }

    /**
     * Creates an empty line component.
     *
     * @return An empty component
     */
    public static Component emptyLine() {
        return Component.empty();
    }

    // ==================== MATERIAL HELPERS ====================

    /**
     * Gets a colored glass pane material.
     *
     * @param color The color name (e.g., "red", "blue", "green")
     * @return The corresponding stained glass pane material
     */
    public static Material coloredGlass(String color) {
        return switch (color.toLowerCase()) {
            case "white" -> Material.WHITE_STAINED_GLASS_PANE;
            case "orange" -> Material.ORANGE_STAINED_GLASS_PANE;
            case "magenta" -> Material.MAGENTA_STAINED_GLASS_PANE;
            case "light_blue", "lightblue" -> Material.LIGHT_BLUE_STAINED_GLASS_PANE;
            case "yellow" -> Material.YELLOW_STAINED_GLASS_PANE;
            case "lime" -> Material.LIME_STAINED_GLASS_PANE;
            case "pink" -> Material.PINK_STAINED_GLASS_PANE;
            case "gray", "grey" -> Material.GRAY_STAINED_GLASS_PANE;
            case "light_gray", "lightgray", "silver" -> Material.LIGHT_GRAY_STAINED_GLASS_PANE;
            case "cyan" -> Material.CYAN_STAINED_GLASS_PANE;
            case "purple" -> Material.PURPLE_STAINED_GLASS_PANE;
            case "blue" -> Material.BLUE_STAINED_GLASS_PANE;
            case "brown" -> Material.BROWN_STAINED_GLASS_PANE;
            case "green" -> Material.GREEN_STAINED_GLASS_PANE;
            case "red" -> Material.RED_STAINED_GLASS_PANE;
            case "black" -> Material.BLACK_STAINED_GLASS_PANE;
            default -> Material.GRAY_STAINED_GLASS_PANE;
        };
    }

    /**
     * Gets a colored wool material.
     *
     * @param color The color name
     * @return The corresponding wool material
     */
    public static Material coloredWool(String color) {
        return switch (color.toLowerCase()) {
            case "white" -> Material.WHITE_WOOL;
            case "orange" -> Material.ORANGE_WOOL;
            case "magenta" -> Material.MAGENTA_WOOL;
            case "light_blue", "lightblue" -> Material.LIGHT_BLUE_WOOL;
            case "yellow" -> Material.YELLOW_WOOL;
            case "lime" -> Material.LIME_WOOL;
            case "pink" -> Material.PINK_WOOL;
            case "gray", "grey" -> Material.GRAY_WOOL;
            case "light_gray", "lightgray", "silver" -> Material.LIGHT_GRAY_WOOL;
            case "cyan" -> Material.CYAN_WOOL;
            case "purple" -> Material.PURPLE_WOOL;
            case "blue" -> Material.BLUE_WOOL;
            case "brown" -> Material.BROWN_WOOL;
            case "green" -> Material.GREEN_WOOL;
            case "red" -> Material.RED_WOOL;
            case "black" -> Material.BLACK_WOOL;
            default -> Material.WHITE_WOOL;
        };
    }

    /**
     * Gets a colored concrete material.
     *
     * @param color The color name
     * @return The corresponding concrete material
     */
    public static Material coloredConcrete(String color) {
        return switch (color.toLowerCase()) {
            case "white" -> Material.WHITE_CONCRETE;
            case "orange" -> Material.ORANGE_CONCRETE;
            case "magenta" -> Material.MAGENTA_CONCRETE;
            case "light_blue", "lightblue" -> Material.LIGHT_BLUE_CONCRETE;
            case "yellow" -> Material.YELLOW_CONCRETE;
            case "lime" -> Material.LIME_CONCRETE;
            case "pink" -> Material.PINK_CONCRETE;
            case "gray", "grey" -> Material.GRAY_CONCRETE;
            case "light_gray", "lightgray", "silver" -> Material.LIGHT_GRAY_CONCRETE;
            case "cyan" -> Material.CYAN_CONCRETE;
            case "purple" -> Material.PURPLE_CONCRETE;
            case "blue" -> Material.BLUE_CONCRETE;
            case "brown" -> Material.BROWN_CONCRETE;
            case "green" -> Material.GREEN_CONCRETE;
            case "red" -> Material.RED_CONCRETE;
            case "black" -> Material.BLACK_CONCRETE;
            default -> Material.WHITE_CONCRETE;
        };
    }

    // ==================== PROGRESS BAR ====================

    /**
     * Creates a text-based progress bar component.
     *
     * @param current     The current value
     * @param max         The maximum value
     * @param length      The length of the bar in characters
     * @param filledColor The color for filled portion
     * @return A progress bar component
     */
    public static Component progressBar(int current, int max, int length, NamedTextColor filledColor) {
        if (max <= 0) {
            return Component.text("▰".repeat(length), filledColor);
        }
        int filled = (int) ((double) current / max * length);
        filled = Math.min(filled, length);
        return Component.text("▰".repeat(filled), filledColor)
                .append(Component.text("▱".repeat(length - filled), NamedTextColor.DARK_GRAY));
    }

    /**
     * Creates a text-based progress bar with custom characters.
     *
     * @param current     The current value
     * @param max         The maximum value
     * @param length      The length of the bar
     * @param filledChar  The character for filled portion
     * @param emptyChar   The character for empty portion
     * @param filledColor The color for filled portion
     * @param emptyColor  The color for empty portion
     * @return A progress bar component
     */
    public static Component progressBar(int current, int max, int length,
                                         String filledChar, String emptyChar,
                                         NamedTextColor filledColor, NamedTextColor emptyColor) {
        if (max <= 0) {
            return Component.text(filledChar.repeat(length), filledColor);
        }
        int filled = (int) ((double) current / max * length);
        filled = Math.min(filled, length);
        return Component.text(filledChar.repeat(filled), filledColor)
                .append(Component.text(emptyChar.repeat(length - filled), emptyColor));
    }

    /**
     * Creates a legacy string progress bar.
     *
     * @param current     The current value
     * @param max         The maximum value
     * @param length      The length of the bar
     * @param filledColor The color code for filled (e.g., "a" for green)
     * @param emptyColor  The color code for empty (e.g., "8" for dark gray)
     * @return A progress bar string with color codes
     */
    public static String progressBarLegacy(int current, int max, int length,
                                            String filledColor, String emptyColor) {
        if (max <= 0) {
            return "&" + filledColor + "▰".repeat(length);
        }
        int filled = (int) ((double) current / max * length);
        filled = Math.min(filled, length);
        return "&" + filledColor + "▰".repeat(filled) +
               "&" + emptyColor + "▱".repeat(length - filled);
    }
}
