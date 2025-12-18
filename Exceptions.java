/*public class Exceptions {
    public static void main(String[] args) {
        int i = 0;
        int j = 0;

        try {
            j = 18/i;
        } catch (Exception e) {
            System.out.println("omgggggggg");
        }

        System.out.println(j);
        System.out.println("tatatattatatat");
    }
}*/

/*public class Exceptions {
    public static void main(String[] args) {
        int i = 2;
        int j = 0;

        int[] nums = new int[5];

        try {
            j = 18/i;
            System.out.println(nums[1]);
            System.out.println(nums[5]);
        } catch (Exception e) {
            System.out.println("omgggggggg");
        }

        System.out.println(j);
        System.out.println("tatatattatatat");
    }
}*/

// try-finally

public class Exceptions
{
    public static void main(String[] args) {

        int i = 0;
        @SuppressWarnings("unused")
        int j = 0;
        try{
            j = 18/i;
            System.out.println("Bye");
        }
        catch(Exception e)
        {
            System.out.println("somwthimg went wrong");

        }
        finally{
            System.out.println("Bye");

        }
    }
}