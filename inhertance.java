public class inhertance {
    public static void main(String[] args) {
            Bca b1 = new Bca("Ronak Kumar" , 20 , "Bav Collage");
            b1.run();
            b1.bcaRun();
            Student s1 = new Student("Ronak" , 20 );
            s1.run();
    }
}

class Student {
    String name ;
    int age;


    Student(String name, int age){
        this.name = name;
        this.age = age;
    }


    void run(){
        System.out.println(name + " , " + age);
    }
}

class Bca extends Student{
    String collage ;


    Bca(String name , int age , String collage){
        super(name,age);
        this.collage = collage;
    }

    void bcaRun(){
        System.out.println(name + " , " + age + " , " + collage);
    }
}