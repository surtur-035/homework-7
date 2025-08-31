
public class Main {
    public static void main(String[] args) {


        System.out.println("Задание 1");
        int savingsToBank = 15000;
        int totalInBank = 0;
        int i = 0;
        while (totalInBank < 2_459_000) {
            i = i + 1;
            totalInBank = totalInBank + savingsToBank;
            System.out.println("Месяц " + i + ", сумма накоплений равна " + totalInBank + " рублей");
        }

        System.out.println("Задание 2");
        int num = 0;
        while (num < 10) {
            num = num + 1;
            System.out.print(num + " ");
        }

        System.out.println();

        for (; num > 0; num-- ) {
            System.out.print(num + " ");
        }
        System.out.println();

        System.out.println("Задание 3");
        int peopleInY = 12_000_000;
        int bornInY = 17;
        int deathInY = 8;
        for (i = 1; i <= 10; i ++){
            int births = peopleInY * bornInY / 1000;
            int deaths = peopleInY * deathInY / 1000;
            peopleInY = peopleInY + births - deaths;
            System.out.println("Год " + i + ", численность населения составляет " + peopleInY);
        }

        System.out.println("Задание 4");
        int savings = 15000;
        int total = 0;
        int months = 0;
        while (total < 12_000_000) {
            months = months + 1;
            total = total + savings + (savings / 100 * 7);
            System.out.println("Месяц " + months + ", сумма накоплений равна " + total + " рублей");
        }

        System.out.println("Задание 5");
        int savingsVasiliy = 15000;
        int totalVasiliy = 0;
        int monthsVasily = 0;
        while (totalVasiliy < 12_000_000) {
            monthsVasily = monthsVasily + 1;
            totalVasiliy = totalVasiliy + savingsVasiliy + (savingsVasiliy / 100 * 7);
            if (monthsVasily % 6 == 0) {
                System.out.println("Месяц " + monthsVasily + ", сумма накоплений равна " + totalVasiliy + " рублей");
            }
        }

        System.out.println("Задание 6");
        int savingsForNineYears = 15000;
        int totalForNineYears = 0;
        for (i = 1; i <= 108; i++) {
            totalForNineYears = totalForNineYears + savingsForNineYears + (savingsForNineYears / 100 * 7);
            if (i % 6 == 0) {
                System.out.println("Месяц " + i + ", сумма накоплений равна " + totalForNineYears + " рублей");
            }
        }

        System.out.println("Задание 7");
        int daysInMonth = 31;
        int dayOfMonth = 5;
        for (; dayOfMonth <= daysInMonth; dayOfMonth = dayOfMonth + 7) {
            System.out.println("Сегодня пятница, " + dayOfMonth + "-е число. Необходимо подготовить отчет");
        }

        System.out.println("Задание 8");
        int year = 2025;
        int initialYear = year - 200;
        int finalYear = year + 100;
        for (int cometYear = 0; cometYear <= finalYear; cometYear = cometYear + 79) {
            if (cometYear >= initialYear && cometYear <= finalYear) {
                System.out.println(cometYear);
            }
        }

    }
}
