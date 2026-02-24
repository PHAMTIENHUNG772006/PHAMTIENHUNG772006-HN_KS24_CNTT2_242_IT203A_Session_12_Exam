public class Coffee extends  Drink{
   private boolean hasMilk;

    public Coffee(String id, String name, int price, boolean hasMilk) {
        super(id, name, price);
        this.hasMilk = hasMilk;
    }

    @Override
    public double caculatePrice() {
        if (this.hasMilk){
            return this.getPrice() + 5000;
        }else {
            return this.getPrice();
        }
    }

    @Override
    public void displayInfo(){
       if (this.hasMilk){
           System.out.printf(" Mã đồ uống : %s | Tên đồ uống : %s | Giá : %d | Có sữa",super.getId(),super.getName(),super.getPrice());
       }else {
           System.out.printf(" Mã đồ uống : %s | Tên đồ uống : %s | Giá : %d |  Không có sữa",super.getId(),super.getName(),super.getPrice());
       }
    }
}
