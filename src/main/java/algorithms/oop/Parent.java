package algorithms.oop;

public class Parent {

    public String action(String word){

        return word;
    }

    public String action(String word,int num){

        return word;
    }

    public void action(){

    }

    //widding
    Parent p = new Parent();

    //narrowing
    Parent p1 = p;
}
