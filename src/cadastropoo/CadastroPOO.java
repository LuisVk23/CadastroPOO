package cadastropoo;

import model.PessoaFisica;
import model.PessoaFisicaRepo;
import model.PessoaJuridica;
import model.PessoaJuridicaRepo;

public class CadastroPOO {

    public static void main(String[] args) {

        try {

            // ==========================
            // PESSOAS FÍSICAS
            // ==========================

            PessoaFisicaRepo repo1 = new PessoaFisicaRepo();

            repo1.inserir(
                    new PessoaFisica(
                            1,
                            "Joao Silva",
                            "11111111111",
                            25));

            repo1.inserir(
                    new PessoaFisica(
                            2,
                            "Maria Souza",
                            "22222222222",
                            30));

            repo1.persistir("pessoasFisicas.dat");

            PessoaFisicaRepo repo2 = new PessoaFisicaRepo();

            repo2.recuperar("pessoasFisicas.dat");

            System.out.println("=== PESSOAS FISICAS RECUPERADAS ===");

            for (PessoaFisica pf : repo2.obterTodos()) {
                pf.exibir();
                System.out.println("------------------");
            }

            // ==========================
            // PESSOAS JURÍDICAS
            // ==========================

            PessoaJuridicaRepo repo3 = new PessoaJuridicaRepo();

            repo3.inserir(
                    new PessoaJuridica(
                            1,
                            "Empresa Alpha",
                            "11111111000111"));

            repo3.inserir(
                    new PessoaJuridica(
                            2,
                            "Empresa Beta",
                            "22222222000122"));

            repo3.persistir("pessoasJuridicas.dat");

            PessoaJuridicaRepo repo4 = new PessoaJuridicaRepo();

            repo4.recuperar("pessoasJuridicas.dat");

            System.out.println("\n=== PESSOAS JURIDICAS RECUPERADAS ===");

            for (PessoaJuridica pj : repo4.obterTodos()) {
                pj.exibir();
                System.out.println("------------------");
            }

        } catch (Exception e) {

            System.out.println("Erro: " + e.getMessage());
            e.printStackTrace();

        }
    }
}