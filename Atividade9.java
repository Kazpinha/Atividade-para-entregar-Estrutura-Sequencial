package atividades;
import java.util.Scanner;
public class Atividade9 {
	public static void main(String[] args) {
	Scanner sc =new Scanner(System.in);
	double num;
	System.out.println("digite um número positivo para calcular");
	num = sc.nextDouble();
	System.out.println("o número ao quadrado fica: "+ num*num);
	System.out.println("o numero ao cubo fica: "+num*num*num);
	double raiz =Math.sqrt(num);
	System.out.println("a raiz quadrada do número é "+raiz);
	raiz =Math.cbrt(num);
	System.out.println("a raix cubica do numero é "+raiz);
	sc.close();}}