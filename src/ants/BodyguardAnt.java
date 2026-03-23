package ants;
import core.Ant;
import core.AntColony;
import core.Bee;

/**
 * An ant which unlike other ants, can be placed in same spot as another
 * and it then shields that other ant from attacks for as long as it survives.
 * @author Gustav
 */
public class BodyguardAnt extends Ant
{
	protected int damage;
	
	protected static int food = 4;
	
	/**
	 * Creates a new Wall Ant.
	 * Armor: 2, Food: 4
	 */
	public BodyguardAnt()
	{
		super(2, getFoodCount(), true);
	}
	
	
	public static int getFoodCount()
	{
		return food;
	}
	
	
	/*
	 * Gustav-reverse a stunned bee to a non-stunned one
	 */
	public void unstun() {}	
	
	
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
