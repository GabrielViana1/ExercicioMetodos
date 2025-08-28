/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package funcionario;

/**
 *
 * @author Gabriel Viana
 */
public class TestaFuncionario {
    public static void main(String[] args) {
        Funcionario f1 = new Funcionario("Carlos", 2500.00);
        Funcionario f2 = new Funcionario("Maria", 3200.00);
        System.out.println("Dados antes do aumento:");
        f1.consultarDados();
        f2.consultarDados();
        f1.aumentarSalario(10); 
        f2.aumentarSalario(5);  
        System.out.println("\nDados após o aumento:");
        f1.consultarDados();
        f2.consultarDados();
    }
}
