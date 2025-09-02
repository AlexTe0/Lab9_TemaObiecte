package AnimalRescue;

public class Main {
    public static void main(String[] args) {
        Animal Cicerone = new Animal();
        System.out.println("The animal's name is: " +Cicerone.name);
        System.out.println("Cicerone is a: " +Cicerone.type);
        System.out.println("Cicerone is: " +Cicerone.breed + " type");
        System.out.println("Cicerone's is: " +Cicerone.age + " years old");
        System.out.println("Cicerone is: " +Cicerone.color);
        System.out.println("Cicerone is a: " +Cicerone.gender);
        System.out.println("Cicerone's health level is: " +Cicerone.healthLevel);
        System.out.println("Cicerone's hunger level is: " +Cicerone.hungerLevel);
        System.out.println("Cicerone's mood is: " +Cicerone.mood);
        System.out.println("Cicerone's favorite food is: " +Cicerone.favoriteFood);
        System.out.println("Cicerone's favorite activity is: " +Cicerone.favoriteActivity);
        System.out.println("Cicerone's weight is: " +Cicerone.weight + " kgs");
        System.out.println();
        Vet CiufleaSpataru = new Vet();
        System.out.println("The vet's name is: " +CiufleaSpataru.name);
        System.out.println("Ciuflea Spataru's specialization is: " +CiufleaSpataru.specialization);
        System.out.println();
        Adopter Maricica = new Adopter();
        System.out.println("The adopter's name is: " +Maricica.name);
        System.out.println("Maricica has " +Maricica.money + " lei");
        System.out.println();
        AnimalFood ChickenWings = new AnimalFood();
        System.out.println("The animal food is: " +ChickenWings.name);
        System.out.println("The Chicken Wings cost: " +ChickenWings.price + " per 200g");
        System.out.println("The Chicken Wings still left: " +ChickenWings.quantity + " kg");

        /* Cicerone.run();
        Cicerone.eat();
        Cicerone.speak();
        Cicerone.sleep(); */
    }
}
