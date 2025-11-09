package tn.esprit.gestionzoo.entities;

public class Terrestrial extends Animal{
    protected int nbLegs;
    public Terrestrial(){}
    public Terrestrial(String family,String name,int age,boolean isMammal,int nbLegs){
        super(name, family, age, isMammal);
        this.nbLegs=nbLegs;
    }
    @Override
    public String toString(){
        return   super.toString()+"nombre legs : "+nbLegs;
    }
}
