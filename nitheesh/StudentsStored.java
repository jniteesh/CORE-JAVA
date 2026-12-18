package nitheesh;
import java.util.ArrayList;
public class StudentsStored{
	public static void main(String[] args) {
		ArrayList<String> s = new ArrayList<>();
		s.add("priya");
		s.add("preethi");
		s.add("pavani");
		s.add("prema");
		System.out.println("students " + s);
		System.out.println(s.get(0));
		s.set(1,"priyanaka");
		System.out.println("students " + s);
		s.remove("priya");
		System.out.println("students"+s);
		System.out.println("size"+s.size());
		System.out.println("is preethi present: "+s.contains("preethi"));
	}
}