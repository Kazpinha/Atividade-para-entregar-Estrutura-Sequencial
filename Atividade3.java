package atividades;
import java.util.Scanner;
public class Atividade3 {
	public static void main(String[] args) {
	Scanner sc =new Scanner(System.in);
	double dolar,quantidade;
	System.out.println("qual a cotação do dolar atual?");
	dolar= sc.nextDouble();
	System.out.println("quantos dolares você tem?");
	quantidade= sc.nextDouble();
	System.out.println("o valor em reais é equivalente a: "+(dolar*quantidade));
	
	
	sc.close();}}