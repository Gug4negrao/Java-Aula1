package aula1.com;

public class Produto implements Tabela{

    private int Id; 

    public Produto(int Id) {
        this.Id = Id;
    }
    
    @Override
    public String getNome() {
        return "Produto";
    }

    @Override
    public String getCampo() {
        return "Id";
    }

    @Override
    public String getPlaceholder() {
        return "" + Id+ "";
    }
}
