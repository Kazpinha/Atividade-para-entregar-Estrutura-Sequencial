package atividades;
import java.util.Scanner;
public class Atividade7 {
	public static void main(String[] args) {
	Scanner sc =new Scanner(System.in);
	double minimo,salario,vezes;
	System.out.println("qual o valor de um salario minimo?");
	minimo=sc.nextDouble();
	System.out.println("qual o valor de salario do funcionario");
	salario=sc.nextDouble();
	vezes= salario/minimo;
	System.out.println("o salario do funcionario é "+ vezes+" do salario minimo");
	sc.close();}}
	