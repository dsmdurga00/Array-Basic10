package arrays;

import java.util.Arrays;

public class Array10 {
	
	public static int duplicate1(int[] arr)
	{
		Arrays.sort(arr);
		int dup = -1;
		for(int i=0; i<arr.length-1; i++)
		{
			if(arr[i]==arr[i+1])
			{
				 dup = arr[i];
			}
		}
		return dup;
	}
	
	public static int duplicate2(int[] arr)
	{
		int dup = -1;
		for(int i=0; i<arr.length-1;i++) 
		{
			for(int j=i+1; j<arr.length;j++)
			{
				if(arr[i]==arr[j])
				{
					//System.out.println("Duplicate Element is :" + arr[i]);
					dup = arr[i];
				}
			}
		}
		return dup;
	}

	public static void main(String[] args) {

		System.out.println("Program for Finding Duplicate Element in Array where Array size is N. Element lies 0 to N-2. \n");
		
		int[]arr = {0,3,1,2,1};
		
        // System.out.println("Duplicate Element is : " + Array10.duplicate1(arr));
         System.out.println("Result is :" + Array10.duplicate2(arr));

	}

}
