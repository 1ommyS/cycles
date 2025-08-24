import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    //    catppucin mocha
    public static void main(String[] args) {
//        int a = 9 / 2; // a = 4
//        double b = 9.0 / 2; // 4.5
//        int c = 9 % 2;
//        int e = 10 % 4; // 2
//
//        // 10 - 4 * 2
//        // a % b -> [0, b)
//
//        int chislo = 143436789;
//
//        int poslednyaCifra = chislo % 10;
//        int predposlednyaCifra = (chislo / 10) % 10;
//        int newRazryd = (chislo / 10 / 10) % 10;
//
//        System.out.println(poslednyaCifra);
//        System.out.println(predposlednyaCifra);
//        System.out.println(newRazryd);

        /*
         Работа светофора для пешеходов запрограммирована следующим образом:
         в начале каждого часа в течение трех минут горит зеленый сигнал,
         затем в течение двух минут — красный, в течение трех минут — опять зеленый и т. д. Дано вещественное число t,
         означающее время в минутах, прошедшее с начала очередного часа. Определить, сигнал какого цвета горит для пешеходов
         в этот момент
         */
        Scanner sc = new Scanner(System.in);
     /*
        double t = sc.nextDouble();

        double cycle = t % 5;
        // 0,1,2 - зеленый сигнал
        // 3,4 - красный сигнал

        if (cycle < 3) {
            System.out.println("Зеленый сигнал");
        } else {
            System.out.println("Красный сигнал");
        }*/
//        пока
       /* int newChislo = sc.nextInt();

        while (newChislo > 0) {
            int cifra = newChislo % 10;
            System.out.println("Цифра " + cifra);

//            newChislo = newChislo / 10;
            newChislo /= 10;
        }*/

//        int ppp = 5;
//        System.out.println(ppp);
//        System.out.println(ppp++);
//        System.out.println(++ppp);

//        int i = 0;
//        System.out.printf("%s\n", "пупупу");
//        System.out.printf("%.3f\n", 140.931293129);
//        String minutes = String.format("%s мин, %d", "120", 90);
//        System.out.println(minutes);

//        while (i < 10) {
//            System.out.println("Увы и ах завтра на работу: #" + i);
//            i = i + 1;
//            i += 1;
//            i++;
//            ++i;
//        }

        // найти сумму всех чисел в отрезке от 100 до 400
//        int left = 10;
//        int sum = 0;
//
//        while (left <= 40) {
////            sum = sum + left;
//            sum += left;
//            left++;
//        }
//        System.out.println(sum);

        // пользователь вводит числа, а мы считаем их сумму. Программа останавливается, если пользователь ввел 0.

//        int a = sc.nextInt();
//        int sum = a;
//
//        while (a != 0) {
//            a = sc.nextInt();
//            sum += a;
//        }
//        System.out.println(sum);

//        вводится n. сказать, простое ли это число

//        int n = sc.nextInt();
//        boolean isNotSimple = true;
//
//        int i = 2;
//
//        while (i < n) {
//            if (n % i == 0) {
//                isNotSimple = false;
////                System.out.println("Число не простое. Оно делится на " + i);
//                break;
//            }
//
//            i++;
//        }
//
////        System.out.println(isNotSimple ? "Число простоe" : "Число не простое");
//        if (isNotSimple) {
//            System.out.println("Число простое");
//        } else {
//            System.out.println("Число не простое");
//        }

        // вводим число, найти сумму всех четных чисел [0, x].
//  четное число = 2k, нечетное число 2k+1;
//        int x = sc.nextInt();
//        int i = 3;
//        int sum = 0;
//
//        while (i < x) {
//            if (i % 2 == 0) {
//            System.out.println(i);
//            sum += i;
//            }

//            i = i + 2;
//        }

//        System.out.println("Сумма=" + sum);

//        сколько нулей в числе

//        int x = sc.nextInt();
//        int counterZero = 0;
//        int counterOne = 0;
//
//        while (x > 0) {
//            if (x % 10 == 0) {
//                counterZero++;
//            }
//            if (x % 10 == 1) {
//                counterOne++;
//            }
//
//            x /= 10;
//        }
//
//        System.out.println("Нулей: " + counterZero);
//        System.out.println("Единиц: " + counterOne);

        // считаем сумму до тех пор пока пользователь не введет 0
// ищем min, max среди введеных чисел
        int a;
//        int sum = 0;
        int min = Integer.MAX_VALUE; // 2^31 - 1
        int max = Integer.MIN_VALUE; // -2^31

        int counter = 0;
        do {
            a = sc.nextInt();
//            sum = sum + a;

            if (a == 60) {
                counter++;
            }

            if (a < min) {
                min = a;
            }

            if (a > max) {
                max = a;
            }
        } while (counter < 2);
        System.out.printf("Минимум %d, Максимум %d \n", min, max);
    }
}