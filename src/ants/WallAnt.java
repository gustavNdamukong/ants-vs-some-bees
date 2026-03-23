package ants;
import core.Ant;
import core.AntColony;
import core.Bee;

/**
 * An ant with a high amor to stop bees from passing through
 * @author Gustav
 */
public class WallAnt extends Ant
{
	protected int damage = 0;
	
	protected static int food = 4;
	
	/**
	 * Creates a new Wall Ant.
	 * Armor: 4, Food: 4
	 */
	public WallAnt()
	{
		super(4, getFoodCount(), false);
		//this.damage = 1;
	}
	
	
	public static int getFoodCount()
	{
		return food;
	}
	
	
	/**
	 * Returns a target for this ant
	 * @return A bee to target
	 */
	/*public Bee getTarget()
	{
		return place.getClosestBee(0,3);
	}
	*/
	
	public void action(AntColony colony)
	{
		/*
		Bee target = getTarget();
		if(target != null)
		{
			target.reduceArmor(this.damage);
		}
		*/
	}

	
	

	@Override
	public int getDamage() {
		return this.damage;
	}
}
