package atividades;
import java.util.Scanner;
public class Atividade10 {
	public static void main(String[] args) {
	Scanner sc =new Scanner(System.in);
	double valor;
	System.out.println("digite o valor da conta");
	valor= sc.nextDouble();
	System.out.println("a valor da gorjeta será: "+ valor*0.1);
	sc.close();}}