
import java.util.Arrays;
import java.util.List;



class ForEach{
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(3,6,5,4);
        
        nums.forEach(n -> System.out.println(n));

        
        /*
        int sum = 0;
        for (int n : nums)
        {
            if(n%2==0)
            {
                n = n*2;
            }
            sum = sum + n;
        }

        System.out.println(sum); */
    }
}