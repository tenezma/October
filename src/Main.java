public class Main {
    public static void main(String[] args) {
        //1
        byte age = 44;
        if (age >= 18) {
            System.out.println("Если человек " + age + " лет, то он совершеннолетний");
        } else {
            System.out.println("Если человек " + age + " лет, то он не достиг совершеннолетия, нужно немного подождать");
        }
        //2
        byte temperature = 1;
        if (temperature >= 5) {
            System.out.println("На улице " + temperature + " градусов, можно идти без шапки");
        } else {
            System.out.println("На улице " + temperature + " градусов, нужно надеть шапку");
        }
        //3
        short speed = 55;
        if (speed > 60) {
            System.out.println("Если скорость равна " + speed + " км/ч, то придется выплатить штраф");
        } else {
            System.out.println("Если скорость равна " + speed + " км/ч, то можно ездить спокойно");
        }
        //4
        age = 17;
        if (age > 2 && age <= 6) {
            System.out.println("Если возраст человека равен " + age + ", то ему нужно ходить в десткий сад");
        }
        if (age > 6 && age <= 17) {
            System.out.println("Если возраст человека равен " + age + ", то ему нужно ходить в школу");
        }
        if (age >= 18 && age <= 24) {
            System.out.println("Если возраст человека равен " + age + ", то ему место в университете");
        }
        if (age > 24) {
            System.out.println("Если возраст человека равен " + age + ", то ему пора ходить на работу");
        }
        //5
        age = 15;
        if (age <= 5) {
            System.out.println("Если возраст ребенка равен " + age + " лет, то ему нельзя кататься на аттракционе");
        }
        boolean youCanGo = age > 5;
        boolean needAdult = age < 14;
        if (youCanGo && needAdult) {
            System.out.println("Если возраст ребенка равен " + age + " лет, то ему можно кататься на аттракционе в сопровождении взрослых");
        }
        if (youCanGo && !needAdult) {
            System.out.println("Если возраст ребенка равен " + age + " лет, то ему можно кататься на аттракционе без сопровождения взрослых");
        }
        //6
        byte amountPassengers = 120;
        byte wagonCapacity = 102;
        byte sitPlace = 60;
        byte standPlace = 62;
        if (amountPassengers < sitPlace) {
            System.out.println("В вагоне есть сидячие места");
        }
        if (amountPassengers > sitPlace && amountPassengers < wagonCapacity) {
            System.out.println("В вагоне есть стоячие места");
        }
        else if (amountPassengers>wagonCapacity) {
            System.out.println("в вагоне нет мест");
        }

        //7
        int one = 12;
        int two = 46;
        int three = 16;
        if (one > two && one > three) {
            System.out.println("one is the largest number");
        }
        if (two > one && two > three) {
            System.out.println("two is the largest number");
        }
        if (three > one && three > two) {
            System.out.println("three is the largest number");
        }
    }
}



