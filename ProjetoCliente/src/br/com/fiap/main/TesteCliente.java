package br.com.fiap.main;

import br.com.fiap.entities.Cliente;

public class TesteCliente {
    public static void main(String[] args) {
        // instanciar objetos
        Cliente objCliente = new Cliente();

        objCliente.setNome("Luara");
        objCliente.setCpf("222.222.222-22");
        objCliente.setIdade(19);
        objCliente.setAltura(1.68);

        System.out.println("Nome: " + objCliente.getNome() +
                           "\nCPF: " + objCliente.getCpf()+
                           "\nIdade: " + objCliente.getIdade() +
                            "\nAltura: " + objCliente.getAltura());
    }
}
