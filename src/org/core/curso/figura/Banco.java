package org.core.curso.figura;

public class Banco extends Mueblejardin implements IDibujable, IRotable{
	private int largo;

	public Banco(String color, int largo) {
		super(color);
		this.largo = largo;
	}

	public int getLargo() {
		return largo;
	}

	public void setLargo(int largo) {
		this.largo = largo;
	}

	@Override
	public String toString() {
		return "Banco [getLargo()=" + getLargo() + ", getColor()=" + getColor() + "]";
	}

	@Override
	public void rotar() {
	System.out.println ("he rotado el banco de largo"
			+ this.getLargo());
}

	@Override
	public void dibujar() {
		System.out.println("he dibujado el banco de largo"
				+ this.getLargo());
		
		
	}
	
	
	

}
