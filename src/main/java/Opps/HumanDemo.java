package Opps;

public class HumanDemo {
    public static void main(String[] args) {

        Human1 h1=new Human1();
        h1.age=20;
        h1.name="ABHISHEK";

        Human1 h2=new Human1();
        h2.age=25;
        h2.name="Akanksha";

        h1.speak("How are you");
        h1.run();
      //  h2.speak();
        h2.run();

    }
}

class Human1
{
    int age;
    String name;
    String addresss;

    void speak(String content)
    {
        System.out.println(content + ":");
      //  System.out.println(age);
    }
    void run()
    {
       // System.out.println(name);
      //  System.out.println(age);
    }
}
