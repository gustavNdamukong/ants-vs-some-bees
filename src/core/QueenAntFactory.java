package core;

import java.lang.reflect.Constructor;
import java.util.Objects;

import ants.*;

/**
 * A class that creates QueeAnt objects
 * 
 * @author Gustav
 */
public class QueenAntFactory implements AntAbstractFactory {
	
	private String antName = null;
	
	public QueenAntFactory(String antName)
	{
		this.antName = antName;
	}
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@Override
	public Ant createAnt() {
		System.out.println("The string passed to QueenAntFactory WAS "+antName);
		Ant ant = null;
		try{
			//instantiate the QueenAnt the singleton way
			ant = QueenAnt.getInstance();
		}catch(Exception e){}
		
		//return the new ant
		System.out.println("This Ant created from QueenAntFactory WAS "+ant);
		return ant; 
	}



	
}
