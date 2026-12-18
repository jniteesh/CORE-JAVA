package nitheesh;
/*
public class MethodOverride {

}*/
class Animal1{
	void sound() {
		System.out.println("Animal makes sound");
	}
}
class Dog1 extends Animal1{
	@Override
	void sound(){
		System.out.println("Dog1 barks");
		
	}
}
class Cat1 extends Animal1{
	@Override
	void sound() {
		System.out.println("cat1 meows");
	}
}
public class MethodOverride{
	public static void main(String[] args) {
		Animal1 a;
		a=new Dog1();
		a.sound();
		a=new Cat1();
		a.sound();
	}
}