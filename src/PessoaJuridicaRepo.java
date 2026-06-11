package model;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class PessoaJuridicaRepo {

    private ArrayList<PessoaJuridica> pessoas = new ArrayList<>();

    public void inserir(PessoaJuridica pj) {
        pessoas.add(pj);
    }

    public void alterar(PessoaJuridica pj) {

        for (int i = 0; i < pessoas.size(); i++) {

            if (pessoas.get(i).getId() == pj.getId()) {
                pessoas.set(i, pj);
                break;
            }
        }
    }

    public void excluir(int id) {

        for (int i = 0; i < pessoas.size(); i++) {

            if (pessoas.get(i).getId() == id) {
                pessoas.remove(i);
                break;
            }
        }
    }

    public PessoaJuridica obter(int id) {

        for (PessoaJuridica pj : pessoas) {

            if (pj.getId() == id) {
                return pj;
            }
        }

        return null;
    }

    public ArrayList<PessoaJuridica> obterTodos() {
        return pessoas;
    }

    public void persistir(String nomeArquivo) throws Exception {

        ObjectOutputStream out =
                new ObjectOutputStream(
                        new FileOutputStream(nomeArquivo));

        out.writeObject(pessoas);
        out.close();
    }

    @SuppressWarnings("unchecked")
    public void recuperar(String nomeArquivo) throws Exception {

        ObjectInputStream in =
                new ObjectInputStream(
                        new FileInputStream(nomeArquivo));

        pessoas = (ArrayList<PessoaJuridica>) in.readObject();

        in.close();
    }
}