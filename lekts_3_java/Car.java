

import java.util.UUID;

public class Car {
	private int ID;
	public String Name;
	private int Door;
	private int Engine;
	private int Odo;
	public String Color;
	private String vinNumber;

	Car(int door)
	{
		this.Door=door;
		this.Odo=0;
	}
	public String getID()
	{
		return generateUUID();
	}
	private String generateUUID()
	{
	    UUID uuid = UUID.randomUUID();
	    String uuidAsString = uuid.toString();
		return uuidAsString;
	}
	public void setName(String name)
	{
		this.Name=name;
	}
	public String getName()
	{
		return this.Name;
	}
	public void setDoor(int door)
	{
		this.Door=door;
	}
	public int getDoor()
	{
		return this.Door;
	}
	public void setEngine(int engine)
	{
		this.Engine=engine;
	}
	public int getEngine()
	{
		return this.Engine;
	}
	public void getOdo(int odo)
	{
		this.Odo=odo;
	}
	public int getOdo()
	{
		return this.Odo;
	}
	public void setColor(String color)
	{
		this.Color=color;
	}
	public String getColor( )
	{
		return this.Color;
	}
	
}


public class  {

	public static void main(String[] args) {
		Car bmw = new Car(2);
		bmw.setName("BMW Coupe 2 Series");
		System.out.println("Name: "+bmw.getID() );
		System.out.println("Name: "+bmw.getName() );
		System.out.println("Door: "+bmw.getDoor() );
	
		Car benz = new Car(4);
		benz.setName("G Class G63 Briliant Surface");
		System.out.println("Name: "+benz.getID() );
		System.out.println("Name: "+benz.getName() );
		System.out.println("Door: "+benz.getDoor() );
	}

}
