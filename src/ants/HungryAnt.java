package ants;
import core.Ant;
import core.AntColony;
import core.Bee;

/**
 * An ant that eats (instantly kills) a bee, then waits 3 turns before it can eat another
 * @author Gustav
 */
public class HungryAnt extends Ant
{
	protected int damage;
	
	protected static int food = 4;
	
	/**
	 * Creates a new Hungry Ant.
	 * Armor: 1, Food: 4
	 */
	public HungryAnt()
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
		return place.getClosestBee(0,3); //get a random bee from inside its space up to 3 places away
	}
	
	
	public void action(AntColony colony)
	{
		
		Bee target = getTarget();
		if(target != null)
		{
			//target.reduceArmor(this.damage);
			target.killInsect();
		}
		
	}

	
	

	@Override
	public int getDamage() {
		return this.damage;
	}
}
