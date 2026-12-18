package nitheesh;

public class Employee {
	String name;
	int age;
	String collage;
	Employee(String name,int age,String collage ){
		this.name=name;
		this.age=age;
		this.collage=collage;
	}
	void display(){
		System.out.println(name);
		System.out.println(age);
		System.out.println(collage);
	}
	public static void main(String[] args) {
		Employee e=new Employee("Niteesh", 23,"svpp");
		e.display();
		Employee e1=new Employee("anupama", 24, "svpp");
		e1.display();
	}
	

}

