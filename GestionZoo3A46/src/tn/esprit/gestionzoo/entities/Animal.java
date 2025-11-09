package tn.esprit.gestionzoo.entities;

public class Animal {
   protected String name,family;
    protected int age;
    protected boolean isMammal;
public Animal(){}
    public Animal(String name,String family,int age,boolean isMammal ){
        this.name=name;
        this.family=family;
        if(age>0){
            this.age=age;
        }

        this.isMammal=isMammal;
    }
    @Override
    public String toString(){
    return " Animal : [ Name"+name+"\n Family :"+family+"" +
            "\n Age : "+age+"]";
    }
    public String getName(){
    return name;
    }
    public void setName(String name){
    if(name.length()>0){
        this.name=name;
    }else {
        System.out.println("le nom ne doit pas etre vide");
    }
    }
    public String getFamily(){
    return family;
    }
    public void setFamily(String family){
        this.family=family;
    }
    public int getAge(){
    return age;
    }
    public void setAge(int age){
    if(age>=0){
        this.age=age;
    }

    }
    public boolean isMammal(){
        return isMammal;
    }

}
