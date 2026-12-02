public class DateTwo {
    // 1 = lunes ... 7 = domingo
    public int dayNumber = 1;

    public void displayDay() {
        if (dayNumber == 1) {
            System.out.println("lunes");
        } else if (dayNumber == 2) {
            System.out.println("martes");
        } else if (dayNumber == 3) {
            System.out.println("miercoles");
        } else if (dayNumber == 4) {
            System.out.println("jueves");
        } else if (dayNumber == 5) {
            System.out.println("viernes");
        } else if (dayNumber == 6) {
            System.out.println("sabado");
        } else if (dayNumber == 7) {
            System.out.println("domingo");
        } else {
            System.out.println("error la semana tiene 7 dias: " + dayNumber + " no es un dia valido (debe estar entre 1 y 7)");
        }
    }
}
