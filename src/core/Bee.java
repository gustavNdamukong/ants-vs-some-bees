package core;

import javax.swing.JOptionPane;

import ants.QueenAnt;

/**
 * Represents a Bee
 * @author Gustav
 */
public class Bee extends Insect
{
	private static final int DAMAGE = 1;
	private static int slowed = 0;
	private static boolean stunned = false;
	private QueenAnt queenAnt = QueenAnt.getInstance();
	
	/**
	 * Creates a new bee with the given armor
	 * @param armor The bee's armor
	 */
	public Bee(int armor)
	{
		//Bees are watersafe by default, hence we pass true here
		super(armor, true);
	}
	
	
	
	/*
	 * Gustav-stun a bee and make it take no action
	 */
	public void stun()
	{
		Bee.stunned = true;
	}
	
	
	
	/*
	 * Gustav-check if a bee has been stunned
	 */
	public boolean getStunStatus()
	{
		return Bee.stunned;
	}
	
	
	
	/*
	 * Gustav-reverse a stunned bee to a non-stunned one
	 */
	public void unstun()
	{
		this.stunned = false;
	}
	
	
	/**
	 * Deals damage to the given ant
	 * @param ant The ant to sting
	 */
	public void sting(Ant ant)
	{
		ant.reduceArmor(DAMAGE);
	}
	
	
	
	/**
	 * Moves to the given place
	 * @param place1 The place to move to
	 */
	public void moveTo(Place place1)
	{
		this.place.removeInsect(this);
		place1.addInsect(this);
	}

	public void leavePlace()
	{
		this.place.removeInsect(this);
	}
	
	/*
	 * Gustav-make a bee slow down by a number of turns before moving
	 * @param turn number of turns by which to slow down
	 */
	public void slowDown(int turn)
	{
		Bee.slowed = turn;
	}
	
	
	/*
	 * Gustav-check if a bee has been slowed down
	 */
	public int getSlowed()
	{
		return Bee.slowed;
	}


	/**
	 * Returns true if the bee cannot advance (because an ant is in the way)
	 * @return if the bee can advance
	 */
	public boolean isBlocked()
	{ 	
		//I kept getting a "java.lang.NullPointerException" error, so i noticed this.place is returning null
		if (this.place != null)
		{
			//Check if there's actually an ant in place
			if (this.place.getAnt() != null)
			{
				//Check if the ant blocking the bee is a QueenAnt, n if so end the game
				if (this.place.getAnt() == queenAnt)
				{
					JOptionPane.showMessageDialog(null, "The ant queen has perished! Please try again.", "Bzzzzz!", JOptionPane.PLAIN_MESSAGE);
					System.exit(0); //quit
				}
				
				//check if the ant is visible
				else if (this.place.getAnt().blocksBees)	
				{
					return true;
				}
				else
				{
					return false;
				}
			}
		}
		//return this.place.getAnt() != null;
		return false;
	}

	/**
	 * A bee's action is to sting the Ant that blocks its exit if it is blocked,
	 * otherwise it moves to the exit of its current place.
	 */
	public void action(AntColony colony1)
	{
		if(this.isBlocked() && (this.getStunStatus() == false))
		{
			//Bee is blocked but not stunned, sting
			System.out.println("I AM NOT A STUNNED BEE, I STING");
			
			//Before bee stings, check if the ant in place is a ContainerAnt, n if so sting the ant inside it first
			if (this.place.getAnt() instanceof ContainerAnt)
			{
				//Check if it has an ant inside it n sting the ant inside
				if (((ContainerAnt) this.place.getAnt()).getContainedAnt() != null)
				{
					Ant insideAnt;
					insideAnt = ((ContainerAnt) this.place.getAnt()).getContainedAnt();
					sting(insideAnt);
				}
				else
				{
					//It's a ContainerAnt but has no ant inside it, so sting the ContainerAnt itself
					sting(this.place.getAnt());
				}
			}
			else
			{
				sting(this.place.getAnt());
			}

		}
		else if(this.isBlocked() && (this.getStunStatus() == true))
		{
			//Bee is blocked but stunned, dont sting
			System.out.println("I AM STUNNED BEE, SO I WONT STING THIS TURN");
			//reverse the stun status so bee can sting for subsequent turns
			this.unstun();
		}
		//If not blocked and there's more armor, move on
		else 
		{
			//whether bee is stunned or not, as long as it is not blocked
			//Move forward if it has armor
			if((!this.isBlocked())  && (this.armor > 0))
			{
				this.moveTo(this.place.getExit());
			}
		}
		
	}
}
