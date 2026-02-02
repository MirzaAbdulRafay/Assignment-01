 import java.util.Scanner;

class AbdulRafayCSE  {
    public static void main(String[] args) throws Exception {
        Scanner keya = new Scanner(System.in);
        double lenght;
        System.out.print("ENTER LENGHT IN INCHES:");
        lenght = keya.nextDouble();
        System.out.print("LENGHT IN FEET:");
        lenght = lenght/12;
        System.out.println(lenght);

        double breadth;
        System.out.print("ENTER BREADTH IN INCHES:");
        breadth = keya.nextDouble();
        System.out.print("BREADTH IN FEET:");
        breadth = breadth/12;
        System.out.println(breadth);

        double p;
        System.out.print("ENTER PRICE PER SQUARE FEET:");
        p = keya.nextDouble();

        double discount;
        System.out.print("ENTER DISCOUNT:");
        discount = keya.nextDouble();
        System.out.print("BEFORE DISCOUNT PRICE:");
        System.out.println(p);

        discount = p*(discount/100);
        discount = p - discount;
        System.out.print("AFTER DISCOUNT PRICE:");
        System.out.print(discount);

    }
}
