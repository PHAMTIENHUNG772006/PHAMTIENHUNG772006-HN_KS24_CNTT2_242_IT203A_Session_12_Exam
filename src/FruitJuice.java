public class FruitJuice extends Drink implements IMixable{
    private double discountPrecent;

    public FruitJuice(String id, String name, int price, double discountPrecent) {
        super(id, name, price);
        this.discountPrecent = discountPrecent;
    }

    @Override
    public double caculatePrice() {
        return this.getPrice() - (this.getPrice() * this.discountPrecent / 100);
    }

    @Override
    public void mix() {
        System.out.println("Đang ép trái cây tươi...");
    }
}
