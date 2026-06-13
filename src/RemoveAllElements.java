import java.util.ArrayList;
import java.util.List;

public class RemoveAllElements {
    public static void main(String[] args) {
        List<Integer> nums = new ArrayList<>();
        nums.add(10);
        nums.add(20);
        nums.add(10);
        nums.add(20);
        nums.add(40);
        System.out.println(nums);
        nums.remove(3);
        System.out.println(nums);
    }
}
