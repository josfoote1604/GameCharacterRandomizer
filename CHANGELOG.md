## UI & Experience Overhaul

## Version 1.2.0

### **Global Theme & Visual Polish**
- **New GCR Dark Theme**: Implemented a gaming-inspired dark aesthetic featuring a "Midnight" palette with high-contrast accent colors.
- **Edge-to-Edge Support**: The UI now draws behind the status bar for a modern, immersive look, with dynamic padding to handle notches and system bars on all devices.
- **Micro-Polish**: Added subtle card elevations, pressed ripple effects, and consistent corner radii (`22dp`) across the entire application.

### **Game Selection Screen**
- **Card-Based Navigation**: Replaced flat buttons with rich `MaterialCardView` tiles.
- **Enhanced Identity**: Each game card now features a left-aligned icon, descriptive subtitles, and a navigation chevron.
- **Dynamic Accents**: Cards now feature a subtle 1dp border matching the specific game's brand color (Smite Gold, R6 Green, Overwatch Orange).

### **Party Setup Screen**
- **Segmented Mode Toggle**: Completely redesigned the randomizer mode selector into a sleek, filled toggle group that provides clear visual feedback using the active game's accent color.
- **Improved Player Inputs**:
    - Added circular **player slot numbers (1–5)** for better list orientation.
    - Swapped heavy remove buttons for subtle, clean icon buttons.
    - Updated text input styles with better contrast for hints and labels on dark backgrounds.
- **Layout Fixes**: Corrected header clipping and scroll behavior to ensure the "Party" card is never cut off at the top.

### **Assignments Screen**
- **Circular Portraits**: Swapped radio-style rings for circular character portraits using `ShapeableImageView`.
- **Contextual Chips**: Added a secondary "Mode" chip in the header so users can instantly see if the results were "Balanced" or "Random."
- **Refined R6 Grid**:
    - **Uniform Sizing**: Attack and Defense cards are now locked to equal heights for a perfect grid layout.
    - **Auto-Sizing Text**: Operator names and roles now dynamically shrink to fit, ensuring long titles like "Support / Anti-Gadget" never get clipped.
    - **Header Hierarchy**: Moved "Attack" and "Defense" labels to high-level column headers for a cleaner, less repetitive look.

---

## R6 Randomizer Revamp

## Version 1.1.0 

- **Dual-Role Assignments**: The Rainbow Six Siege randomizer now assigns each player both an attacker and a defender in the same shuffle.
- **Categorized Operators**: Attackers and defenders are now broken into distinct categories (e.g., Hard Breacher, Anchor) to support balanced team compositions.
- **Balanced Mode**: A new "Balanced" mode ensures a good mix of operator categories for each team, while the "Completely Random" mode remains available.
- **No Duplicate Operators**: The randomizer now ensures that no two players are assigned the same operator in the same shuffle.
- **New UI**: The assignment screen for R6 has been redesigned with a side-by-side, color-coded layout to clearly distinguish between attackers (red) and defenders (blue).
- **Full Operator Roster**: The randomizer now includes the complete list of all operators in Rainbow Six Siege.
