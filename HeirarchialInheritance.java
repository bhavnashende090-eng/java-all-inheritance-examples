package startingwithoopsconcept;

class Vehicle{
	
	void vehicle() {
		System.out.println("Vehicle class");
			
		}
	
	void start() {
		System.out.println("Vehicle start"
				+ " method");
	}
	}

class Car extends Vehicle{
	
	void vehicle() {
		
		System.out.println("Car is Vehicle");
	}
	
}

class Bike extends Vehicle{
	
	void bike() {
		System.out.println("Bike is vehicle");
	}
}

public class HeirarchialInheritance {

	public static void main(String[] args) {
		
		Bike bk = new Bike();
		bk.bike();
		
		Car c = new Car();
		c.vehicle();

		
		Vehicle v = new Vehicle();
		v.vehicle();
		
		bk.vehicle();
		c.vehicle();
		
		Vehicle ve = new Car();    // using child object to call parent method
		ve.vehicle();
		
		
		
		

	}

}
