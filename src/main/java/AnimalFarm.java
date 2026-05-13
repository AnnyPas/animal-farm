import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class AnimalFarm {
    private ArrayList<String> farmAnimals;

    public AnimalFarm(ArrayList<String> farmAnimals) {
        this.farmAnimals = farmAnimals;
    }

    public HashMap<Animal, Integer> countedAnimals() {
        HashMap<Animal, Integer> animalCount = new HashMap<>();

        for (String animalString : farmAnimals) {
            String[] parts = animalString.split(" ");
            try {

                Animal animal = Animal.valueOf(parts[0]);

                if (!animalCount.containsKey(animal)) {
                    animalCount.put(animal, 1);
                } else {
                    animalCount.put(animal, animalCount.get(animal) + 1);
                }
            } catch (IllegalArgumentException exception) {
                System.out.println("Please correct string " + animalString + ". Incorrect input data.");
            }
        }

        return animalCount;
    }

    public HashSet<String> uniqueNames() {
        HashSet<String> uniqueNames = new HashSet<>();

        for (String animalString : farmAnimals) {
            String[] parts = animalString.split(" ");

            if (parts.length < 2) {
                System.out.println("Please correct string " + animalString + ". Incorrect input data.");
            } else {
                uniqueNames.add(parts[1]);
            }
        }

        return uniqueNames;
    }

    public void addAnimal(Animal animal, String name) {
        farmAnimals.add(animal + " " + name);
    }

    public void addAnimal(Animal animal) {
        farmAnimals.add(animal + " N");
    }

    public void addAnimal(String name) {
        farmAnimals.add(Animal.NOT_DEFINED + " " + name);
    }
    @Override
    public String toString() {
        return String.join("\n", farmAnimals);
    }
}
