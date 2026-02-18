import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class RotationContent {

    public static List<Integer> rotateContent(List<Integer> content, int k) {
        List<Integer> result = new ArrayList<>(content);
        Collections.rotate(result, k); // right rotation
        return result;
    }

    public static void main(String[] args) {
        List<Integer> content = Arrays.asList(1, 2, 3, 4, 5);
        System.out.println(rotateContent(content, 2));
    }
}
