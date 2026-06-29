package org.core.curso.figura;

public class Sombrilla extends Mueblejardin implements IDibujable{
	private int altura;

	public Sombrilla(String color, int altura) {
		super(color);
		this.altura = altura;
	}

	public int getAltura() {
		return altura;
	}

	public void setAltura(int altura) {
		this.altura = altura;
	}

	@Override
	public String toString() {
		return "Sombrilla [getAltura()=" + getAltura() + ", getColor()=" + getColor() + "]";
	}

	@Override
	public void dibujar() {
		System.out.println("he dibujado la sombrilla de largo"
		+ this.getAltura());
		
	}
	
	

}
