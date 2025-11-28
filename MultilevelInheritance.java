package startingwithoopsconcept;

// Parent class
		class Parents{
			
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
		class Children extends Parent{ 
			
			void upbringing() {
				
				System.out.println("Child class inheriting the property of parent class");
			}
		}
		
		class Grandchild extends Child{
			
			void grandchild() {
				
				System.out.println("Grand child inherit properties of child and parent classes");
				
			}		
			
		}
		
		public class MultilevelInheritance {

			public static void main(String[] args) {
				
				Parents p = new Parents();
				p.eyecolor();
				p.habits();
				p.surname();
				
				Children c = new Children();
				c.eyecolor();
				c.habits();
				c.surname();
				c.upbringing();
				
				Grandchild gd= new Grandchild();
				gd.grandchild();
				gd.upbringing();
				gd.eyecolor();
				gd.habits();
				gd.surname();
		

			}

	

}
