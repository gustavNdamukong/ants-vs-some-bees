package core;

/**
 * A class representing a basic Ant
 * 
 * @author Gustav
 */
public abstract class Ant extends Insect
{
	protected int foodCost; //the amount of food needed to make this ant
	protected boolean blocksBees = true; //determine if an ant blocks a Bee or not-it does, by default
	
	/**
	 * Creates a new Ant, with a food cost of 0.
	 * @param armor The armor of the ant.
	 */
	public Ant(int armor, int foodNeeded, boolean watersafe) /////just added 'foodNeeded' and 'watersafe'
	{
		super(armor, watersafe);
		this.foodCost = foodNeeded; /////just added this line
	}

	/**
	 * Returns the ant's food cost
	 * @return the ant's food cost
	 */
	public int getFoodCost()
	{
		return foodCost;
	}
	

	/**
	 * Setter method to allow ants become invisible (not to block bees)
	 * @return void
	 */
	public void setToInvisible()
	{
		this.blocksBees = false;
	}
	
	
	
	/**
	 * Removes the ant from its current place
	 */
	public void leavePlace()
	{
		//System.out.println("We are now inside Ant class, leavePlace() method, about to remove "+this); /////
		//System.out.println("The location of "+this+" is "+this.place); /////
		this.place.removeInsect(this);
	}
	
	
	/*
	 * Method to return the damage value of any ant-the QueenAnt will need it
	 */
	public abstract int getDamage();
}
