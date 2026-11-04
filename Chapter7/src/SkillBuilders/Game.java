package SkillBuilders;

public class Game {

	public static void main(String[] args)
	{
	//Create instance (objects) from the GameCharacter Class
	GameCharacter player1 = new GameCharacter("Hero", 100);//Instance 1
	GameCharacter player2 = new GameCharacter("Villan", 85);//Instance 2
	
	player1.attack();//Behaviour-calls a method
	player2.takeDamage(20);
	
	System.out.println(player1.getStatus());
	System.out.println(player2.getStatus());
	}

}
