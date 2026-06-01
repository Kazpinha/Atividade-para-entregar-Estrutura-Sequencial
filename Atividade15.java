package atividades;
import java.util.Scanner;
public class Atividade15 {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	double total,candidato1,candidato2;
	double porcentagem1,porcentagem2,nulos;
	System.out.println("Qual a quantidade de votos?");
	total = sc.nextInt();
	System.out.println("qual a quantidade de voto do primeiro candidato?");
	candidato1=sc.nextInt();
	System.out.println("qual a quantidade de votos do segundo candidato?");
	candidato2=sc.nextInt();
	nulos=total-(candidato1+candidato2);
	porcentagem1=(candidato1*100)/total;
	porcentagem2=(candidato2*100)/total;
	nulos =(nulos*100)/total;
	System.out.println("a pocentagem de votos do primeiro candidato é: "+porcentagem1+'%');
	System.out.println("a pocentagem de votos do segundo candidato é: "+porcentagem2+'%');
	System.out.println("a quantidade de votos nulos é: "+nulos+'%');
	
	sc.close();}}