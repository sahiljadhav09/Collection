import java.sql.SQLOutput;
import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ArrayList<String> car = new ArrayList<String>();
        car.add("BMW");
        car.add("Mercedes");
        car.add("Audi");
        car.add("BMW");
        car.add("Mercedes");
        System.out.println(car);
        car.add(0,"sahil");
        System.out.println(car);

        car.set(0, "Mercedes");
        System.out.println(car);
        car.remove(0);
        System.out.println(car);
        System.out.println(car.size());

//        for(int i=0; i<car.size(); i++) {
//         System.out.print(car.get(i));

        for(String s : car)
        {
            System.out.println(s);

        }
    }
}