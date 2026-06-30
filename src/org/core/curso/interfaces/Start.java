package org.core.curso.interfaces;

import java.util.ArrayList;
import java.util.Scanner;

import org.core.curso.abstracts.Employee;
import org.core.curso.abstracts.Person;
import org.core.curso.abstracts.Scholar;
import org.core.curso.abstracts.Student;
import org.core.curso.figura.Banco;
import org.core.curso.figura.Circulo;
import org.core.curso.figura.Cuadrado;
import org.core.curso.figura.Figura;
import org.core.curso.figura.Hamaca;
import org.core.curso.figura.IDibujable;
import org.core.curso.figura.IDibujableRotable;
import org.core.curso.figura.IRotable;
import org.core.curso.figura.Mueblejardin;
import org.core.curso.figura.Sombrilla;

public class Start {

	public static void main(String[] args) {
		
		System.out.println("Start Program");
		
		//test1();
		test2();
		
		
		System.out.println("End Program");

	}

	private static void test2() {
		
		Cuadrado cuadrado1 = new Cuadrado(4);
		System.out.println(cuadrado1.toString());
		Circulo circulo1 = new Circulo(5);
		System.out.println(circulo1.toString());
		//
		cuadrado1.rotar();
		cuadrado1.dibujar();
		circulo1.dibujar();
		//
		System.out.println("VER ARRAYLIST DE FIGURAS");
		ArrayList<Figura> arrayListFigura = new ArrayList<Figura>();
		arrayListFigura.add(cuadrado1);
		arrayListFigura.add(circulo1);
		for (Figura figura : arrayListFigura) {
			System.out.println(figura.toString());
		}
		//
		System.out.println("COLLECION DE MUEBLESJARDIN");
		Sombrilla sombrilla1 = new Sombrilla("BLANCO", 180);
		sombrilla1.dibujar();
		System.out.println(sombrilla1.toString());
		Banco banco1 = new Banco ("ROJO", 170);
		banco1.dibujar();
		Hamaca hamaca1 = new Hamaca ("Begie", "Cama de fakir");
		hamaca1.dibujar();
		hamaca1.rotar();
		banco1.rotar();
		System.out.println(banco1.toString());
		ArrayList<Mueblejardin> arrayListMuebleJardin = new ArrayList<Mueblejardin>();
		arrayListMuebleJardin.add(sombrilla1);
		arrayListMuebleJardin.add(banco1);
		arrayListMuebleJardin.add(hamaca1);
		for (Mueblejardin muebleJardin : arrayListMuebleJardin) {
			System.out.println(muebleJardin.toString());
		}
		//
		System.out.println("VER ARRAYLIST DE IDIBUJABLES");
		ArrayList<IDibujable> arrayListIDibujable = new ArrayList<IDibujable>();
		arrayListIDibujable.add(circulo1);
		arrayListIDibujable.add(cuadrado1);		
		arrayListIDibujable.add(sombrilla1);
		arrayListIDibujable.add(banco1);
		arrayListIDibujable.add(hamaca1);
		for(IDibujable idibujable : arrayListIDibujable) {
			System.out.println(idibujable.toString());
		}
		System.out.println("VER ARRAYLIST DE IRotables");
		ArrayList<IRotable> arrayListIRotables = new ArrayList<IRotable>();
		arrayListIRotables.add(banco1);
		arrayListIRotables.add(cuadrado1);
		arrayListIRotables.add(hamaca1);
		for(IRotable iRotable : arrayListIRotables) {
			System.out.println(iRotable.toString());
		}
		System.out.println("VER ARRAYLIST DE IDibujables-IRotables");
		ArrayList<IDibujableRotable> arrayListIDibujableRotable = new ArrayList<IDibujableRotable>();
		arrayListIDibujableRotable.add(hamaca1);
		for(IDibujableRotable IDibujableRotable : arrayListIDibujableRotable) {
			System.out.println(IDibujableRotable.toString());
		}
		//
		Hamaca hamaca = new Hamaca("Verde", "Seda");
		arrayListIDibujableRotable.add(hamaca);
		arrayListIDibujableRotable.add(new hamaca("Verde", "Seda"));
		arrayListIDibujableRotable.add(new hamaca("Verde", "Seda"));
		arrayListIDibujableRotable.add(new hamaca("rosa", "hormigon"));
		hamaca = new Hamaca("Azul", "Lino");
		arrayListIDibujableRotable.add(hamaca);
		hamaca = new Hamaca("Rosa", "Hormigon");
		hamaca = new Hamaca("Violeta", "Esparto");
		arrayListIDibujableRotable.add(hamaca);
		arrayListIDibujableRotable.add(hamaca);
		
		
		Scanner myScanner = new Scanner(System.in);
		myScanner.nextInt();
		myScanner.nextDouble();
	}
	private static void test1() {
		Employee employee1 = new Employee("Pepe", 23, 20000.50d);
		
		Person employee2 = new Employee("Ana", 24, 30000);
		Person studentT1 = new Student("Luis", 25, "Fisica");
		
		// int entero[] = new int[10];
		
		Person personArray[] = new Person[3];
		Person celeste = new Student("Celeste", 23, "Java");
		personArray[0] = celeste;
		Person miguel = new Student("Miguel", 24, "BBDD");
		personArray[1] = miguel;
		Person isaac = new Employee("Isaac", 25, 50000);
		personArray[2] = isaac;
		Person victor = new Scholar("Victor", 26, 25000, 200);
		personArray[3] = victor;
		
		Scholar jaime = new Scholar("Jaime", 27, 20000, 150);
		personArray[4] = jaime;
		
		Employee sebastian = new Scholar("Sebastian", 28, 29000, 300);
		personArray[5] = sebastian;
		for (Person person : personArray) {
			System.out.println(person.toString());
		}
		System.out.println("ELEMENTOS DEL personarraylist");
		ArrayList<Person> personArrayList = new ArrayList<Person>();
		personArrayList.add(celeste);
		personArrayList.add(miguel);
		personArrayList.add(isaac);
		personArrayList.add(victor);
		personArrayList.add(jaime);
		personArrayList.add(sebastian);
		
		for (Person person: personArrayList) {
			System.out.println(person.toString());
		}
		
		
		//Student StudentArray[] = new Person[3];
		
		/*
		 private stataic void menuCollection(){
		 int option = 0;
		 ArrayList<Hamaca> ArrayListHamaca = new ArrayList<Hamaca>();
		 do{
		 option = paintMenu(arrayListHamaca);
		 switch (option){
		 case 1:
		 NewHamaca(arrayListHamaca);
		 break;
		 case 2:
		 ShowCollection(arrayListHamaca);
		 break;
		 case 3:
		 findHamacabyColor(arrayListHamaca);
		 break;
		 case 4:
		 findnewHamacabyColorAndMaterial(arrayListHamaca);
		 break;
		 default:
		 System.out.println("Gracias por usar este programa. Adios");
		 break;
		 -- en minusucla no lo encuntra
		 } 
		 }while ((option >= 1) &&(option) <= 4));
		 hecho en clase 
		 private static int paintMenu(ArrayListarrayList<Hamaca> arrayListHamaca) {
		 System.out.println("\nMENU";)
		 System.out.println("----------------------")
		 System.out.println("1) Alta de hamacas");
		 System.out.println("2)Mostrar hamacas"
		 + ("(hay" + arrayListHamaca.size() > 0)
		 ?("(hay " + arrayList)
		 System.out.println
		 System.out.println("")
		 System.out.println("")
		 System.out.println("")
		 solo para los tipos simples ==
		 
		 private static void findHamacabycolorandmaterial(ArrayList<Hamaca> arrayListHamaca {
		 System.out.println("Introduce primero el color que quieres buscar: ")ç
		 String color = myScanner.next();
		 System.out.println("Y ahora introduce el material que quieres buscar;");
		 String material = myscarnner.next ();
		 do{
		 if((color.equalIgnorecase(arraylistHamaca.get(i).getcolor()))
		 && (material.equalsIgnoreCase(arrayLIstHamac.get(i).getTipoMaterial()))){
		 System:out:println(Encontrado en la psoicon "+ 1
		 		+ "la hamaca de color " +color
		 		+ "y material" +material);
		 		isInCollection = true;
		 		
		 1++;
		 }((!isinCollection) while  ((i < arrayListHamaca.size()));
if(!isincollection) {
System.out.println("no encontradala hamaca de color" + color + "y material " + material);
		 
		 
		 }while ((option >= 1) && (option <= 4));
	}
	private static void dataTest(ArrayList<Hamaca> arrayListHamaca){
	arrayListHamaca
		private static void findHamacabyColor(ArrayList<Hamaca> arrayListHamaca) {
			System.out:println("Introduce el color que quieres buscar: ")
			String color = myScanner.next();
			int colorCounter = 0;
			for (int i = 0; i < arrayListHamaca.size(); i++) {
				if (color.equalsIgnoreCase(arrayListHamaca.get(i).getColor())) {
					System.out.println("El elemento de indice" + i + "tiene color" + color);
				}
			}
		System.out.println("He econtrado" + colorCounter + "hamacas de color)
		}
		
}
*/