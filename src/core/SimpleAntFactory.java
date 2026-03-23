package core;

import java.lang.reflect.Constructor;
import java.util.Objects;

import ants.*;

/**
 * A class that creates regular (non-Queen) Ant objects
 * 
 * @author Gustav
 */
public class SimpleAntFactory implements AntAbstractFactory {
	
private String antName = null;
	
	public SimpleAntFactory(String antName)
	{
		this.antName = antName;
	}
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@Override
	public Ant createAnt() {
		System.out.println("Th string passed to SimpleAntFactory WAS "+antName);
		Ant ant = null;
		try{
			Class antClass = Class.forName(antName); //what class is this type

			//find the default constructor (using reflection)
			Constructor constructor = antClass.getConstructor(); 
			
			//call the default constructor to make a new ant
			ant = (Ant)constructor.newInstance(); 	
			
		}catch(Exception e){}
		
		//return the new ant
		System.out.println("This Ant created from SimpleAntFactory WAS "+ant);
		return ant;
	}
	
}
