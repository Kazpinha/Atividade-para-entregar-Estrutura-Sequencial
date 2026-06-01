package atividades;
import java.util.Scanner;
public class Atividade13 {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	double altura,ideal;
	System.out.println("Digite sua altura");
	altura =sc.nextDouble();
	ideal=(62.1*altura)-44.7;
	System.out.println("o seu peso ideal é "+ ideal);
	sc.close();}}
