package nitheesh;
/*
public class Mapinterface {

}*/
import java.util.*;
public class Mapinterface{
	public static void main(String[] args) {
		Map<Integer,String> s=new HashMap<>();
		s.put(101,"niteesh");
		s.put(102, "nithin");
		s.put(103, "naveen");
		System.out.println(s.get(101));
		System.out.println(s.containsKey(102));
		System.out.println(s.containsValue("naveen"));
		System.out.println(s.size());
		s.remove(101);
		System.out.println(s);
	}
}
