package aula1.com;

public class Aula1 {

    public static void main(String[] args) {
        Cliente c = new Cliente("555306248-98");
        Produto p = new Produto(123);

        String s1 = GeradorSql.select(c);
        String s2 = GeradorSql.select(p);

        System.out.println(s1);
        System.out.println(s2);
    }
}
