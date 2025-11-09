import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class WildCardGenerics {
    public static void main(String[] args) {

        System.out.println(sum(Arrays.asList(1,2,23,35)));

        List<? super Integer> list = new ArrayList<>(Arrays.asList(1,2,3));
        list.add(4);
        System.out.println(list);

    }

    public static double sum (List<? extends Number> list){
        double sum =0;
        for (Number number:list){
            sum+=number.doubleValue();
        }

        return sum;
    }

}
