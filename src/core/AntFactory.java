package core;

import java.lang.reflect.Constructor;
import java.util.Objects;

import ants.*;

/**
 * A class that creates Ant objects
 * 
 * @author Gustav
 */
public class AntFactory {
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public static Ant getAnt(String antName) {
		System.out.println("Th string passed to Factory WAS "+antName);
		Ant ant = null;
		try{
			Class antClass = Class.forName(antName); //what class is this type
			
			//check if its the QueenAnt and call it the singleton way/////
			if (Objects.equals(antName, "ants.QueenAnt"))
			/////if (antName == "ants.QueenAnt")
			{	
				System.out.println("In getInstance() about to create a QueenAnt");
				//if they want the QueenAnt, give it to them
				ant = QueenAnt.getInstance();
			}
			else
			{
				//find the default constructor (using reflection)
				Constructor constructor = antClass.getConstructor(); 
				
				//call the default constructor to make a new ant
				ant = (Ant)constructor.newInstance(); 	
			}
		}catch(Exception e){}
		
		//return the new ant
		System.out.println("This Ant created from Factory WAS "+ant);
		return ant; 
	}
	
}
