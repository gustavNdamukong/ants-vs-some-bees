package ants;
import core.Ant;
import core.AntColony;
import core.Bee;

/**
 * An ant that stuns a Bee in one turn, making it never to take any action
 * @author Gustav
 */
public class StunAnt extends Ant
{
	protected int damage = 0;
	protected int turnCount = 0;
	
	protected static int food = 6;
	
	/**
	 * Creates a new StunAnt.
	 * Armor: 1, Food: 6
	 */
	public StunAnt()
	{
		super(1, getFoodCount(), false);
	}
	
	
	public static int getFoodCount()
	{
		return food;
	}
	
	
	//public void setTurnCount()
	//{
	//	turnCount++;
	//}
	
	
	//public int getTurnCount()
	//{
	//	return turnCount;
	//}
	
	/**
	 * Returns a target for this ant
	 * @return A bee to target
	 */
	public Bee getTarget()
	{
		return place.getClosestBee(-1,0); //get a Bee inside the same place as itself
		//return place.getClosestBee(0,3); //0,3 would get a random bee from inside its space up to 3 places away
	}

	
	
	public void action(AntColony colony)
	{
		
		Bee target = getTarget();
		if(target != null)
		{
			//slowing down a bee by 2 mean the bee will only act every other turn
			target.stun();
			System.out.println("I HAVE JUST STUNNED A BEE AT: "+target);
		}
		
	}

	
	

	@Override
	public int getDamage() {
		return this.damage;
	}
}
