package Opps;

public class Persondemo
{
    public static void main(String[] args)
    {
        int i=10;
        Human h1=new Human();
        h1.age=24;
        h1.name="Abhi hello how are  you";
h1.country="India";
 Human h2=new Human();
 h2.age=30;
 h2.name="Akanksha";
 h2.country="";
        System.out.println(h1.country);
    }
}

class Human{
    String name="";
    int age;
String country="";

    void speak(String content){
        System.out.println(name + ": " + content ) ;
    }


}
