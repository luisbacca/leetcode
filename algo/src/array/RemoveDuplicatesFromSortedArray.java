package array;

public class RemoveDuplicatesFromSortedArray {


    public static void main(String[] args) {
//        int res = RemoveDuplicatesFromSortedArray.removeDuplicates(
//                new int[]{1,1,2}
//        );
//        int res = RemoveDuplicatesFromSortedArray.removeDuplicates(
//                new int[]{0,0,1,1,1,2,2,3,3,4}
//        );
        int res = RemoveDuplicatesFromSortedArray.removeDuplicates(
                new int[]{1,2,3}
        );
        System.out.println(res);
    }

    public static int removeDuplicates(int[] nums) {

        if (nums.length == 1)
            return 1;

        /**
         * nums [1,1,2]
         * slowPointer = 0
         * fastPointer = 0
         * loop from 0 to nums.length
         * while (nums[sP] == nums [fP]) -> fP++
         * if different , counter +1
         * nums[sP+1] = nums [fP]
         * return counter
         */
        int counter = 0;
        int sP = 0;
        int fP = 0;
        for (int i = 0; i < nums.length; i++){
            if (nums[sP] == nums[fP]){
                fP++;
                continue;
            }

            sP++;
            nums[sP] = nums[fP];
            counter++;
            fP++;
        }

        return counter+1;
    }


}
