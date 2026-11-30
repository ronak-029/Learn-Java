//public class overloding_this {
//    public static void main(String[] args) {
//
//
//        Student s5 = new Student();
//        Student s1 = new Student("Kartik",0);
//        Student s2 = new Student("Suraj", 22);
//        Student s3 = new Student("Mohan", 23 , 103);
//        Student s4 = new Student("Ronak", 21 , 104 , "Daviet Collage");

//        System.out.println(s5.name + " , " + s5.age + " , " + s5.rollNo + " , " + s5.collage);
//        System.out.println(s1.name + " , " + s1.age + " , " + s1.rollNo + " , " + s1.collage);
//        System.out.println(s2.name + " , " + s2.age + " , " + s2.rollNo + " , " + s2.collage);
//        System.out.println(s3.name + " , " + s3.age + " , " + s3.rollNo + " , " + s3.collage);
//        System.out.println(s4.name + " , " + s4.age + " , " + s4.rollNo + " , " + s4.collage);


//        Student s6 = new Student();
//        s6.marks();
//    }
//}

//class Student{
//    String name;
//    int age;
//    int rollNo ;
//    String collage ;

//    using this in Java and create chaning

//    Student() {
//        this("Ronak" , 0);
//        System.out.println("one");
//    }
//    Student(String name , int age ){
//        this(name,age , 0);
//        System.out.println("Two");
//    }
//
//    Student(String name , int age , int rollNo){
//        this(name,age , rollNo , "Nothing");
//        System.out.println("Three");
//    }
//
//    Student(String name , int age , int rollNo , String collage){
//        this.name = name;
//        this.age = age;
//        this.rollNo = rollNo;
//        this.collage = collage;
//        System.out.println("Four");
//    }
//
//    void marks(){
//        System.out.println("This is my marks :- " + name);
//    }
//
//
//}
