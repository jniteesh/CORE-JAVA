 package nitheesh;
/*
public class Inheritance {
	

}*/
 class A{
	 void run() {
		 System.out.println("Running");
	 }
 }
 class B extends A{
	 void stop() {
		 System.out.println("Stopped");
	 }
 }
 public class Inheritance{
	 public static void main(String[] args) {
		 B b = new B();
		 b.run();
		 b.stop();
	 }
 }
