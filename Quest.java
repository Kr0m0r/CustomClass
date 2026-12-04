public class Quest {
   private String name;
   private String description;
   private int xpReward;
   private boolean completed;
   
   public Quest() {
      name = "Basic Quest";
      description = "Do something cool.";
      xpReward = 25;
      completed = false;
   }
   
   public Quest(String name,
                String description,
                int xpReward,
                boolean completed) {
      this.name = name;
      this.description = description;
      this.xpReward = xpReward;
      this.completed = completed;
   }
   
   public void complete() {
      completed = true;
      System.out.println("Quest Complete! " + name);
   }
   public int getXpReward() {
      return xpReward;
   }
   
   public String toString() {
      String toReturn = "";
      toReturn += "Quest: " + name;
      toReturn += "\nRequirement: " + description;
      toReturn += "\nReward: " + xpReward + " xp\n";
      return toReturn;
   }
}