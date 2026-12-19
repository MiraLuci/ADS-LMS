package by.it.group551051.akulenko.lesson01;

/*
 * Даны целые числа 1<=n<=1E18 и 2<=m<=1E5,
 * необходимо найти остаток от деления n-го числа Фибоначчи на m
 * время расчета должно быть не более 2 секунд
 */

public class FiboC {

    private long startTime = System.currentTimeMillis();

    public static void main(String[] args) {
        FiboC fibo = new FiboC();
        int n = 55555;
        int m = 1000;
        System.out.printf("fasterC(%d)=%d \n\t time=%d \n\n", n, fibo.fasterC(n, m), fibo.time());
    }

    private long time() {
        return System.currentTimeMillis() - startTime;
    }

    long fasterC(long n, int m) {
        // 1. Находим период Пизано для числа m
        long period = 0;
        long prev = 0;
        long curr = 1;

        // Ищем, когда пара (0, 1) повторится снова
        do {
            long next = (prev + curr) % m;
            prev = curr;
            curr = next;
            period++;
        } while (prev != 0 || curr != 1);

        // 2. Берем n по модулю периода
        long newN = n % period;

        // 3. Вычисляем newN-е число Фибоначчи по модулю m
        if (newN == 0) return 0;
        if (newN == 1) return 1;

        long a = 0;
        long b = 1;
        for (long i = 2; i <= newN; i++) {
            long temp = (a + b) % m;
            a = b;
            b = temp;
        }

        return b;
    }


}

