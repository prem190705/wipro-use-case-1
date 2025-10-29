import java.util.ArrayList;

public class Arrdeletion {
    public static void main(String[] args) {

        ArrayList<Integer> numbers = new ArrayList<>();

     
        numbers.add(1);
        numbers.add(2);
        numbers.add(4);
        numbers.add(5);

        System.out.println("Original ArrayList: " + numbers);

     
        numbers.add(2, 3);  

        System.out.println("ArrayList after insertion: " + numbers);
    }
}
