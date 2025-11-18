/*ASSIGNMENT 2.1
bronal ezekiel nyangweso
Adm no:: S10-4554-2023
*/
public class VacationCost {

    // Method to calculate the  total cost
    public static double calculateTotalCost(double accommodationCost, double mealCost, double activityCost) {
        return accommodationCost + mealCost + activityCost;
    }

    public static void main(String[] args){

        // the samble  data to be displayed
        double accommodationprice = 850.50;
        double mealspricce = 400.25;
        double activitiesprice = 200.00;

        double total = calculateTotalCost(accommodationprice, mealspricce, activitiesprice);

        System.out.println("Total Vacation Cost : $" + total);
    }
}

