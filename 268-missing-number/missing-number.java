class Solution {
    public int missingNumber(int[] nums) {
        int curr=0,sum=0;
        for(int i=0;i<nums.length;i++){
           curr+=nums[i];
        }
         for(int i=0;i<=nums.length;i++){
         
           sum+=i;
        }
        return sum- curr;
    }
}
/*
        int xor = nums.length;

        for (int i = 0; i < nums.length; i++) {
            xor ^= i;
            xor ^= nums[i];
        }

        return xor;
    }
}
*/
