
import java.util.ArrayList;

class ArrayLists{
    public static void main(String[] args) {
        ArrayList<String> al = new ArrayList<>();

        //if want to add elements
        al.add("hello");
        al.add("Vidhi");

        System.out.println("Orignal lists :" +al);

        // add elements at specific index
        al.add(1, "Pyari");
        System.out.println("After adding Pyari:" + al);

        // removing
        al.remove("hello");
        //for index
        al.remove(0);

        System.out.println("after removing: " + al);

        //updating value
        al.set(0, "Chalo");
        System.out.println("after updation: " + al);
    }
}