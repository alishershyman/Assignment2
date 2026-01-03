import java.util.ArrayList;
import java.util.Collections;

public class Main {

    public static void main(String[] args) {

        ArrayList<Person> list = new ArrayList<Person>();

        list.add(new Employee("John", "Lennon", "Singer", 27045.78));
        list.add(new Employee("George", "Harrison", "Guitarist", 50000));
        list.add(new Student("Ringo", "Starr", 2.3));
        list.add(new Student("Paul", "McCartney", 3.8));

        Collections.sort(list);
        printData(list);
    }

    public static void printData(Iterable<Person> persons) {
        for (Person p : persons) {
            System.out.println(
                    p.toString() + " earns " + p.getPaymentAmount() + " tenge"
            );
        }
    }
}
