package api;
import java.util.Arrays;
import java.util.IntSummaryStatistics;
import java.util.List;
public class Operations {
	public static void main(String[] args)
	{
		List<Integer>prime=Arrays.asList(1,2,3,87,5,6,7);
		IntSummaryStatistics stats =prime.stream().mapToInt((x) -> x).summaryStatistics();
		System.out.println("Highest Prime No :"+stats.getMax());
		System.out.println("Lowest Prime No: "+stats.getMin());
		System.out.println("Sum of all prime: "+stats.getSum());
		System.out.println("Average of all prime: "+stats.getAverage());
		
	}
	

}
