package array;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class mergeIntervals {

	public static void main(String[] args) {
		int intervals[][] = {{1,3},{2,6},{8,9},{15,18},{16,17}};
		
		List<int[]> ans = mergeInterval(intervals);
		
//		for(int x[] : ans) System.out.println(x[0]+","+x[1]);
	}
	
	
	public static List<int[]> mergeInterval(int intervals[][]){
		List<int[]> merged = new ArrayList<>();
		Arrays.sort(intervals, (a,b) -> a[0]-b[0]);
		
		int start = intervals[0][0];
		int end = intervals[0][1];
				
		for(int i[] : intervals) {
			if(i[0] <= end) {
				end = Math.max(i[1], end);
			}else {
				System.out.println(start + "," + end);
				merged.add(new int[] {start, end});
				start = i[0];
				end = i[1];
			}
		}
		merged.add(new int[]{start,end});
		return merged;
		
	}

}
