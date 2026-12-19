package by.it.group551051.akulenko.lesson05;

import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.Scanner;

/*
Видеорегистраторы и площадь.
На площади установлена одна или несколько камер.
Известны данные о том, когда каждая из них включалась и выключалась (отрезки работы)
Известен список событий на площади (время начала каждого события).
Вам необходимо определить для каждого события сколько камер его записали.

В первой строке задано два целых числа:
    число включений камер (отрезки) 1<=n<=50000
    число событий (точки) 1<=m<=50000.

Следующие n строк содержат по два целых числа ai и bi (ai<=bi) -
координаты концов отрезков (время работы одной какой-то камеры).
Последняя строка содержит m целых чисел - координаты точек.
Все координаты не превышают 10E8 по модулю (!).

Точка считается принадлежащей отрезку, если она находится внутри него или на границе.

Для каждой точки в порядке их появления во вводе выведите,
скольким отрезкам она принадлежит.
    Sample Input:
    2 3
    0 5
    7 10
    1 6 11
    Sample Output:
    1 0 0

*/

public class A_QSort {

    public static void main(String[] args) throws FileNotFoundException {
        InputStream stream = A_QSort.class.getResourceAsStream("dataA.txt");
        A_QSort instance = new A_QSort();
        int[] result = instance.getAccessory(stream);
        for (int index : result) {
            System.out.print(index + " ");
        }
    }

    int[] getAccessory(InputStream stream) throws FileNotFoundException {
        //подготовка к чтению данных
        Scanner scanner = new Scanner(stream);
        //!!!!!!!!!!!!!!!!!!!!!!!!!     НАЧАЛО ЗАДАЧИ     !!!!!!!!!!!!!!!!!!!!!!!!!
        //число отрезков отсортированного массива
        int n = scanner.nextInt();
        Segment[] segments = new Segment[n];
        //число точек
        int m = scanner.nextInt();
        int[] points = new int[m];
        int[] result = new int[m];

        //читаем сами отрезки
        for (int i = 0; i < n; i++) {
            //читаем начало и конец каждого отрезка
            segments[i] = new Segment(scanner.nextInt(), scanner.nextInt());
        }
        //читаем точки
        for (int i = 0; i < m; i++) {
            points[i] = scanner.nextInt();
        }
        //тут реализуйте логику задачи с применением быстрой сортировки
        //в классе отрезка Segment реализуйте нужный для этой задачи компаратор

        //сортируем отрезки
        java.util.Arrays.sort(segments);

        //сортируем отрезки по концу
        Segment[] segmentsByEnd = segments.clone();
        java.util.Arrays.sort(segmentsByEnd, (s1, s2) -> Integer.compare(s1.stop, s2.stop));

        //расчёт
        for (int i = 0; i < m; i++) {
            int x = points[i];
            int started = upperBoundStart(segments, x); //сколько отрезков началось до х
            int ended = lowerBoundEnd(segmentsByEnd, x); //сколько отрезков закончилось до конца
            result[i] = started - ended; //разность между значениями
        }
        //!!!!!!!!!!!!!!!!!!!!!!!!!     КОНЕЦ ЗАДАЧИ     !!!!!!!!!!!!!!!!!!!!!!!!!
        return result;
    }

    //сколько отрезков началось до х
    private int upperBoundStart(Segment[] segments, int x) {
        int left = 0;
        int right = segments.length;
        while (left < right) {
            int mid = (left + right) / 2;
            if (segments[mid].start <= x) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }

    //сколько отрезков закончилось до конца х
    private int lowerBoundEnd(Segment[] segments, int x) {
        int left = 0;
        int right = segments.length;
        while (left < right) {
            int mid = (left + right) / 2;
            if (segments[mid].stop < x) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }

    //отрезок
    private class Segment implements Comparable<Segment> {
        int start;
        int stop;

        Segment(int start, int stop) {
            //тут вообще-то лучше доделать конструктор на случай если
            //концы отрезков придут в обратном порядке
            if (start > stop) {
                this.start = stop;
                this.stop = start;
            } else {
            this.start = start;
            this.stop = stop;
        }
        }

        @Override
            public int compareTo(Segment o) {
                //сортировка по началу, если начала равны — по концу
                if (this.start != o.start) {
                    return Integer.compare(this.start, o.start);
                }
                return Integer.compare(this.stop, o.stop);
            }
        }
    }
