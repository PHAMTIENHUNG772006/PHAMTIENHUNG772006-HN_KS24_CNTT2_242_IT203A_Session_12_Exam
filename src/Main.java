//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Coffee coffee = new Coffee("CF001","Bạc sỉu",30000,true);

        FruitJuice orenjuice = new FruitJuice("FR001","Nước cam",40000,10);
        Drink[]drinks = new Drink[3];
        drinks[0] = coffee;
        drinks[1] = orenjuice;

        for (int i = 0; i < drinks.length; i++) {
            if (drinks[i] == null){
                continue;
            }else {
                System.out.println("\n");
                if (drinks[i] instanceof FruitJuice){
                    ((FruitJuice) drinks[i]).mix();
                }

                drinks[i].displayInfo();
                System.out.println("\n");
                System.out.println("Thành tiền : " + drinks[i].caculatePrice());;
            }



        }

    }
}