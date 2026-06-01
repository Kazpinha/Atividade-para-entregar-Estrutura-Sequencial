package atividades;
import java.util.Scanner;
public class Atividade11 {
	public static void main(String[] args) {
	Scanner sc =new Scanner(System.in);
	int num;
	System.out.println("digite um número inteiro");
	num=sc.nextInt();
	System.out.println("o antecessor do número é "+(num-1));
	System.out.println("o sucessor do número é "+(num+1));
	System.out.println("o dobro do número é "+(num*2));
	System.out.println("a metade do número é "+ (num/2));

	sc.close();}}
	