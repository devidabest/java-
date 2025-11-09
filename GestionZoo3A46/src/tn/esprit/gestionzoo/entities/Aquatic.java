package tn.esprit.gestionzoo.entities;

public abstract class Aquatic extends Animal{
    protected String habitat;

    public String getHabitat() {
        return habitat;
    }

    public void setHabitat(String habitat) {
        this.habitat = habitat;
    }

    public Aquatic(){

    }
    public Aquatic(String family,String name,int age,boolean isMammal,String habitat){
        super(name, family, age, isMammal);
        this.habitat=habitat;
    }
    @Override
    public String toString(){
      return   super.toString()+"Habitat : "+habitat;
    }
    public abstract void swim();

    public boolean equals(Object obj){
        if(this == obj){
            return true;
        }
        if(obj==null){
            return false;
        }
        if(obj instanceof Aquatic){
           Aquatic a = (Aquatic)obj;
           if(this.name.equals(a.name) && this.age==a.age &&
           this.habitat.equals(a.habitat)){
               return true;
           }
        }
     return false;
    }
}
