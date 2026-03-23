package core;

public interface ContainerAnt {
	  public void addContainedAnt(Ant ant); // add an ant inside this ant
	  public void removeContainedAnt();/////Ant ant); // remove the ant contained in this ant
	  public Ant getContainedAnt(); // retrieve the ant contained in this ant
}
