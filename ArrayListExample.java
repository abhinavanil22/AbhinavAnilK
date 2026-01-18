import java.util.*;

public class ArrayListExample{
  public static void main(String[] args) {
    ArrayList<String> cars = new ArrayList<>();
    cars.add("Volvo");
    cars.add("BMW");
    cars.add("Ford");
    cars.add("Mazda");
    System.out.println(cars);
    cars.remove(3);
    System.out.println("After remove operation: "+ cars);
    System.out.println("Size of the ArrayList is "+ cars.size());
  }
}