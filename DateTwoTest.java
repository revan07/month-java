public class DateTwoTest {
    public static void main(String[] args) {
        DateTwo date = new DateTwo();
        int[] valores = {1, 2, 3, 4, 5, 6, 7, 8};
        for (int i = 0; i < valores.length; i++) {
            date.dayNumber = valores[i];
            date.displayDay();
        }
    }
}
