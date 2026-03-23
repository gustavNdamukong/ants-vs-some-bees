package ants;
import core.Ant;
import core.AntColony;
import core.Bee;

/**
 * An ant that applies a slow effect on a Bee for 3 turns
 * @author Gustav
 */
public class SlowthrowerAnt extends Ant
{
	protected int damage = 0;
	
	protected static int food = 4;
	
	/**
	 * Creates a new Hungry Ant.
	 * Armor: 1, Food: 4
	 */
	public SlowthrowerAnt()
	{
		super(1, getFoodCount(), false);
	}
	
	
	public static int getFoodCount()
	{
		return food;
	}
	
	
	/**
	 * Returns a target for this ant
	 * @return A bee to target
	 */
	public Bee getTarget()
	{
		//return place.getClosestBee(-1,0); //get a Bee inside the same place as itself
		return place.getClosestBee(0,3); //0,3 would get a random bee from inside its space up to 3 places away
	}
	
	
	public void action(AntColony colony)
	{
		
		Bee target = getTarget();
		if(target != null)
		{
			//slowing down a bee by 2 mean the bee will only act every other turn
			target.slowDown(2);
		}
		
	}

	
	

	@Override
	public int getDamage() {
		return this.damage;
	}

}
