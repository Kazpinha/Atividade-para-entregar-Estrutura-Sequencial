package atividades;
import java.util.Scanner;
public class Atividade8 {
	public static void main(String[] args) {
	Scanner sc =new Scanner(System.in);
	int num;
	System.out.println("digite um número para ver a tabuada");
	num = sc.nextInt();
	for(int i =1; i<=10;i++) {
		System.out.println(num+ " X "+i+"= "+num*i);
	}
	System.out.println("fim da tabuada");
	sc.close();}}