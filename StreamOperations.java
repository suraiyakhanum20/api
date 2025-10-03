package api;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamOperations {
	public void operations()
	{
		Stream<Integer>stream=Stream.of(10,20,30,40,50,60,70);
		Integer[] values =new Integer[] {3,4,5,6,7,8};
		stream=Arrays.stream(values);
		System.out.println("squares of"+Arrays.toString(values));
		stream.map(num->num*num).forEach(System.out::println);
		System.out.println("First 2 elements");
		Arrays.stream(values).limit(2).forEach(System.out::println);
		System.out.println("Skipping First 3 elements");
		Arrays.stream(values).skip(3).forEach(System.out::println);
		List<String>words=Arrays.asList("hello","stream");
		words.forEach(System.out::println);
	}

}
