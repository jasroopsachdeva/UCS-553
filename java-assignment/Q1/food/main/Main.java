package food.main;

import food.model.FoodOrder;
import food.model.RegularOrder;
import food.model.PremiumOrder;
import food.utility.OrderUtility;

public class Main {
    public static void main(String[] args) {

        FoodOrder[] orders = new FoodOrder[6];
        orders[0] = new RegularOrder(101, "Aman", 500);
        orders[1] = new PremiumOrder(102, "Neha", 1200);
        orders[2] = new RegularOrder(103, "Ravi", 300);
        orders[3] = new PremiumOrder(104, "Simran", 2000);
        orders[4] = new RegularOrder(105, "Karan", 750);
        orders[5] = new PremiumOrder(106, "Priya", 950);

        System.out.println("Restaurant: " + FoodOrder.restaurantName);
        System.out.println();

        for (int i = 0; i < orders.length; i++) {
            if (OrderUtility.validateAmount(orders[i].getAmount())
                    && OrderUtility.validateCustomerName(orders[i].getCustomerName())) {
                OrderUtility.generateOrderSummary(orders[i]);
            }
        }

        FoodOrder.displayTotalOrders();
    }
}
