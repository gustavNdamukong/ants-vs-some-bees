package core;

import java.util.ArrayList;
import java.util.Iterator;
import ants.FireAnt; //Gus added this so when reducing armor i can check if its a fire ant and burn some bees up
//import core.AntColony;
import ants.QueenAnt;

/**
 * Represents an insect (e.g., an Ant or a Bee) in the game
 * @author Joel
 * @version Fall 2014
 */
public abstract class Insect
{
	protected int armor; //insect's current armor
	protected Boolean watersafe = false; //the water status of the insect
	protected Place place; //insect's current location
	protected AntColony colony;
	protected static boolean stunned = false;
	
	/**
	 * Creates a new Insect with the given armor in the given location
	 * @param armor The insect's armor
	 * @param place The insect's location
	 * @param foodCount The insect's food cost //just added this to add food cost when ant is created
	 */
	public Insect(int armor, Place place) 
	{
		if(armor <= 0)
			throw new IllegalArgumentException("Cannot create an insect with armor of 0");
		this.armor = armor;
		this.place = place;
	}
	
	/**
	 * Creates an Insect with the given armor, and indicates if it's water safe. The insect's location is null
	 * @param armor The insect's armor
	 * @param watersafe The insect's water status
	 */
	public Insect(int armor, boolean watersafe)
	{
		//Here is how u call a constructor from another in a case of overloaded constructors
		this(armor, null);
		this.watersafe = watersafe;
	}
		
	/**
	 * Set's the insect's current location
	 * @param place The insect's current location
	 */
	public void setPlace(Place place)
	{
		this.place = place;
	}
	
	/**
	 * Return's the insect's current location
	 * @return the insect's current location
	 */
	public Place getPlace()
	{
		return this.place;
	}

	

	/**
	 * Return's the insect's water status
	 * @return the insect's water status
	 */
	public Boolean getWaterStatus()
	{
		return this.watersafe;
	}
	
	

	/**
	 * Returns the insect's current armor
	 * @return the insect's current armor
	 */
	public int getArmor()
	{
		return this.armor;
	}
	
	/**
	 * Reduces the insect's current armor (e.g., through damage)
	 * @param amount The amount to decrease the armor by
	 */
	public void reduceArmor(int amount)
	{
		this.armor -= amount;
		if(this.armor <= 0)
		{
			if(this instanceof FireAnt) 
			{
				//to store all bees currently in the place so the dying FireAnt can burn them
				ArrayList<Bee> bees; 
				//Get all bees in its vicinity (its not gonna go down alone :P)
				Bee target = this.place.getClosestBee(-1, 0); //grabs only bees in the same place as itself
				/////bees = this.place.getBeesList();
				Integer damageValue = FireAnt.getDamageCount();
				System.out.println(this+" HAS A DAMAGE VALUE OF: "+damageValue);
				
				/*------------If we used getClosestBee()---------------*/
				if(target != null)
				{
					target.armor -= damageValue;
					//target.reduceArmor(FireAnt.getDamageCount());
					if(target.armor <= 0)
					{
						System.out.println(target+" ran out of armor and expired");
						target.leavePlace();
					}
				}
				
				/*------------END--------------------------------------*/				

				
				/*------------If we used getBeesList (ArrayList)---------------*/
				//System.out.println("Number of bees in tunnel is: "+bees.size());///////
				/*for (int i = bees.size()-1; i >= 0; i--) {
					
					//if (bees.size() < 2) {
					//this.place.addInsect((Ant) this);//////Gus-TESTING
						bees.get(i).armor -= damageValue;
						System.out.println("Is the bee blocked? -"+bees.get(i).isBlocked());
						if(bees.get(i).armor <= 0)
						{
							System.out.println(bees.get(i)+" ran out of armor and expired");
							bees.get(i).leavePlace();
						}
					//}
					
					/*if (bees.size() > 1) {
						this.armor = 20;
						bees.get(i).isBlocked();
						bees.get(i).armor -= damageValue;
						System.out.println("Is the bee blocked? -"+bees.get(i).isBlocked());
						if(bees.get(i).armor <= 0)
						{
							System.out.println(bees.get(i)+" ran out of armor and expired");
							bees.get(i).leavePlace();
						}
					}*/
				 /*}*/
				/*------------END--------------------------------------*/
				

				this.leavePlace();
			}
			else
			{
				System.out.println(this+" ran out of armor and expired");
				this.leavePlace();
			}
		}
	}
	
	
	
	
	/**
	 * INSTEAD OF REDUCING ARMOR, SET IT TO 0 (KILLING THE INSECT INSTANTLY-the HungryAnt does this to a Bee)
	 * Reduces the insect's current armor to 0(instantly killing it)
	 */
	public void killInsect()
	{
		this.armor = 0;
		System.out.println(this+" had its armor shattered and was killed instantly");
		leavePlace();
	}
	
	
	
	
	/**
	 * Has the insect move out of its current location. Abstract in case the insect takes action when it leaves
	 */
	public abstract void leavePlace();

	/**
	 * The insect takes an action on its turn
	 * @param colony The colony in which this action takes place (to support wide-spread effects)
	 */
	public abstract void action(AntColony colony);
	

	
	public String toString()
	{
		return this.getClass().getName()+"["+armor+", "+place+"]"; //supports inheritance!
	}
}
