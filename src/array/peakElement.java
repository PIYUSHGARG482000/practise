package array;

public class peakElement {

	public static void main(String[] args) {
		// We have to find the peak element in array (element which is greater than their neighbors)
		int arr[] = {1,2,3,1}; //3 is peak element here
		System.out.println(binarySearchApproach(arr));

	}
	
	public static int binarySearchApproach(int arr[]) {
		int low = 0;
		int high = arr.length-1;
		
		while(low < high) {
			int mid  = low + (high -low)/2;
			
			if(arr[mid] > arr[mid+1]) {
				high = mid;
			}else {
				low = mid+1;
			}
		}
		
		return arr[low];
		
	}
	
	
	
	public static int bruteforce(int arr[]) {
		int peak = -1;
		for(int x=0; x<arr.length; x++) {
			if(x-1 >= 0 && x+1 < arr.length) {
				if(arr[x] > arr[x-1] && arr[x] > arr[x+1]) {
					peak = arr[x];
					break;
				}
			}
			
		}
		return peak;
		
	}
	
	

}
