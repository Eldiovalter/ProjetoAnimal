package dao;

import model.Animal;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class AnimalDAO {
    private final File file;

    public AnimalDAO(String path) {
        this.file = new File(path);
    }

    // Carrega todos os animais do ficheiro. Se não existir, retorna lista vazia.
    public List<Animal> carregarTodos() {
        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            Object obj = ois.readObject();
            if (obj instanceof List) {
                @SuppressWarnings("unchecked")
                List<Animal> lista = (List<Animal>) obj;
                return lista;
            } else {
                return new ArrayList<>();
            }
        } catch (EOFException eof) {
            return new ArrayList<>();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    // Persiste a lista completa no ficheiro (sobrescreve)
    public void salvarTodos(List<Animal> animais) throws IOException {
        // Garante diretório pai existe
        File parent = file.getParentFile();
        if (parent != null && !parent.exists()) {
            parent.mkdirs();
        }

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
            oos.writeObject(animais);
        }
    }

    // Adiciona um único animal (carrega->adiciona->salva)
    public void adicionar(Animal a) throws IOException {
        List<Animal> lista = carregarTodos();
        lista.add(a);
        salvarTodos(lista);
    }
}