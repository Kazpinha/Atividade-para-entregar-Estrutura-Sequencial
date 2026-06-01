package atividades;
import java.util.Scanner;
public class Atividade12 {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	double altura,ideal;
	System.out.println("Digite sua altura");
	altura =sc.nextDouble();
	ideal=(72.7*altura)-58;
	System.out.println("o seu peso ideal é "+ ideal);
	sc.close();}}
