package food.utility;

import food.model.FoodOrder;
import food.service.Discountable;

public class OrderUtility {

    public static boolean validateAmount(double amount) {
        return amount > 0;
    }

    public static boolean validateCustomerName(String name) {
        return name != null && name.length() > 0;
    }

    public static void generateOrderSummary(FoodOrder order) {
        double bill = order.getAmount();
        double discount = ((Discountable) order).applyDiscount();
        double delivery = order.calculateDeliveryCharge();
        double payable = bill - discount + delivery;

        System.out.println("Order ID: " + order.getOrderId());
        System.out.println("Customer: " + order.getCustomerName());
        System.out.println("Type: " + order.getOrderType());
        System.out.println("Bill: " + bill);
        System.out.println("Discount: " + discount);
        System.out.println("Delivery Charge: " + delivery);
        System.out.println("Final Payable: " + payable);
        System.out.println();
    }
}
