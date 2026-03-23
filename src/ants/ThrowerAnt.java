package ants;
import core.Ant;
import core.AntColony;
import core.Bee;
import core.ContainerAnt;

/**
 * An ant who throws leaves at bees
 * @author Gustav
 */
public class ThrowerAnt extends Ant implements ContainerAnt
{
	protected int damage;
	
	protected static int food = 4;
	private Ant containedAnt = null;
	
	/**
	 * Creates a new Thrower Ant.
	 * Armor: 1, Food: 4, Damage: 1
	 */
	public ThrowerAnt()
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
	
	
	/*-------------------------METHODS SPECIFIED BY THE CONTAINERANT INTERFACE--------------*/
	/*
	 * Add an ant inside this ant
	 * @param the ant to store in this ant
	 */
	@Override
	public void addContainedAnt(Ant ant)
	{
		this.containedAnt = ant;
	}
	
	
	/*
	 * Remove the ant contained in this ant
	 */
	public void removeContainedAnt()
	{
		this.containedAnt = null;
	}
	
	
	/*
	 * Retrieve the ant contained in this ant
	 */
	public Ant getContainedAnt()
	{
		return this.containedAnt;
	}
	
	/*--------------------------END OF CONTAINERANT METHODS--------------------------------*/
	

	
	
	@Override
	public int getDamage() {
		return this.damage;
	}
}
