package com.company;

public class Film {
   private String name; // назва фільму
   private int year; //рік випуску
   private double time; // час фільму
   private String director ; // режисер
   private boolean format ; //наявність 3Д
   private int ranked; // загальна оцінка фільму

   public String getName(){return this.name;}
   public int getYear(){return this.year;}
   public double getTime(){return this.time;}
   public String getDirector (){return this.director ;}
   public boolean getFormat(){return this.format;}
   public int getRanked(){return this.ranked;}

   public void setName(String name){
       this.name = name;
   }
   public void setYear(int  year) {
       this.year = year;
   }
   public void setTime(double time){
       this.time = time;
   }
   public void setDirector (String director ){
       this.director  = director ;
   }
   public void Format(boolean format){
       this.format = format;
   }
   public void  setRanked(int ranked){
       this.ranked = ranked;
   }
   protected Film(String name, int year, double time, String director , boolean format, int ranked){
       setName(name);
       setYear(year);
       setDirector (director );
       setTime(time);
       setFormat(format);
       setRanked(ranked);
   }

   private void setFormat(boolean format) {
   }


   public void print(){
       System.out.println("Назва фільму :   " + this.name);
       System.out.println("Рік випуску  :   " + this.year );
       System.out.println("Время фильма :   " + this.time + " годин");
       System.out.println("Режисер:         " + this.director );
       System.out.println("Наявність ЗД:    " + this.format);
       System.out.println("Загальна оцінка: " + this.ranked + "⭐️/" + "5" + "⭐️" + "\n");
   }
}
