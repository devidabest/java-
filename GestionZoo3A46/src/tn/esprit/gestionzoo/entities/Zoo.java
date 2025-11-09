package tn.esprit.gestionzoo.entities;

import tn.esprit.gestionzoo.exceptions.InvalidAgeException;
import tn.esprit.gestionzoo.exceptions.ZooFullException;

public class Zoo {
    Animal[] animals;
   public Aquatic[] aquaticAnimals;
    public int nbAnimalAquatic;
    public static final int NB_CAGE_AQUATIC=10;
    String name,city;
    public static int NB_Cages = 25;
public int nbAnimal;
    static int nbTotalAnimal;
    public Zoo(){
        animals = new Animal[this.NB_Cages];
    }
    public Zoo(String name,String city){
        this.name=name;
        this.city=city;

        animals = new Animal[this.NB_Cages];
        aquaticAnimals = new Aquatic[NB_CAGE_AQUATIC];
    }
    public void displayZoo(){
        System.out.println("Name : "+this.name);
        System.out.println("City : "+this.city);
        System.out.println("Nombre des cages : "+this.NB_Cages);
        for(int i=0;i<nbAnimal;i++){
            System.out.println(animals[i]);
        }
    }
    @Override
    public String toString(){
        return "tn.esprit.gestionzoo.entities.Zoo [ :"+"Name : "+name+"\n"
                +"City : "+city+"\n"+
                "Nombre des Cages : "+NB_Cages;
    }
    public void  addAnimal(Animal animal)throws ZooFullException , InvalidAgeException
    
    {
        if (nbAnimal>=NB_Cages) throw new ZooFullException("Le zoo est plein");
        
        
        if (animal.getAge()<0)
         throw new InvalidAgeException("L'animal doit avoir un age positif");
        
        if(searchAnimal(animal)!=-1){
            System.out.println("animal existe ");
        }else{
            animals[nbAnimal] = animal;
            nbAnimal++;
            nbTotalAnimal++;
            System.out.println(animal.getName() + " ajouté au zoo !");
        }
        
    }



public int getNbAnimal() {
    return nbAnimal;
}


    public int searchAnimal(Animal animal){
        for(int i=0;i<nbAnimal;i++){
            if(animals[i].getName() == animal.getName()){
                return i;
            }
        }
        return -1;
    }
    public boolean removeAnimal(Animal animal){
        int indice = searchAnimal(animal);
        if(indice==-1){
            return false;
        }
        for(int i=indice;i<nbAnimal-1;i++){
            animals[i]=animals[i+1];
        }
        animals[nbAnimal-1]=null;
        nbAnimal--;
        nbTotalAnimal--;
        return true;
    }
    public boolean isZooFull(){
        return this.nbAnimal==NB_Cages;
    }
    public  Zoo comparerZoo(Zoo z){
        if(this.nbAnimal>z.nbAnimal){
            return this;
        } else if (this.nbAnimal<z.nbAnimal) {
            return z;
        }else {
            return null;
        }
    }
    public static Zoo comparerZoo(Zoo z,Zoo z2){
        if(z2.nbAnimal>z.nbAnimal){
            return z2;
        } else if (z2.nbAnimal<z.nbAnimal) {
            return z;
        }else {
            return null;
        }
    }
    public void addAquaticAnimal(Aquatic aquatic){
        if(nbAnimalAquatic<NB_CAGE_AQUATIC){
            aquaticAnimals[nbAnimalAquatic]=aquatic;
            nbAnimalAquatic++;
        }
    }
    public float maxPenguinSwimmingDeth(){
        float max =0;
        for(int i=0;i<nbAnimalAquatic;i++){
            //if(aquaticAnimals[i] instanceof Penguin){
            if(aquaticAnimals[i].getClass()== Penguin.class){
                if(((Penguin) aquaticAnimals[i]).getSwimmingDepth()>max){
                    max=((Penguin) aquaticAnimals[i]).getSwimmingDepth();
                }
            }

        }
        return max;
    }
    public void displayNumberOfAquaticByType(){
        int nbDol=0;
        int nbPeng=0;
        for(int i=0;i<nbAnimalAquatic;i++){
            if(aquaticAnimals[i] instanceof Penguin){
                nbPeng++;

            } else {
                nbDol++;
            }
        }
        System.out.println("Dolphin : "+nbDol);
        System.out.println("Penguin : "+nbPeng);
    }

}
