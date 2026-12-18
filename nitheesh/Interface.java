package nitheesh;
/*
public class Interface {

}*/
interface Animal3{
	void sound();
	void eat();
}
class Dog3 implements Animal3{
	public void sound() {
		System.out.println("dog barks");
	}
	public void eat() {
		System.out.println("dog eats biryani");
	}
}
public class Interface{
	public static void main(String[] args) {
		Dog3  d=new Dog3();
		d.sound();
		d.eat();
	}
}
