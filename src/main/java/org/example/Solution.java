package org.example;


public class Solution {
    public static void main(String[] args) {
        //Проверить, является ли число чётным
        int number = 7;
        System.out.println("Число "+number+(number%2==0?" Четное":" Нечетное"));
        //Задача 2: Найти максимум из двух чисел
        int a = 15, b = 23;
        System.out.println(String.format("Максимум из чисел %d и %d это %d",a,b,Math.max(a,b)));
        //Задача 3: Оределить знак числа
        int number1 = -5;
        System.out.println("Число "+number1+(number1>0?" положительное":number1==0?" не имеет знака":" отрицательное"));
        //Задача 4: Вывести високосный год или нет
        int year = 2024;
        System.out.println("Год "+year+(year%4==0?" високосный":" невисокосный"));


        }
    }
