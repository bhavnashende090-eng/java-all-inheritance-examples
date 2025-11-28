package startingwithoopsconcept;

// Parent class
class Parent{
	
	void eyecolor() {
		System.out.println("eyecolor is blue");
	}
	
	void surname() {
		System.out.println("surname is Shende");
	}
	void habits() {
		System.out.println("Parent habits");
	}
}

// Child class inherit the property from parent class
class Child extends Parent{ 
	
	void upbringing() {
		
		System.out.println("Child class inheriting the property of parent class");
	}
}

public class SingleInheritance {

	public static void main(String[] args) {
		
		Parent p = new Parent();
		p.eyecolor();
		p.habits();
		p.surname();
		
		Child c = new Child();
		c.eyecolor();
		c.habits();
		c.surname();
		c.upbringing();

	}

}
