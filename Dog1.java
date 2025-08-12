class Dog{
    String name;
    String color;
    String breed;
    int age;

    void bark(){
        System.out.println("Dog is Barking");
    }
}

public class Dog1 {
    public static void main(String[] args) {
        Dog puppy = new Dog();
        puppy.name = "Tommy";
        puppy.color = "Brown";
        puppy.breed = "Labrador";
        puppy.age = 2;
        puppy.bark();
        System.out.println("Dog Name: " + puppy.name);
        System.out.println("Dog Color: " + puppy.color);
        System.out.println("Dog Breed: " + puppy.breed);
        System.out.println("Dog Age: " + puppy.age);
    }

}