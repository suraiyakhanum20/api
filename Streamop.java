package api;
import java.util.Arrays;
public class Streamop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Integer[] values=new Integer[] {3,4,5,6,7,8};
		System.out.println("First 2 elements");
		Arrays.stream(values).limit(2).forEach(System.out::println);
	}

}
