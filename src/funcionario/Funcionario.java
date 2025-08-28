/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package funcionario;

/**
 *
 * @author Gabriel Viana
 */
public class Funcionario {
    // Atributos
    private String nome;
    private double salario;

    public Funcionario(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
    }

    public void aumentarSalario(double percentual) {
        salario += salario * percentual / 100;
    }

    public void consultarDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Salário: R$" + salario);
    }
}

