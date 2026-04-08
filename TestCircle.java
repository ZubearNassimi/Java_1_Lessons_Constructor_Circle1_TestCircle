package Lessons.Constructor.Circle1;

public class TestCircle
{
    public static void main(String[]args)
    {
        Circle myCircle = new Circle();
        Circle yourCircle = new Circle(5);
        System.out.println("Radius = "+ myCircle.getRadius());
        System.out.println("Radius = "+ yourCircle.getRadius());

        System.out.println(myCircle); //.toString object will be called
        System.out.println(yourCircle);
    }
}
//if your removed the constructor in Circle.java, line 5 will not work unless parameter 5 is removed.
//a constructor with one argument is needed for line 7 to work.
//if do not have any constructor and you remove the parameter in line 7, then the code will work.
//that is because the a default constructor is provided by the jdk.

//If a constructor with an argument is provided, then a default constructor is required.
//but if no constructors are provided then JDK with provide a default constructor
//In other words, JDK will not provide a default constructor if a constructor with an argument is already provided.
