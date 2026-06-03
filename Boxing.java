import java.util.Scanner;

public class Boxing {
    int a, b;

    Boxing(Integer m, Integer n) {
        a = m;
        b = n;
    }

    void Mathop() {
        int add, sub, mul;
        float div;
        add = a + b;
        sub = a - b;
        mul = a * b;
        div = (float) a / b;
        System.out.println("Addition :" + add);
        System.out.println("Substraction :" + sub);
        System.out.println("Multiplication :" + mul);
        System.out.println("Division :" + div);
    }

    public static void main(String[] args) {
        Scanner s1 = new Scanner(System.in);
        int m, n;

        System.out.println("Enter UR First element :");
        m = s1.nextInt();

        System.out.println("Enetr second element :");
        n = s1.nextInt();
        Integer a2 = m;
        Integer a3 = n;

        Boxing m1 = new Boxing(a2, a3);
        m1.Mathop();

    }
}