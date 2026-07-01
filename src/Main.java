import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Integer> intList = Arrays.asList(1, 2, 5, 16, -1, -2, 0, 32, 3, 5, 8, 23, 4);
        List<Integer> rem = new ArrayList<>();
        for (Integer inti : intList) {
            if (inti > 0){
                if (inti % 2 == 0){
                    rem.add(inti);
                }
            }
        }
        Collections.sort(rem);
        System.out.print(rem);
    }
}
