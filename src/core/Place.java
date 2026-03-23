package core;

/////import static org.junit.Assert.assertTrue;

import java.lang.reflect.Array;
import java.util.ArrayList;

import ants.BodyguardAnt;

/**
 * Represents a location in the game
 * @author Joel
 * @version Fall 2014
 */
public class Place
{
	private String name; //a name we can use for debugging
	private Place exit; //where you leave this place to
	private Place entrance; //where you enter this place from
	private ArrayList<Bee> bees; //bees currently in the place
	private Ant ant;
	private String tunnelType; //we will record here what kind of tunnel we are dealing with (regular or moat)
	
	/**
	 * Creates a new place with the given name and exit
	 * @param name The place's name
	 * @param exit The place's exit
	 */
	public Place(String name, Place exit, String tunnelType)
	{
		this.name = name;
		this.exit = exit;
		this.entrance = null;
		this.bees = new ArrayList<Bee>();
		this.ant = null;
		this.tunnelType = tunnelType;
	}
	
	/**
	 * Creates a new place with the given name
	 * @param name The place's name
	 */
	public Place(String name)
	{
		this(name, null, null);
	}
	
	/**
	 * Returns the place's ant
	 * @return the place's ant
	 */
	public Ant getAnt()
	{
		return ant;
	}
	
	/**
	 * Returns an array of the place's bees
	 * @return an array of the place's bees
	 */
	public Bee[] getBees()
	{
		return bees.toArray(new Bee[0]);
	}
	
	
	/**
	 * //Come back and delete it if it doesn't work inside the Insect reduceArmor() method
	 * Returns the ArrayList (just as it already is) of the place's bees
	 * @return an ArrayList of the place's bees
	 */
	public ArrayList<Bee> getBeesList()
	{
		return bees;
	}
	

	/** Gustav
	 * //Come back and delete it if it doesn't work inside the Insect reduceArmor() method
	 * Returns the tunnelType-whether its a "regular" or a "moat" tunnel
	 */
	public String getTunnelType()
	{
		return tunnelType;
	}

	
	/**
	 * Returns a nearby bee, up to the maxDistance ahead. If multiple bees are the same distance, a random bee is chosen
	 * getClosestBee(-1,0); //get a Bee inside the same place as itself 
	 * 			(note that the spot of the ant is 0, and the max distance is the length of the tunnel, 
	 * 				so 7 will mean 8 places)
		getClosestBee(0,3); //get a random bee from inside its space up to 3 places away
		getClosestBee(3,7); //get a random bee from at least 4 places away till end of tunnel of 8 places
	 * @param minDistance The minimum distance away (in Places) a bee can be. A value of -1 means no min distance
	 * @param maxDistance The maximum distance away (in Places) a Bee can be. A value of -1 means no max distance
	 * @return A random nearby bee.
	 */
	public Bee getClosestBee(int minDistance, int maxDistance)
	{
		//check to fix the bug of nullpointerException when maxDistance is above 8 (which is the max tunnel length)
		//This is because i found out that in AntColony, there's a MAX_TUNNEL_LENGTH property set to 8
		//@precondition maxDistance < 8
		//////assertTrue("maxDistance < 8", maxDistance < 8);
		
		Place p = this;
		for(int dist = 0; p!=null && dist <= maxDistance; dist++)
		{
			if(dist >= minDistance && p.bees.size() > 0)
				return p.bees.get((int)(Math.random()*p.bees.size())); //pick a random bee
			p = p.entrance;
		}
		return null;
	}
	

	
	
	/**
	 * Returns the name of the place
	 * @return the name of the place
	 */
	public String getName()
	{
		return name;
	}
	
	/**
	 * Returns the exit of the place
	 * @return the exit of the place
	 */
	public Place getExit()
	{
		return exit;
	}
	
	/**
	 * Sets the entrance to the place
	 * @param entrance The entrance to the place
	 */
	public void setEntrance(Place entrance)
	{
		this.entrance = entrance;
	}
	
	/**
	 * Returns the entrance to the place
	 * @return the entrance to the place
	 */
	public Place getEntrance()
	{
		return this.entrance;
	}
	
	/**
	 * Adds an ant to the place. If there is already an ant, this method has no effect
	 * @param ant The ant to add to the place.
	 */
	public void addInsect(Ant ant)
	{
		//if its a Bodyguard ant, dont add it unless there's already another ant in place
		if (ant instanceof BodyguardAnt)
		{ 	
			//We are trying to add a BodyguardAnt, so check if the space is empty
			if(this.ant == null)
			{
				//We are not allowed to add a BodyguardAnt to a blank space
				System.out.println("Sorry, BodyguardAnt must ONLY go where there is another ant "+this); //error
			}
			else
			{
				//There is already an ant, so check if it's a ContainerAnt, otherwise you can't add a BodyguradAnt to it
				if (this.ant instanceof ContainerAnt)
				{	
					//@precondition this.ant instanceof ContainerAnt
					//////assertTrue("This ant in place is a containerAnt", this.ant instanceof ContainerAnt);
					//It's a ContainerAnt so add a BodyGuardAnt
					((ContainerAnt) this.ant).addContainedAnt(ant);
					//@postcondition the containedAnt field of this.ant now has ant in it
					//////assertTrue("The ant now stored in the containedAnt field of this ant is "+ant, ((ContainerAnt) this.ant).getContainedAnt() == ant);
					//////assertTrue("This ant in place is a containerAnt", this.ant instanceof ContainerAnt);
				}
				else
				{
					//The ant in place is not a ContainerAnt, so you cannot add a BodyGuardAnt to it
					System.out.println("The "+this.ant+" ant is not a ContainerAnt, so u cannot add a bodyguard to it"); 
				}
			}
		}
		//if it's not a BodyGuardAnt then dont add it if this place already has an Ant
		else 
		{	
			if (this.ant == null)
			{
				this.ant = ant;
				ant.setPlace(this);
			} 
			else 
			{
				System.out.println("Already an ant in "+this); //report error
			}
		}
	}
	
	


	/**
	 * Adds a bee to the place
	 * @param bee The bee to add to the place.
	 */
	public void addInsect(Bee bee)
	{
		bees.add(bee);
		bee.setPlace(this);
	}	

	/**
	 * Removes the ant from the place. If the given ant is not in this place, this method has no effect
	 * @param ant The ant to remove from the place
	 */
	public void removeInsect(Ant ant)
	{
		//System.out.println("We are now inside Place class, removeInsect() method"); /////
		/*if(this.ant == ant)
		{
			this.ant = null;
			ant.setPlace(null);
		}*/
		//Check if the ant in place is a ContainerAnt, and if so, remove the ant inside it first
		if (this.ant instanceof ContainerAnt)
		{	
			//System.out.println(this.ant+" in place is a ContainerAnt "+ant+" is to be removed"); /////
			//check if the ant inside it is the one we wanna remove
			if (((ContainerAnt) this.ant).getContainedAnt() == ant)
			{
				((ContainerAnt) this.ant).removeContainedAnt();
				//we dont set place to null coz it still contains the ContainerAnt
			}
			else
			{
				//It's a ContainerAnt but has no ant inside it, so remove the ContainerAnt itself
				if(this.ant == ant)
				{
					this.ant = null;
					ant.setPlace(null);
				}
			}
		}
		else
		{	
			//System.out.println(this.ant+" in place is NOT a ContainerAnt "+ant+" is to be removed"); /////
			//The ant in place is not a ContainerAnt
			if(this.ant == ant)
			{
				this.ant = null;
				ant.setPlace(null);
			}
			else
				System.out.println(ant + " is not in "+this);
		}	
	}
	
	
	
	
	/**
	 * Removes the bee from the place. If the given bee is not in this place, this method has no effect
	 * @param bee The bee to remove from the place.
	 */
	public void removeInsect(Bee bee)
	{
		if(bees.contains(bee))
		{
			bees.remove(bee);
			bee.setPlace(null);
		}
		else
			System.out.println(bee + " is not in "+this);
	}
	
	public String toString()
	{
		return name;
	}	
}
