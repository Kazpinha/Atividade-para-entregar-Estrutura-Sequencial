package atividades;
import java.util.Scanner;
public class Atividade5 {
	public static void main(String[] args) {
	Scanner sc =new Scanner(System.in);
	double celcius,fah;
	System.out.println("qual a temperatura em celcius?");
	celcius= sc.nextDouble();
	fah=(celcius*1.8)+32;
	System.out.println("a sua temperatura em fahrenheit é: "+ fah);
	sc.close();}}