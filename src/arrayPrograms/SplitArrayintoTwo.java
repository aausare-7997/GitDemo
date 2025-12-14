package arrayPrograms;

import java.util.*;

public class SplitArrayintoTwo {

	public static void main(String[] args) {
		//Write a program to split array and create two sorted array list. 
		int[] arr1 = {2,4,6,8,11,10,12,14,12};
		List<List<Integer>> list = new ArrayList<>();
		ArrayList<Integer> arr2 = new ArrayList<>();
		ArrayList<Integer> arr3 = new ArrayList<>();
			
		for(int i=0;i<arr1.length;i++) {
			
			if(arr1[i]<=11) {
				arr2.add(arr1[i]);
				if(arr1[i]==11) {
					arr3.add(arr1[i]);
				}
			}
			else {
				arr3.add(arr1[i]);
			}
		}
		//To Sort a Array / List using collections
		//Collections.sort(arr2);
		//Collections.sort(arr3);
		
		//sort in descending order
		Collections.sort(arr2, Collections.reverseOrder());
		Collections.sort(arr3, Collections.reverseOrder());
		list.add(arr2);
		list.add(arr3);
		System.out.println(list);
	}
}
