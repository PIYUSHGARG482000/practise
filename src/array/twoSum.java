package array;

import java.util.HashMap;

public class twoSum {
	
	public static void main(String[] args) {
		// We have an array and a Target Sum. We have to find the index of the elements that results the target.
		int arr[] = {2,11,7,15};
		int target = 9;
		int result[] = findIndex(arr, target);
		System.out.println(result[0] + "," + result[1]);
		
	}

	public static int[] findIndex(int[] arr, int target) {
		int index[] = {0,0};

		HashMap<Integer, Integer> map = new HashMap<>();

		for (int x=0; x<arr.length; x++) {
			if (map.containsKey(target - arr[x])) {
				index[0] = x;
				index[1] = map.get(target - arr[x]);
				
				return index;
			} else {
				map.put(arr[x], x);
			}
		}
		return index;
	}

}
