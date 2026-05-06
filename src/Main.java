//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // задача 1
        int savings = 0;
        short months = 0;
        while (savings < 2459000) {
            savings += 15000;
            months += 1;
        }
        System.out.println("Месяц " + months + ", сумма накоплений равна " + savings);
        // задача 2
        byte number = 0;
        while (number < 10) {
            number += 1;
            System.out.print(number + " ");
        }
        System.out.println();
        while (number >= 1) {
            System.out.print(number + " ");
            number -= 1;
        }
        System.out.println();
        // задача 3
        int population = 12000000;
        int birthRate = population / 1000 * 17;
        int deathRate = population / 1000 * 8;
        byte year = 0;
        while (year < 10) {
            year += 1;
            population += birthRate;
            population -= deathRate;
            System.out.println("Год " + year + ", численность населения составляет " + population);
        }
        // задача 4
        int bankAccount = 15000;
        short month = 0;
        while (bankAccount < 12000000) {
            month += 1;
            bankAccount = (bankAccount + 15000) + bankAccount * 7 / 100;
            System.out.println("Месяц " + month + ", кол-во накоплений: " + bankAccount);
        }
        System.out.println();
        // задача 5
        int anotherBankAccount = 15000;
        short moreMonths = 0;
        while (anotherBankAccount < 12000000) {
            moreMonths += 1;
            anotherBankAccount = (anotherBankAccount + 15000) + anotherBankAccount * 7 / 100;
            if (moreMonths % 6 == 0) {
                System.out.println("Месяц " + moreMonths + ", кол-во накоплений: " + anotherBankAccount);
            }
        }
        System.out.println();
        // задача 6
        byte monthsIn9Years = 12 * 9;
        int oneMoreBankAccount = 15000;
        byte counter = 0;
        while (counter < monthsIn9Years) {
            counter += 1;
            oneMoreBankAccount = (oneMoreBankAccount + 15000) + oneMoreBankAccount * 7 / 100;
            if (counter % 6 == 0) {
                System.out.println("Месяц " + counter + ", кол-во накоплений: " + oneMoreBankAccount);
                }
            }
        // задача 7
        for ( int date = 3; date <= 31; date += 7) {
            System.out.println("Сегодня пятница, " + date + "-е числою Нужно подготовить отчёт");
        }
        // задача 8
        int startingYear = 1826;
        int theLastYear = 2126;
        for ( int i = startingYear; i <= theLastYear; i++) {
            if (i % 79 == 0) {
                System.out.println("Год: " + i + ", прилетела комета");
            }
        }
    }
}