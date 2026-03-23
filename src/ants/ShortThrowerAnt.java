package ants;
import core.Ant;
import core.AntColony;
import core.Bee;

/**
 * An ant who throws leaves at bees
 * @author Gustav
 */
public class ShortThrowerAnt extends Ant
{
	protected int damage;
	
	protected static int food = 3;
	
	/**
	 * Creates a new Thrower Ant.
	 * Armor: 1, Food: 3, Damage: 1
	 */
	public ShortThrowerAnt()
	{
		super(1, getFoodCount(), false);
		this.damage = 1;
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
		return place.getClosestBee(0,2);
	}
	
	public void action(AntColony colony)
	{
		Bee target = getTarget();
		if(target != null)
		{
			target.reduceArmor(this.damage);
		}
	}

	
	

	@Override
	public int getDamage() {
		return this.damage;
	}
}
