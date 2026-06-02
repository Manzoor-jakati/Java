// package src.JAVAPgms;
public class VarTypes {
    int rollNum;
    String name;
    char gen;
    float per;

    static String dept = "CS";

    void display() {
        System.out.println("Rollnum :" + rollNum);
        System.out.println("Name :" + name);
        System.out.println("Gender :" + gen);
        System.out.println("percentage  :" + per);
    }

    public static void main(String[] args) {
        VarTypes m1 = new VarTypes();
        VarTypes m2 = new VarTypes();
        int age = 18;

        m1.rollNum = 10;
        m1.name = "Manzoor";
        m1.gen = 'M';
        m1.per = 100f;
        m1.display();

        m2.rollNum = 11;
        m2.name = "STORY DEKH";
        m2.gen = 'F';
        m2.per = 1000f;
        m2.display();

        // local instance
        System.out.println("Age :" + age);

        // Static
        System.out.println("Dept :" + dept);
    }
}
