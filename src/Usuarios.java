import javax.xml.namespace.QName;

public class Usuarios{
private String name;
private int idade;

            public Usuarios (String name, int idade) {
                this.name = name;
                this.idade = idade;
            }
    public String usuariocadxastrado(){
    return("Nome: " +name+ "idade: " +idade);}

    public String getName() {
        return name;
    }

    public int getIdade() {
        return idade;
    }
}
