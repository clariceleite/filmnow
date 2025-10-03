package filmnow;
import java.util.Objects;
/**
 * Representa um unico filme com nome, ano, local e se é favorito.
 */
public class Filme {
    private String nome;
    private String ano;
    private String local;
    private boolean hot;
    /**
     * Construtor que incializa o filme com nome, ano, local e se é favorito.
     * 
     * @param nome referencia ao nome do filme
     * @param ano referencia ao ano do filme
     * @param local referencia ao local do filme
     */
    public Filme(String nome, String ano, String local) {
        this.nome = nome;
        this.ano = ano;
        this.local = local;
        this.hot = false;
    }
    /**
     * Retorna o nome do filme.
     * 
     * @return nome string do filme
     */
    public String getNome() {
        return nome;
    }
    /**
     * Retorna o ano do filme.
     * 
     * @return ano string do filme
     */
    public String getAno() {
        return ano;
    }
    /**
     * Define se o filme é favorito.
     * 
     * @param hot boolean que indica se o filme é favorito
     */
    public void setHot(boolean hot) {
        this.hot = hot;
    }
    /**
     * Retorna um boolean do filme se ele é ou não favorito.
     * 
     * @return hot boolean que indica se o filme é favorito
     */
    public boolean getHot(){
        return hot;
    }
    /**
     * Retorna um numero inteiro que representa o hash do filme.
     * @return hashCode inteiro do filme
     */
    @Override
    public int hashCode() {
        return Objects.hashCode(nome);
    }
    /**
     * Compara dois filmes para verificar se são iguais.
     * @param o objeto a ser comparado
     * @return true se os filmes forem iguais, false caso contrário.
     */
    @Override
    public boolean equals(Object o) {
        if (o == null || !(o instanceof Filme)) {
            return false;
        }
        
        Filme novo = (Filme) o;
        return this.nome.equals(novo.nome) && this.ano.equals(novo.ano);
    }
    /**
     * Retorna uma representação em String do filme.
     * @return String formatada com o nome, ano e local do filme e com sinal se é favorito ou não.
     * @return pode retornar string formatada sem o ano, caso esteja vazio.
     */
    @Override
    public String toString() {
        String favorito = "";
        if (hot){
            favorito = "🔥 ";
        }
        if (ano.isEmpty()) {
            return favorito + nome + "\n" + local;
        }
        return  favorito + nome + ", " + ano +  "\n" + local;
    }
}
