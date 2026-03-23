package ants;

import core.Ant;
import core.AntColony;

/**
 * An Ant that harvests food
 * @author Gustav
 */
public class HarvesterAnt extends Ant
{
	protected static int food = 2;
	protected int damage = 0;
	
	//AntColony colony;
	
	/**
	 * Creates a new Harvester Ant
	 */
	public HarvesterAnt()
	{
		super(1, getFoodCount(), false);
	}
	
	public static int getFoodCount()
	{
		return food;
	}

	public void action(AntColony colony)
	{
		//TODO: Should produce one additional food for the colony
		colony.increaseFood(1);
	}

	
	

	@Override
	public int getDamage() {
		return this.damage;
	}

}
