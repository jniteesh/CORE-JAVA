package nitheesh;
/*
public class InterfaceDeveloper {

}*/

interface Calculator2{
	double add();
	double sub();
}
class Are implements Calculator2{
	public double add(double a,double b) {
		System.out.println(a+b);
		return a+b;
	}
	public double sub(double a,double b) {
		System.out.println(a-b);
		return a-b;
	}
	public double add() {
		return 0;
	}
	public double sub() {
		return 0;
	}
	
	//public double add() {
		//double a=10;
		//double b=10;
		//return a+b;
	//}
	//public double sub() {
		//double a=10;
		//double b=10;
		//return a-b;
	//}
	public class interfaceDeveloper{
		public static void main(String[] args) {
			Are a=new Are();
			a.add(10,45);
			a.sub(45,10);
		}
	}
}
