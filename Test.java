package gym_management;

import java.util.Scanner;

public class Test {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter username: ");
        String inputUsername = input.nextLine();

        System.out.print("Enter password: ");
        int inputPassword = input.nextInt();

        Management mgmt = new Management();

        mgmt.setName("prome");
        mgmt.setPassword(2002014);

        String username = mgmt.getName();
        int password = mgmt.getPassword();

        int comparison = (inputUsername.compareTo(username));

        if (inputPassword == password && comparison == 0) {
            mgmt.gender();
            System.out.print("Select Gender: ");
            
            int genderChoice = input.nextInt();
            
            if (genderChoice == 1) {
                mgmt.ageMen();
                System.out.print("Select your age group: ");
                int ageGroup = input.nextInt();
                mgmt.exerciseMen(ageGroup);
            } else if (genderChoice == 2) {
                mgmt.ageWomen();
                System.out.println("Select your age group:");
                int ageGroup = input.nextInt();
                mgmt.exerciseWomen(ageGroup);
            } else {
                System.out.println("Invalid Selection");
            }

        } else {
            System.out.println("Invalid username or password");
        }
    }
}

 