package nitheesh;
/*
public class Calculator {
	

}*/
class Calculator1{
	void add(int a) {
		System.out.println(a);
	}
	void add(int a,int b) {
		System.out.println(a+b);
	}
	void add(int a,int b,int c) {
		System.out.println(a+b+c);
	}
}
public class Calculator{
	public static void main(String[] args) {
		Calculator1 c = new Calculator1();
		c.add(10);
		c.add(10,20);
		c.add(10,20,30);
	}
}
