//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.println("Задача 1");
        int firstFriday = 2;
        int i = 1;
        for (; i <= 31; i++) {
            if (i == firstFriday) {
                System.out.println("Сегодня пятница, " + i + "-е число. Необходимо подготовить отчет");
                firstFriday = firstFriday + 7;
            }
        }
        System.out.println();
        System.out.println("Задача 2.1");
        int currentDistance = 0;
        int finishDistance = 42195;
        do {
            System.out.println("Держитесь! Осталось " + (finishDistance - currentDistance) + " метров");
            currentDistance += 500;
        } while (currentDistance <= finishDistance);
        System.out.println();
        System.out.println("Задача 2.2");
        currentDistance = 0;
        for (; currentDistance <= finishDistance; currentDistance += 500) {
            System.out.println("Держитесь! Осталось " + (finishDistance - currentDistance) + " метров");
        }
        System.out.println();
        System.out.println("Задача 3.1");
        int cash = 600;
        System.out.print(cash + " рублей хватит на ");
        int dayNumber = 0;
        while (cash > 0) {
            dayNumber++;
            if (dayNumber % 5 == 0) {
                continue;
            }
            cash = cash - 100;
        }
        System.out.print(dayNumber + " дней");
        System.out.println();
        System.out.println("Задача 3.2");
        cash = 600;
        System.out.print(cash + " рублей хватит на ");
        dayNumber = 0;
        for (; cash > 0; ) {
            dayNumber++;
            if (dayNumber % 5 == 0) {
            } else cash = cash - 100;
        }
        System.out.print(dayNumber + " дней");
        System.out.println();
        System.out.println("Задача 4");
        int month = 0;
        int total = 0;
        do {
            month++;
            total = total + 15000;
            if (month % 6 == 0) {
                total = total + (total/100*7);
            }
            System.out.println(" Месяц " + month + " сумма накоплений = " + total + " рублей");
            if (total >= 12000000) {
                break;
            }
        } while (true);
        System.out.println();
        System.out.println("Задача 5");
        int charge = 20;
        int minute = 0;
        int overheats = 0;
        while (charge < 100) {
            minute ++;
            if (minute % 10 == 0){
                overheats ++;
                System.out.println("Перегрев аккумулятора!");
                minute += 2;
                continue;
            }
            charge +=2;
            if (overheats == 3) {
               System.out.println("Зарядка прекращена. Текущий заряд: " + charge + "%");
               break;
            }
        }
    }
}

