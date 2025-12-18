
import java.util.HashMap;
import java.util.Map;

public class MapCol {

    public static void main(String[] args) {
        Map<String, Integer> students = new HashMap<>();
        students.put("vidhi", 87);
        students.put("vishal", 88);
        students.put("vish", 32);
        students.put("anju", 67);

        System.out.println(students);
        students.containsKey("vish");
    }
}
