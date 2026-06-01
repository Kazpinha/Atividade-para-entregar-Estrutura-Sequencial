package atividades;
import java.util.Scanner;
public class Atividade14 {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int a,b,y,z;
	System.out.println("Digite um valor para a");
	a=sc.nextInt();
	System.out.println("Digite um valor para b");
	b=sc.nextInt();
	y=a;
	z=b;
	a=z;
	b=y;
	System.out.println("o valor de a agora é "+ a);
	System.out.println("o valor de b agora é "+ b);
sc.close();}}
	