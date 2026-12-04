public class PlayerCharacter {
   
   // instance variables
   private String name;
   private String playerClass;
   private int level;
   private int currentXp;
   private int xpToNextLevel;
   private double maxHealth;
   private double health;
   private double attackPower;
   private double critChance;
   private double critBonus;
   private boolean alive;
   private Quest quest;
   
   // constructors
   
      // default character
   public PlayerCharacter() {
      name = "Joe";
      playerClass = "Warrior";
      level = 1;
      currentXp = 0;
      xpToNextLevel = 10;
      maxHealth = 10.0;
      health = 10.0;
      attackPower = 2.0;
      critChance = 0.02;
      critBonus = 1.5;
      alive = true;
      quest = new Quest();
   }
   
      // new character, used when player creates a new character at level 1
   public PlayerCharacter(String name, String playerClass, Quest quest) {
      this.name = name;
      this.playerClass = playerClass;
      level = 1;
      currentXp = 0;
      xpToNextLevel = 10;
      maxHealth = 10.0;
      health = 10.0;
      attackPower = 2.0;
      critChance = 0.02;
      critBonus = 1.5;
      alive = true;
      this.quest = quest;
   }
   
   
      // fully imported character
   public PlayerCharacter(String name, 
                          String playerClass, 
                          int level, 
                          int currentXp, 
                          int xpToNextLevel, 
                          double maxHealth,
                          double health, 
                          double attackPower, 
                          double critChance, 
                          double critBonus, 
                          boolean alive,
                          Quest quest) {
      this.name = name;
      this.playerClass = playerClass;
      this.level = level;
      this.currentXp = currentXp;
      this.xpToNextLevel = xpToNextLevel;
      this.maxHealth = maxHealth;
      this.health = health;
      this.attackPower = attackPower;
      this.critChance = critChance;
      this.critBonus = critBonus;
      this.alive = alive;
      this.quest = quest;
   }
   
   // getters
   public int getLevel() {
      return level;
   }
   
   public double getMaxHealth() {
      return maxHealth;
   }
   
   // setters
   public void setName(String name) {
      // Changes the character's name
      this.name = name;
   }
   public void setMaxHealth(double maxHealth) {
      this.maxHealth = maxHealth;
   }
   
   // methods
   public void gainXp(int xpToGain) {
      currentXp += xpToGain;
      if (currentXp >= xpToNextLevel) {
         levelUp();
      }
   }
   
   public void levelUp() {
      // Reset xp to 0, add 1 to level, and increase xp requirement
      currentXp = 0;
      maxHealth += 5;
      level++;
      System.out.println("LEVEL UP! You are now level " + level);
      xpToNextLevel *= 1.5;
   }
   
   public double attack(double targetHealth) {
      // Deal damage equal to attackPower * critBonus (if crit) and returns the targets remaining health
      
      // Todo: Change to returning attackPower
      boolean didCrit = crit();
      if (didCrit) {
         System.out.println("CRIT! x" + critBonus);
         targetHealth -= (attackPower * critBonus);
         if (targetHealth <= 0) {
            System.out.println("Killed target");
         }
         return (attackPower * critBonus);
      }
      else {
         targetHealth -= attackPower;
         if (targetHealth <= 0) {
            System.out.println("Killed target");
         }
         return attackPower;
      }
   }
   
   public boolean crit() {
      // Generate random number, return true if < critChance
      if (Math.random() < critChance) {
         return true;
      }
      else {
         return false;
      }
   }
   
   public double takeDamage(double damageTaken) {
      // Changes health according to damageTaken and kills the character if health <= 0
      health -= damageTaken;
      if (health <= 0) {
         health = 0;
         die();
      }
      return health;
   }
   
   public void die() {
      // Kills the character
      health = 0;
      alive = false;
   }
   
   public String toString() {
      String toReturn = "";
      toReturn += "Name: " + name;
      toReturn += "\nClass: " + playerClass;
      toReturn += "\nLevel: " + level;
      toReturn += "\n" + quest;
      return toReturn;
   }
}