import java.util.*;
class Solution {
    public List<String> summaryRanges(int[] nums) {
        int i = 0;
        List<String> list = new ArrayList<>();
        
       
        while(i<nums.length){
            int start = nums[i];
            while(i+1<nums.length && (long)nums[i+1] == (long)nums[i]+1){
                i++;
            }
                if(start == nums[i]){
                    list.add(""+start);
                }else{
                    list.add(start +"->"+nums[i]);

                }
                i++;
                
            }
            return list;

        
           
            
        }
    }
