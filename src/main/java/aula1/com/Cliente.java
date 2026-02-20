package aula1.com;

public class Cliente implements Tabela {

    private String Cpf; 

    public Cliente(String Cpf) {
        this.Cpf = Cpf;
    }
    
    @Override
    public String getNome() {
        return "Cliente";
    }

    @Override
    public String getCampo() {
        return "Cpf";
    }

    @Override
    public String getPlaceholder() {
        return "'" + Cpf + "'"; 
    }
}
