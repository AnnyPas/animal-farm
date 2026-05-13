import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        ArrayList<String> farmAnimals = new ArrayList<>();

        farmAnimals.add("DOG Жучка");
        farmAnimals.add("CAT Барсик");
        farmAnimals.add("DOG Шарик");
        farmAnimals.add("COW Бурёнка");
        farmAnimals.add("CAT Мурка");

        AnimalFarm animalFarm = new AnimalFarm(farmAnimals);

        System.out.println("Все животные на ферме:");
        System.out.println(animalFarm);

        System.out.println();

        System.out.println("Количество животных по видам:");
        System.out.println(animalFarm.countedAnimals());

        System.out.println();

        System.out.println("Уникальные имена животных:");
        System.out.println(animalFarm.uniqueNames());

        System.out.println();

        animalFarm.addAnimal(Animal.HORSE, "Буран");
        animalFarm.addAnimal(Animal.DOG);
        animalFarm.addAnimal("Пушок");

        System.out.println("После добавления новых животных:");
        System.out.println(animalFarm);
    }
}