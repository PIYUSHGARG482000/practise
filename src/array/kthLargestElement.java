package array;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Optional;

public class kthLargestElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = {3,2,1,5,6,4}; //6,5,4,3,2,1
		int k=3;
		
		Optional<Integer> largest = Arrays.stream(arr).boxed().sorted(Comparator.reverseOrder()).skip(k-1).findFirst();
		
		largest.ifPresent(x -> {
			System.out.println(x);
		});
	}
	

}
