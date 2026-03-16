import java.util.ArrayList;
import java.util.Scanner;

public class NameCatcher {
    public static void main(String[] args) {

        ArrayList<String> names = new ArrayList<>();
        Scanner input = new Scanner(System.in);

        System.out.print("how many names do you want to enter? ");
        int n = input.nextInt();
        input.nextLine();

        for(int i = 0; i < n; i++){
            System.out.print("enter name: ");
            names.add(input.nextLine());
        }

        System.out.print("enter name to find: ");
        String target = input.nextLine();

        names.forEach(name -> {
            if(name.equalsIgnoreCase(target)){
                System.out.println("Eureka");
            }
        });

        input.close();
    }
}