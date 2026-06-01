package atividades;
import java.util.Scanner;
public class Atividade2 {
	public static void main(String[] args) {
	Scanner sc =new Scanner(System.in);
	int nascimento, atual;
	System.out.println("Digite o seu ano de nascimento:");
	nascimento= sc.nextInt();
	System.out.println("digite o ano atual");
	atual= sc.nextInt();
	System.out.println("a sua idade esse ano é: "+ (atual-nascimento));
	System.out.println("a sua idade em 2050 será: "+ (2050-nascimento));
	sc.close();}}