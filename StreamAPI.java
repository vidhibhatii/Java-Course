
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamAPI {
    public static void main(String[] args) {
        
        List<Integer> nums = Arrays.asList(2,6,5,3,5);

        //datatype variable = localvariable.stream()
        Stream<Integer> sortedValues = nums.stream()
                        .filter(n -> n%2==0)
                        .sorted();

        System.out.println(sortedValues);

    }
}
