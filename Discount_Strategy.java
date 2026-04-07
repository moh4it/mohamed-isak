
public class Discount_Strategy implements DiscountStrategy {
    @Override
    public double applyDiscount(double fee) {
        return fee * 0.85; // 15% discount
    }

}