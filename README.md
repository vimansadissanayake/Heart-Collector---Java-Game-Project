# 💖 Heart Collector

A fun and engaging Java-based game where you control a boy character to catch falling hearts and score points!

## 🎮 Game Overview

Heart Collector is a simple yet addictive arcade-style game built with Java Swing. Guide your character left and right to catch as many hearts as possible before running out of lives. Each heart you catch earns you 10 points!

## ✨ Features

- **Simple Controls**: Use arrow keys (← →) to move the boy character
- **Three Lives System**: You start with 3 lives - lose them all and it's Game Over!
- **Smooth Gameplay**: 50 FPS animation for smooth, responsive controls
- **Beautiful UI**: Modern dark theme with vibrant red hearts and golden accents
- **Game Over Screen**: Shows your final score with restart and exit options
- **Easy to Play**: Intuitive gameplay mechanics that anyone can enjoy

## 🎯 How to Play

1. **Compile the game:**
   ```bash
   javac HeartCollector.java
   ```

2. **Run the game:**
   ```bash
   java HeartCollector
   ```

3. **Controls:**
   - **LEFT ARROW (←)** - Move character left
   - **RIGHT ARROW (→)** - Move character right
   - **SPACE** - Restart game (when game over)
   - **ESC** - Exit game (when game over)

4. **Objective:**
   - Catch falling hearts with your character
   - Each heart caught = 10 points
   - Miss a heart and lose 1 life
   - Game ends when you lose all 3 lives

## 🎨 Game Components

### Character
- **Boy Character**: A pixel-art styled boy with:
  - Blue shirt
  - Navy blue pants
  - Dark shoes
  - Simple facial features

### Game Elements
- **Falling Hearts**: Red heart shapes that fall from the top of the screen
- **Game Area**: 600x700 pixel window with dark themed background
- **Score Display**: Large golden score counter at the bottom
- **Lives Counter**: Shows remaining lives in top-left corner

## 🛠️ Technical Details

### Built With
- **Language**: Java
- **GUI Framework**: Java Swing
- **Graphics**: Java 2D Graphics API

### Requirements
- Java Development Kit (JDK) 8 or higher
- No external dependencies required

### Code Structure
- `HeartCollector` - Main game class extending JPanel
- `Particle` - Inner class for particle effects (prepared for future enhancements)
- Event handling for keyboard input
- Timer-based game loop (20ms updates = 50 FPS)

## 📊 Game Mechanics

| Aspect | Details |
|--------|---------|
| Window Size | 600 × 700 pixels |
| Game Area | 560 × 500 pixels (centered) |
| Frame Rate | 50 FPS (20ms timer) |
| Heart Speed | 3 pixels per frame |
| Points Per Heart | 10 points |
| Starting Lives | 3 lives |
| Game Over Condition | Lives ≤ 0 |

## 🎮 Gameplay Features

- Smooth 50 FPS animation
- Responsive keyboard controls
- Fair collision detection
- Clean, modern UI design
- Easy restart functionality
- Anti-aliased graphics for smooth visuals
- Mouse click to regain focus

### Installation
1. Clone the repository or download the file
2. Save as `HeartCollector.java`
3. Open terminal/command prompt in the file directory

### Quick Start
```bash
javac HeartCollector.java
java HeartCollector
```

## 📝 Game States

### Playing State
- Hearts fall continuously from top
- Boy character moves with arrow keys
- Score increases when catching hearts
- Lives decrease when missing hearts

### Game Over State
- All game elements freeze
- Game over overlay appears with:
  - "GAME OVER" message
  - Final score display
  - Restart instructions (SPACE)
  - Exit instructions (ESC)

## 🚀 Future Enhancement Ideas

- Add sound effects and background music
- Implement difficulty levels with increasing heart speed
- Add different heart types (bonus hearts, special items)
- High score leaderboard
- Multiple game modes
- Mobile touch controls
- Particle explosion effects on catch
- Power-ups and obstacles

## 👨‍💻 Author

I Created this game as a fun Java Swing game project.


## 📞 Support

If you encounter any issues:

Mail : charuniedu@gmail.com
---

**Enjoy playing Heart Collector! 💖**

Try to beat your high score and see how many hearts you can catch! 🎮
