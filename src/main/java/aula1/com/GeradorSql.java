package aula1.com;

public class GeradorSql {

    public static String select(Tabela t){
        String select = "Select * from ";
        select += t.getNome() + " where ";
        select += t.getCampo() + " = ";
        select += t.getPlaceholder();
        return select;
    }
}
