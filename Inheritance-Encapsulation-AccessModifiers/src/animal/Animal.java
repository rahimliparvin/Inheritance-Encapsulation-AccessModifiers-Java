package animal;

public  class Animal {

    private String name;

    public Animal() {

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void animalEat(){
        System.out.println("animalEat");
    }

    public static void Print(){
        System.out.println("Animal Print");
    }

//    public Animal() {
//        super();
//        System.out.println("Animal constructor");
//    }
//
//    public Animal(String name){
//        System.out.println(name);
//    }
//    public String name;
//
//    public  void PrintName() {
//        System.out.println(this.name);
//    }

    //    private int age;
//
//    public Animal(String name, int age) {
//        this.name = name;
//        this.age = age;
//    }
//    //getter metodu
//    public String getName() {
//        return name;
//    }
    //setter
//    public void setName(String name) {
//        this.name = name;
//    }

//    public int getAge() {
//        return age;
//    }

//    public void setAge(int age) {
//        if(age < 0) {
//            age = 0;
//        }else{
//            this.age = age;
//        }
//    }
}
