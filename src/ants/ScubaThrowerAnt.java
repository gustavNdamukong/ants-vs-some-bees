package ants;
import core.Ant;
import core.AntColony;
import core.Bee;
import core.ContainerAnt;

/**
 * An ant who throws leaves at bees, but which is also watersafe
 * @author Gustav
 */
public class ScubaThrowerAnt extends Ant implements ContainerAnt
{
	protected int damage;
	
	protected static int food = 5;
	private Ant containedAnt = null;
	
	/**
	 * Creates a new ScubaThrowerAnt.
	 * Armor: 1, Food: 5, Damage: 1
	 */
	public ScubaThrowerAnt()
	{
		super(1, getFoodCount(), true);
		this.damage = 1;
	}
	
	
	/* Method to exclusively create a QueenAnt (called from QueenAnt class which extends this class
	 * @param armor, foodCount	
	 */
	public ScubaThrowerAnt(int armor, int foodCount)
	{
		super(armor, foodCount, true);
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

	
	

	@Override
	public int getDamage() {
		return this.damage;
	}
	
	/*--------------------------END OF CONTAINERANT METHODS--------------------------------*/
}
