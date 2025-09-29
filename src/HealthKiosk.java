import java.util.Random;

public class HealthKiosk {
    import java.util.Random;
import java.util.Scanner;
    public class HealthKiosk {
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            Random rand = new Random();

            //Service Router
            System.out.print("Enter the service letter: ");
            String letter = input.nextLine();

            char code = input.next().charAt(0);
            if (Character.isUpperCase(code)){

                switch (letter){
                    case "P":
                        System.out.print("Go to Pharmacy DesK");
                        break;
                    case "L":
                        System.out.print("Go to the Lab Desk");
                        break;
                    case "T":
                        System.out.print("Go to the Triage Dest");
                        break;
                    case "C":
                        System.out.print("Go to the Counseling DesK");
                        break;
                    default:
                        System.out.println("Invalid input");



                }
                //Mini HealthMetric
                System.out.println("Enter the Health Metric(1 = BMI, 2 = Dosage, 3 = Trig): ");
                Scanner scanner = new Scanner(System.in);
                System.out.print("Enter your choice: ");
                int choice = input.nextInt();
                if (choice == 1){
                    System.out.print("Enter your weight (Kg): ");
                    Scanner weightInput = new Scanner(System.in);
                    double weight = weightInput.nextDouble();

                    System.out.print("Enter your height (m): ");
                    Scanner heightInput = new Scanner(System.in);
                    double height = heightInput.nextDouble();

                    //BMI calculation
                    double BMI = weight / Math.pow(height,2);
                    double roundedBMI = Math.round(BMI*10)/10.0;
                    System.out.println("Your BMI is: " + roundedBMI);

                    //Dosage Roundup
                    Scanner dosageInput = new Scanner(System.in);
                    double dosage = dosageInput.nextDouble();
                    System.out.println("Enter your Dosage (mg): ");

                    double Dosage = dosageInput.nextDouble();
                    double roundedDosage = Math.ceil(Dosage*10)/10.0;
                    System.out.println("Your Dosage is: " + roundedDosage);

                    //Trig Helper
                    Scanner trigInput = new Scanner(System.in);
                    System.out.println("Enter an angle in degrees: ");

                    double sinValue = Math.sin(radians);
                    double cosValue = Math.cos(radians);
                    System.out.println("Your SinValue is: " + sinValue);
                    System.out.println("Your CosValue is: " + cosValue);

                    double roundedSinValue = Math.round(sinValue * 1000)/1000.0;
                    double roundedCosValue = Math.round(cosValue * 1000)/1000.0;
                    System.out.println("Your SinValue is: " + roundedSinValue);
                    System.out.println("Your CosValue is: " + roundedCosValue);



                    //ID Sanity Check
                    char letter2 = letter.charAt("A" + rand.nextInt(26));
                    StringBuilder digits = new StringBuilder();
                    for (int i = 0; i < 4; i++) {
                        int number = rand.nextInt(10);
                        digits.append(letter2);
                    }
                    String shortID = letter2 + digits.toString();
                    System.out.println("Your Generated ID is: " + shortID);

                    if (shortID.length() != 5) {
                        System.out.println("Invalid input");
                    }else if(!Character.isLetter(shortID.charAt(0))) {
                        System.out.println("Invalid input. First Character is letter");
                    }else if(!Character.isDigit(shortID.charAt(1)) ||
                            !Character.isDigit(shortID.charAt(2)) ||
                            !Character.isDigit(shortID.charAt(3)) ||
                            !Character.isDigit(shortID.charAt(4))) {
                        System.out.println("Invalid input. Last 4 characters are Digits");
                    }else{
                        System.out.println("Your ID is OK");


                        //Secure Display code
                        char letter = (char) ("A" + rand.nextInt(26));
                        StringBuilder digits2 = new StringBuilder();
                        for (int i = 0; i < 4; i++) {
                            int number2 = rand.nextInt(7) + 3;
                            digits2.append(number2);
                        }
                        String studentID = letter + digits2.toString();
                        System.out.println("Your Student ID is: " + studentID);


                        System.out.println("Enter your weight (kg): ");
                        double weight = input.nextDouble();

                        System.out.println("Enter your height (m): ");
                        double height = input.nextDouble();

                        double BMI = weight * height;
                        System.out.println("Your BMI is: " + BMI);


                        System.out.println("Enter Your first Name: ");
                        String firstName = input.next();

                        char base =  Character. toUpperCase(firstName.charAt(0));
                        char shifted = (char) ("A" + (base - "A" + 2) % 26);

                        String LastTwo =  studentID.substring(studentID.length()-2);
                        String displayedCode = " " + shifted + LastTwo + "-" + BMI;
                        System.out.println("Your Code is: " + displayedCode);
                    }




                }
            }



        }














    }
}
