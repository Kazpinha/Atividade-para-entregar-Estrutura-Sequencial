package atividades;
import java.util.Scanner;
public class Atividade6 {
	public static void main(String[] args) {
	Scanner sc =new Scanner(System.in);
	double a,b,c,delta,raiz,x1,x2;

	System.out.println("escolha o valor de a");
	a= sc.nextDouble();
	System.out.println("escolha o valor de b");
	b= sc.nextDouble();
	System.out.println("escolha o valor de c");
	c= sc.nextDouble();
	delta= b*b-4*a*c;
	raiz =Math.sqrt(delta);
	x1= (-b+raiz)/(2*a);
	x2= (-b-raiz)/(2*a);
	System.out.println("os valores para x1 e x2 são: "+ x1 +" e "+ x2);
	sc.close();}}