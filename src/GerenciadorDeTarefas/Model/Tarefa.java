package GerenciadorDeTarefas.Model;

public class Tarefa {
    private int id;
    private String titulo;
    private String descricao;
    private Prioridade prioridade;
    private String status;

    public Tarefa(int id, String titulo, String descricao, Prioridade prioridade){
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.prioridade = prioridade;
        this.status = "Pendente";
    }

    public int getId(){
        return this.id;
    }
    public String getTitulo(){
        return this.titulo;
    }
    public void setTitulo(String titulo){
        this.titulo = titulo;
    }
    public String getDescricao(){
        return this.descricao;
    }
    public void setDescricao(String descricao){
        this.descricao = descricao;
    }
    public Prioridade getPrioridade(){
        return this.prioridade;
    }
    public void setPrioridade(Prioridade prioridade){
        this.prioridade = prioridade;
    }
    public String getStatus(){
        return this.status;
    }
    public void setStatus(String status){
        this.status = status;
    }
}
