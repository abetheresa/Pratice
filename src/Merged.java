import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

//Given two array, find the median.
public class Merged {
    public static void main(String[] args) {
        int[] nums = {1,2};
        int[] nums2 = {3,4};
        System.out.println(findMedianSortedArrays(nums,nums2));

    }
    public static double findMedianSortedArrays(int[] nums1, int[] nums2) {
        List<Integer> list = new ArrayList<>();
        double mean = 0;
        for(int num:nums1){
            list.add(num);
        }
        for(int num: nums2){
            list.add(num);
        }
        Collections.sort(list);
        int size = list.size();
        int middleIndex = size/2;
        if(size % 2 == 0){
            return ((double)list.get(middleIndex) + list.get(middleIndex-1))/2;
        }else{
            return list.get(middleIndex);
        }
    }
}
