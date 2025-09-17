package array;

import java.util.Arrays;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class findDuplicate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = {1,3,2,4,2};
		
		Optional<Integer> duplicate = Arrays.stream(arr).boxed()
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting())).entrySet().stream()
				.filter(x -> x.getValue() > 1).map(Map.Entry::getKey).findFirst();
		
		duplicate.ifPresent(x -> {
			System.out.println(x);			
		});
	
	}

}
