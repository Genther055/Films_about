
package com.company;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

   public static void main(String[] args) {

       ArrayList <Film> filmArr = new ArrayList<>();
       filmArr.add(new Film("Титанік", 1997, 2.18, " Джеймс Кэмерон", true, 5));
       //2 елемент списку
       filmArr.add(new Film("Амадей", 1984, 1.40, "Мілош Форман", true, 4));
       //3 елемент списку
       filmArr.add(new Film("Володар кілець", 2001, 1.58, "Пітер Джексон", true, 5));
       printArr(filmArr);

       Scanner sc = new Scanner(System.in);
       System.out.print("Введіть індекс масиву для виводу в консоль: ");
       showElement(filmArr, sc.nextInt());
       System.out.print("Введіть індекс масиву на яку позицію добавити елемент: ");
       addElement(filmArr, sc.nextInt());
       showElement(filmArr, 0);

       System.out.println("Масив до сортування: ");
       printArr(filmArr);
       sortArr(filmArr);
       System.out.println("Масив після сортування: ");
       printArr(filmArr);
   }

   private static void printArr(ArrayList<Film> filmArr) {
       for (int i = 0; i < filmArr.size(); i++) {
           filmArr.get(i).print();
       }
   }


   public static void showElement(ArrayList<Film> filmArray, int userChoice) {
       if (userChoice > filmArray.size()) {
           System.out.println("Некоректний ввід!!!");
           return;
       }
       filmArray.get(userChoice).print();
   }

   public static void addElement(ArrayList<Film> filmArray, int userChoice) {
//
   }

   public static void sortArr(ArrayList<Film> filmArray) {

       for (int i = 1; i < filmArray.size() - 1; i++) {
           for (int j = 0; j < filmArray.size() - i - 1; j++) {
               if (filmArray.get(j).getTime() > filmArray.get(j + 1).getTime()) {
                   Film buff = filmArray.get(j);
                   filmArray.set(j, filmArray.get(j + 1));
                   filmArray.set(j + 1, buff);
               }
           }
       }
   }
}

