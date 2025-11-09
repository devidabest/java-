package tn.esprit.gestionzoo.main;

import tn.esprit.gestionzoo.entities.*;
import tn.esprit.gestionzoo.exceptions.ZooFullException;
import tn.esprit.gestionzoo.exceptions.InvalidAgeException;

public class ZooManagement {
    public static void main(String[] args) {

        // 🏰 Create a Zoo with reduced capacity (3 cages)
        Zoo myZoo = new Zoo("Parc", "Tunis") {
            { // anonymous initializer to reduce cages for testing
                NB_Cages = 3; // set capacity to 3 for Prosit 7 test
            }
        };

        // 🐾 Create some animals
        Animal a1 = new Animal("Felidae", "Simba", 5, true);   // valid
        Animal a2 = new Animal("Canidae", "Mimi", -2, true);   // invalid age
        Animal a3 = new Animal("Feline", "Chat", 3, true);     // valid
        Animal a4 = new Animal("Felidae", "Tigre", 2, true);   // will trigger ZooFullException if capacity exceeded

        // ✅ Attempt to add animals using try/catch/finally
        try {
            myZoo.addAnimal(a1);
            myZoo.addAnimal(a2); // triggers InvalidAgeException
            myZoo.addAnimal(a3);
            myZoo.addAnimal(a4); // triggers ZooFullException
        } catch (InvalidAgeException e) {
            System.out.println("❌ Erreur d’âge : " + e.getMessage());
        } catch (ZooFullException e) {
            System.out.println("⚠️ Le zoo est plein : " + e.getMessage());
        } finally {
System.out.println("🐾 Nombre total d’animaux dans le zoo : " + myZoo.getNbAnimal());
        }

        System.out.println("\n--- Tentative d'ajouts individuels ---");

        // Another approach: handle each add separately so one failure doesn't stop the next
        Animal[] animalsToAdd = {a1, a2, a3, a4};
        for (Animal animal : animalsToAdd) {
            try {
                myZoo.addAnimal(animal);
            } catch (InvalidAgeException e) {
                System.out.println("❌ Erreur d’âge pour " + animal.getName() + " : " + e.getMessage());
            } catch (ZooFullException e) {
                System.out.println("⚠️ Zoo plein lors de l'ajout de " + animal.getName() + " : " + e.getMessage());
            } finally {
                System.out.println("Nombre total d’animaux après tentative : " + myZoo.nbAnimal);
            }
        }

        // 🦁 Display the zoo animals
        System.out.println("\n--- Animaux présents dans le zoo ---");
        myZoo.displayZoo();
    }
}
