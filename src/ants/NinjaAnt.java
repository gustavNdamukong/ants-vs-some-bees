package ants;
import core.Ant;
import core.AntColony;
import core.Bee;

/**
 * An ant that damages bees passing by it, but is never seen by bees because it doesn't block them
 * @author Gustav
 */
public class NinjaAnt extends Ant
{
	protected int damage;
	
	protected static int food = 6;
	
	/**
	 * Creates a new Thrower Ant.
	 * Armor: 1, Food: 6, Damage: 1
	 */
	public NinjaAnt()
	{
		super(1, getFoodCount(), false);
		this.damage = 1;
		setToInvisible();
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
		return place.getClosestBee(0,3);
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
