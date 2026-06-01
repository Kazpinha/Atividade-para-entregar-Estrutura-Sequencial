package atividades;
import java.util.Scanner;
public class Atividade4 {
	public static void main(String[] args) {
	Scanner sc =new Scanner(System.in);
	double maior,menor,area;
	System.out.println("qual o valor da sua diagonal maior?");
	maior= sc.nextDouble();
	System.out.println("qual o valor da sua diagonal menor?");
	menor=sc.nextDouble();
	area= (maior*menor)/2;
	System.out.println("o valor da sua area é: "+area);
	sc.close();}}