package nitheesh;
/*
class A{
	
}
//Super key word

public class Demo2 {
	

*/
class Animal{
	void run() {
		System.out.println("Animal");
	}
}
class Dog extends Animal{
	void run(){
        System.out.println("Shouting");
	}
	
}
class Cat extends Animal{
	void run() {
		System.out.println("Running");
	}
}

public class Demo2{
	
    public static void main(String[] args) {
    	Dog var = new Dog();
    	var .run();
    	Cat var1 = new Cat();
    	var1 .run();
    	Animal var2 = new Animal();
    	var2 .run();

    	
    }
	  
	
}
