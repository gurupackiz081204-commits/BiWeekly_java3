package problems;
import java.util.Arrays;

public class sumclosest {
	
	public static int sumClosest(int[] nums, int target) {
        Arrays.sort(nums);

        int closesum=nums[0]+nums[1]+nums[2];
        int sum=0;

        for(int i=0;i<nums.length;i++){
            int left=i+1,right=nums.length-1;

            while(left<right){
                sum=nums[i]+nums[left]+nums[right];

                if(Math.abs(sum-target) < Math.abs(closesum-target)){
                    closesum=sum;
                }

            if(sum<target){
                left++;
            }
            else if(sum>target){
                right--;
            }
            else{
               return sum;
            }
            }
        }
     return closesum; 
    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] nums=new int[] {-1,2,1,-4};
		int target=1;
		
		System.out.println(sumClosest(nums,target));

	}

}
