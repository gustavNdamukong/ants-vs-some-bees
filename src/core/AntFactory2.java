package core;

import java.lang.reflect.Constructor;
import java.util.Objects;

import ants.*;

/**
 * An entry point class into the factories to create Ant objects
 * 
 * @author Gustav
 */
@SuppressWarnings("unused")
public class AntFactory2 {
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	/*
	 * Entry point method for clients to call factories to create Ants
	 * 
	 * @param factory class of the kind of ants to create-simple ants or queen ants
	 */
	public static Ant createAnt(AntAbstractFactory factory) {
		
		return factory.createAnt(); 
	}
	
}
