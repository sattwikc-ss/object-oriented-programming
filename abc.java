import java.util.*;
abstract class subject{
    subject(){
        System.out.println("learning sub");
    }
    abstract void syllabus();
    void learn(){
        System.out.println("learning");
    }
}
class IT extends subject{
    void syllabus(){
        System.out.println("c,c++,java");
    }
}
class abc{
    public static void main(String[] args) {
        subject a = new IT();
        a.syllabus();
        a.learn();
    }
}