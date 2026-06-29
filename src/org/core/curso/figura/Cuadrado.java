package org.core.curso.figura;

public class Cuadrado extends Figura implements IRotable, IDibujable{
	
	private int lado;

	@Override
	public double getaArea() {
		// TODO Auto-generated method stub
		return (this.getLado() * this.getLado());
	}

	public Cuadrado(int lado) {
		super();
		this.lado = lado;
	}

	public int getLado() {
		return lado;
	}

	public void setLado(int lado) {
		this.lado = lado;
	}

	@Override
	public String toString() {
		return "Cuadrado [getaArea()=" + getaArea() + ", getLado()=" + getLado() + "]";
	}

	@Override
	public void rotar() {
		System.out.println("he rotado el cuadrado!!!" + this.getLado());
		
	}

	@Override
	public void dibujar() {
		System.out.println("he dibujado el cuadrado de lado" + this.getLado());
		
	}
	
	
	

}
