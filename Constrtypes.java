
public class Constrtypes {
    int a, b, c;

    Constrtypes() {
        a = 8;
        b = 5;
        c = 2;
    }

    Constrtypes(int m, int n, int p) {
        a = m;
        b = n;
        c = p;
    }

    void ExpEval() {
        int expr1, expr2;

        expr1 = a + b * c;
        expr2 = ++a;

        System.out.println("a+b*c = " + expr1);
        System.out.println("++a = " + expr2);
    }

    public static void main(String[] args) {
        Constrtypes t1 = new Constrtypes();
        Constrtypes t2 = new Constrtypes(2, 5, 5);

        System.out.println("Without expression :");
        t1.ExpEval();

        System.out.println("Without expression :");
        t2.ExpEval();

    }
}
