# Turn-Based RPG Simulator

A console-based turn-based RPG battle system written in Java. Battle against randomly generated enemies, manage your inventory, and defeat progressively challenging opponents using strategic combat decisions.

## Table of Contents

- [Features](#features)
- [Technology Stack](#technology-stack)
- [Getting Started](#getting-started)
- [Game Mechanics](#game-mechanics)
- [Character Classes](#character-classes)
- [Items & Inventory](#items--inventory)
- [Battle System](#battle-system)
- [Combat Strategy](#combat-strategy)
- [Project Structure](#project-structure)
- [How to Play](#how-to-play)
- [Class Hierarchy & Design](#class-hierarchy--design)
- [Contributing](#contributing)
- [License](#license)

## Features

✅ **Three Unique Character Classes**
- Warrior: High HP and Defense, moderate attack
- Mage: High Attack, lower HP and Defense
- Archer: Balanced stats with ranged specialization

✅ **Strategic Combat System**
- Three action types per turn: Attack, Special Move, Use Item
- Type advantage/disadvantage multipliers (rock-paper-scissors style)
- Cooldown system for special abilities

✅ **Rich Item System**
- Healing Potion: Restores 40 HP
- Attack Buff Potion: Increases ATK by 10
- Fire Bomb: Deals 30 damage to enemy
- Cooldown Restore Potion: Resets special move cooldown

✅ **Enemy AI**
- Random enemy generation
- Intelligent item usage (30% chance per turn)
- Special move usage strategy

✅ **Progression System**
- Random loot drops after each victory
- Persistent inventory between battles
- Continuous wave battles

✅ **Real-time Battle Statistics**
- Live HP tracking
- Attack and Defense display
- Special move cooldown monitoring

## Technology Stack

- **Language**: Java
- **Java Version**: Java 8 or higher
- **Architecture**: Object-Oriented Design (OOP)
- **Input**: Console/Scanner
- **Design Patterns**: Strategy Pattern (Items), Abstract Factory (Characters)

## Getting Started

### Prerequisites

- Java Development Kit (JDK) 8 or higher
- Any IDE (IntelliJ IDEA, Eclipse, VS Code) or command line

### Installation

1. **Clone the repository**

```bash
git clone https://github.com/YoussefShaher/Turn-Based-RPG-Simulator.git
cd Turn-Based-RPG-Simulator
```

2. **Compile all Java files**

```bash
javac *.java
```

3. **Run the application**

```bash
java Main
```

## Game Mechanics

### Type Advantage System

The game features a rock-paper-scissors type advantage system:

```
Mage    has 1.2x advantage over Warrior
Warrior has 1.2x advantage over Archer
Archer  has 1.2x advantage over Mage

Warrior has 0.8x disadvantage against Mage
Archer  has 0.8x disadvantage against Warrior
Mage    has 0.8x disadvantage against Archer
```

### Damage Calculation

```
Base Damage = Attack - Target Defense
Final Damage = Base Damage × Type Multiplier
```

### Special Move Cooldown

- Each special move has a 4-round cooldown
- Cooldown decreases by 1 each round
- Can be reset using Cooldown Potion

## Character Classes

### Warrior

```
HP:       200 (Highest)
Attack:   25
Defense:  20 (Highest)
Special:  SHIELD BASH
          Damage: Attack + 10
          Cooldown: 4 rounds
```

**Strengths**: High HP, excellent defense  
**Weaknesses**: Lower attack, weak against Mage  
**Best For**: Absorbing damage and sustained combat

### Mage

```
HP:       160 (Lowest)
Attack:   35 (Highest)
Defense:  15 (Lowest)
Special:  FIREBALL
          Damage: Attack + 20
          Cooldown: 4 rounds
```

**Strengths**: Highest attack and special damage  
**Weaknesses**: Low HP and defense, fragile  
**Best For**: Burst damage and aggressive play

### Archer

```
HP:       180
Attack:   20
Defense:  18
Special:  SNIPE SHOT
          Damage: Attack + 15
          Cooldown: 4 rounds
```

**Strengths**: Balanced stats, strong against Mage  
**Weaknesses**: No clear strength, balanced  
**Best For**: Flexible gameplay and type advantage

## Items & Inventory

### Available Items

| Item | Effect | Target | Consumable |
|------|--------|--------|-----------|
| **Healing Potion** | Restore 40 HP | Self | Yes |
| **Attack Buff Potion** | +10 Attack | Self | Yes |
| **Fire Bomb** | 30 damage | Enemy | Yes |
| **Cooldown Potion** | Reset special CD | Self | Yes |

### Inventory System

- **Starting Inventory**: 3 items (Healing Potion, Attack Buff Potion, Fire Bomb)
- **Max Items**: Unlimited
- **Drops**: Random item rewards after each victory
- **Persistence**: Inventory carries over between battles

## Battle System

### Battle Flow

1. **Initialization**
   - Player HP fully restored
   - Special cooldowns reset
   - Enemy spawned randomly
   - Enemy receives random starting items

2. **Turn Structure**
   ```
   Player Turn → Enemy Turn → Cooldown Tick → Next Round
   ```

3. **Victory Conditions**
   - Player wins: Receive random item reward
   - Player loses: Game over
   - Continue: Option to fight next enemy

### Battle Actions

**1. Attack**
- Deal base damage (Attack - Enemy Defense)
- Apply type advantage multiplier
- No cooldown

**2. Special Move**
- Deal enhanced damage (Attack + bonus)
- Has 4-round cooldown
- 50% chance for enemy to use (if available)

**3. Use Item**
- Select from inventory
- Auto-consume after use
- Can target self or enemy based on item type

### Enemy AI

The enemy follows this decision tree:
```
If has items AND rand(100) < 30:
    Use random item
Else:
    If rand(3) == 0:
        Use special move
    Else:
        Regular attack
```

## Combat Strategy

### Warrior Strategy
1. Use SHIELD BASH when available for +10 damage
2. Attack buff + regular attacks for consistent damage
3. Use healing potions to maintain HP advantage
4. Exploit weakness against other Warriors

### Mage Strategy
1. Use FIREBALL (Attack+20) for maximum burst damage
2. Attack is already high (35), so focus on special moves
3. Use healing potions aggressively due to low defense
4. Keep distance (metaphorically) with high damage output

### Archer Strategy
1. Take advantage of Mage type weakness
2. Use SNIPE SHOT when available
3. Mix attack buff potions with regular attacks
4. Balanced approach for versatility

## Project Structure

```
Turn-Based-RPG-Simulator/
├── Main.java                  # Entry point and game loop
├── BattleManager.java         # Battle logic and turn management
├── Character.java             # Abstract base class for all characters
├── Warrior.java               # Warrior character implementation
├── Mage.java                  # Mage character implementation
├── Archer.java                # Archer character implementation
├── Item.java                  # Item interface
├── HealingPotion.java         # Healing item implementation
├── AttackBuffPotion.java      # Attack boost item implementation
├── FireBomb.java              # Damage item implementation
├── CooldownPotion.java        # Cooldown reset item implementation
└── README.md                  # This file
```

## How to Play

### Step 1: Start the Game

```bash
java Main
```

### Step 2: Choose Your Character

```
Choose your character:
1) Warrior - HP:200 ATK:25 DEF:20 Special: SHIELD BASH
2) Mage - HP:160 ATK:35 DEF:15 Special: FIREBALL
3) Archer - HP:180 ATK:20 DEF:18 Special: SNIPE SHOT
```

### Step 3: Battle

```
Your Turn: 
1) Attack         - Deal normal damage
2) Special        - Use powerful special move
3) Use Item       - Use item from inventory
```

### Step 4: Manage Your Inventory

- View available items
- Select item to use
- Restock on victories

### Step 5: Continue or Quit

After each victory, choose to fight another enemy or quit the game.

### Example Battle

```
===== BATTLE START =====

-- ROUND STATS --
Warrior | HP: 200/200 | ATK: 25 | DEF: 20 | Special CD: 0
Enemy Mage | HP: 160/160 | ATK: 35 | DEF: 15 | Special CD: 0

Your Turn: 1) Attack 2) Special 3) Use Item
1
Warrior attacks Enemy Mage for 42 damage!

Enemy Turn:
Enemy Mage casts FIREBALL for 55 damage!

-- ROUND STATS --
Warrior | HP: 145/200 | ATK: 25 | DEF: 20 | Special CD: 3
Enemy Mage | HP: 118/160 | ATK: 35 | DEF: 15 | Special CD: 3

...
```

## Class Hierarchy & Design

### Object-Oriented Design

**Abstract Base Class: Character**
```java
public abstract class Character {
    protected String name;
    protected int hp, maxHp, attack, defense;
    protected int specialCooldown;
    
    public abstract void specialMove(Character target);
    public abstract String specialDescription();
}
```

**Concrete Classes**
- `Warrior extends Character`
- `Mage extends Character`
- `Archer extends Character`

**Item Interface**
```java
public interface Item {
    String getName();
    boolean use(Character user, Character target);
    boolean targetsEnemy();
    String description();
}
```

**Item Implementations**
- `HealingPotion implements Item`
- `AttackBuffPotion implements Item`
- `FireBomb implements Item`
- `CooldownPotion implements Item`

### Design Patterns Used

1. **Abstract Factory Pattern**: Character creation
2. **Strategy Pattern**: Item behaviors
3. **Template Method Pattern**: Battle system flow
4. **State Pattern**: Cooldown management

## Advanced Strategies

### Exploit Type Advantages
- Pick Mage to counter Warrior enemies
- Pick Warrior to counter Archer enemies
- Pick Archer to counter Mage enemies

### Resource Management
- Save healing potions for critical HP situations
- Use attack buffs before strong attacks
- Manage special move cooldowns wisely

### Early Game
- Focus on surviving with defensive plays
- Build up inventory with drops
- Learn enemy patterns

### Late Game
- Aggressive special move usage
- Item efficiency over conservation
- Type advantage exploitation

## Troubleshooting

### Issue: "Exception in thread 'main': java.util.InputMismatchException"
**Solution**: Make sure to enter valid integer choices (1, 2, or 3)

### Issue: Game exits immediately
**Solution**: Ensure all Java files are compiled with `javac *.java`

### Issue: "class not found" errors
**Solution**: Compile all files: `javac *.java` from the project directory

## Future Enhancements

Potential features for future versions:
- 🎮 More character classes (Paladin, Rogue, Druid)
- 🏆 Level system and stat progression
- 💰 Currency and shop system
- 🎯 More item types (armor, weapons, potions)
- 🤖 Advanced enemy AI strategies
- 📊 Battle statistics and achievements
- 💾 Save/load game functionality
- 🎭 Boss battles with unique mechanics
- ⚔️ Multiplayer PvP battles
- 🌟 Status effects (poison, stun, burn, freeze)

## Contributing

Contributions are welcome! Here's how you can help:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## Code Style Guidelines

- Follow Java naming conventions (camelCase)
- Use meaningful variable and method names
- Add comments for complex logic
- Maintain consistent indentation
- Keep classes focused on single responsibility

## License

This project is open source and available under the MIT License.

## Author

**Youssef Shaher**
- GitHub: [@YoussefShaher](https://github.com/YoussefShaher)

## Support

For issues, questions, or suggestions:
- Open an issue on GitHub
- Check existing issues for solutions
- Contact the development team

## Acknowledgments

- Inspired by classic turn-based RPGs
- Java community for excellent documentation
- Contributors and testers

## Game Balance Notes

### Warrior
- Balanced offense and defense
- Best for beginners
- Strong against Archer

### Mage
- High risk, high reward
- Best for aggressive players
- Strong against Warrior

### Archer
- Versatile and balanced
- Best for strategic players
- Strong against Mage

---

**Version**: 1.0  
**Last Updated**: May 2026  
**Repository**: [Turn-Based-RPG-Simulator](https://github.com/YoussefShaher/Turn-Based-RPG-Simulator)

## Quick Start Command

```bash
git clone https://github.com/YoussefShaher/Turn-Based-RPG-Simulator.git
cd Turn-Based-RPG-Simulator
javac *.java
java Main
```

Enjoy your RPG adventure! 🎮⚔️
