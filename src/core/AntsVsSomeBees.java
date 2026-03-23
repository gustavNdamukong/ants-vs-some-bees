package core;

/**
 * A driver for the Ants vs. Some-Bees game
 */
public class AntsVsSomeBees
{
	public static void main(String[] args)
	{
		AntColony colony = new AntColony(3, 8, 1, 20); //specify the colony [tunnels, length, moats, food]//start with 2 food
		//Hive hive = Hive.makeTestHive(); //specify the attackers (the hive)
		Hive hive = Hive.makeFullHive();
		/////Hive hive = Hive.makeInsaneHive();
		new AntGame(colony,hive); //launch the game
	}
}
