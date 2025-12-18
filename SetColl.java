import java.util.HashSet;
import java.util.Set;

public class SetColl {
    
    public static void main(String[] args) {
        
        Set<Integer> nums = new HashSet<>();
        nums.add(22);
        nums.add(66);
        nums.add(32);
        nums.add(54);

        for (int n : nums) {
            System.out.println(n);
        }
    }
}

// we can also use treeset when we want to have sorted elements
//tree set implements navigational set and it extends SortedSet
//we can also have collection in treeset becaise it extends collection framework

