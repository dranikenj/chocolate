public class Main {
    public static void main(String[] args) {
        int money = 15;
        int price = 1;
        int wrap = 3;

        int chocBars = money / price;
        int wrappers = chocBars;

        while (wrappers >= wrap){
            int newbars = wrappers / wrap;
            wrappers = wrappers % wrap + newbars;
            chocBars += newbars;
        }
        System.out.println("Количество шоколадок: " + chocBars );
    }
}