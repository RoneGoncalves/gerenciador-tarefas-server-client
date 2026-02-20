import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class GerenciadorTarefas {
    private List<Tarefa> tarefas = new ArrayList<>();

    public void adicionarTarefa(Tarefa tarefa) {
        tarefas.add(tarefa);
    }

    public boolean removerTarefa(int id) {
        return tarefas.removeIf(t -> t.getId() == id);
    }

    public boolean concluirTarefa(int id) {
        Optional<Tarefa> tarefa = tarefas.stream()
                .filter(t -> t.getId() == id)
                .findFirst();
        tarefa.ifPresent(t -> t.setConcluida(true));
        return tarefa.isPresent();
    }

    public List<Tarefa> listarTarefas() {
        return tarefas;
    }

    public List<Tarefa> listarTarefasPendentes() {
        return tarefas.stream()
                .filter(t -> !t.isConcluida())
                .collect(Collectors.toList());
    }

    public List<Tarefa> buscarPorTitulo(String titulo) {
        String termo = titulo.toLowerCase();

        return tarefas.stream()
                .filter(t -> t.getTitulo()
                        .toLowerCase()
                        .contains(termo))
                .collect(Collectors.toList());
    }
}