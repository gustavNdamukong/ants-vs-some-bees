package ants;
import core.Ant;
import core.AntColony;
import core.Bee;
import core.ContainerAnt;
import core.MassDamage;

/**
 * An ant who throws leaves at bees, but which is also watersafe
 * @author Gustav
 */
/////public class QueenAnt extends Ant implements ContainerAnt
public class QueenAnt extends Ant implements ContainerAnt, MassDamage
{
	protected int damage;
	
	protected static int food = 6;
	private Ant containedAnt = null;
	private static QueenAnt single_instance = null;
	
	/**
	 * Creates a new QueenAnt.
	 * Armor: 1, Food: 6, Damage: 1
	 * @return 
	 */
	/////public QueenAnt()
	private QueenAnt()
	{
		super(1, getFoodCount(), true);
		this.damage = 1;	
	}
	
	
	
	public static QueenAnt getInstance() 
	{
		if (single_instance == null)
		{
			single_instance = new QueenAnt();
		}
		return single_instance;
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
			target.reduceArmor(this.doMassDamage());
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
	
	
	
	
	
	/*-------------------------METHODS SPECIFIED BY THE MASSDAMAGE INTERFACE--------------*/
	/*
	 * Get all the ants on either side of this Ant and double their damages in its action
	 * The place on the right of this ant is considered its entrance, where a bee can get into its place from
	 * 		-no ant in place will give a 'null'
	 * The place on the left of this ant is considered its exit, where a bee can leave its place from
	 * 		-no ant in place will give a 'null'
	 */
	public int doMassDamage()
	{
		int massDamage = 0;
		//check if there is an ant on its right side (entrance), and if so, get it's damage value and double it
		if (place.getEntrance().getAnt() != null)
		{
			massDamage = (place.getEntrance().getAnt().getDamage() * 2);
		}
		
		//check if there is an ant on its left side (exit), and if so, get it's damage value and double it
		if (place.getExit().getAnt() != null)
		{
			massDamage += (place.getExit().getAnt().getDamage() * 2);
		}
		
		//make the damage be at least a 1 if it turns out to be 0
		if (massDamage == 0) { massDamage = 1; }
		
		//return the sum of both damages
		System.out.println("The total damage (right+left) is: "+massDamage);
		return massDamage;
	}
	/*--------------------------END OF MASSDAMAGE METHODS--------------------------------*/

	
	

	@Override
	public int getDamage() {
		return this.damage;
	}
}
