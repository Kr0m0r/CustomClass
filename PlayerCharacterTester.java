public class PlayerCharacterTester {
   public static void main(String[] args) {
      Quest quest = new Quest("The Beginning", "Enter the game", 2, false);
      PlayerCharacter player1 = new PlayerCharacter();
      PlayerCharacter player2 = new PlayerCharacter("Clove", "Cleric", new Quest("It Only Gets Harder", "Kill your first enemy", 10, false));
      PlayerCharacter player3 = new PlayerCharacter("Sam", "Mage", 1, 0, 10, 8, 8, 3, 0.02, 1.5, true, quest);
      System.out.println(player2);
      System.out.println(quest);
      //player2.levelUp();
   }
}