package array;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class sort_zero_one_two_array {

	public static void main(String[] args) {
		// Sort array contains 0,1 and 2
		int arr[] = {2,1,0,2,1,0,1};
		int low = 0;
		int mid = 0;
		int high = arr.length-1;
		
		while(mid <= high) {
			if(arr[mid] == 0) {
				swap(arr, mid, low);
				mid++;
				low++;
			}
			else if(arr[mid] == 1) {
				mid++;
			}
			else {
				swap(arr,mid,high);
				high--;
			}
		}
//		
//	 int result[] = sorting(arr);
	 for(int x : arr) System.out.print(x+",");
	
	}
	
	public static void swap(int arr[], int i, int j) {
		int temp = arr[i];
		arr[i] = arr[j];
		arr[j] = temp;
	}
	
	public static int[] sorting(int arr[]) {
		Map<Integer, Long> map = Arrays.stream(arr).boxed()
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		System.out.println(map);
		int result[] = new int[arr.length];

		List<Integer> res = new ArrayList<>();
		for (Map.Entry<Integer, Long> e : map.entrySet()) {
			int x = 0;
			while (x++ < e.getValue()) {
				res.add(e.getKey());
			}
		}
//		
		result = res.stream().mapToInt(Integer::intValue).toArray();

		return result;
	}
	
	
}
