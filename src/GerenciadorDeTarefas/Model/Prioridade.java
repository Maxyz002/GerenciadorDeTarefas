package GerenciadorDeTarefas.Model;

public enum Prioridade {
    BAIXA(1),
    MEDIA(2),
    ALTA(3);

    private final int opcao;

    Prioridade(int opcao) {
        this.opcao = opcao;
    }

    public int getOpcao(){
        return opcao;
    }
}
