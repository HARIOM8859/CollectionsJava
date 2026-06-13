import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ClearProgram {
    public static void main(String[] args) {
        List<Integer> nums = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        for(int i=0; i<5; i++){
            System.out.println("Enter the "+i+" Element: ");
            nums.add(sc.nextInt());
        }
        System.out.println("list is: "+nums);
        if(nums.isEmpty()){
            System.out.println("List is empty");
        }
        else{
            System.out.println("List is not empty");
        }
        nums.clear();
        System.out.println("List is: "+nums);
        if(nums.isEmpty()){
            System.out.println("List is empty");
        }
        else{
            System.out.println("List is not empty");
        }

    }
}
