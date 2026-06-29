package org.core.curso.figura;

public class Circulo extends Figura implements IDibujable{
	private final double PI = 3.1415;
	private int radio;

	@Override
	public double getaArea() {
		return (this.PI * this.getRadio() * this.getRadio());
	}

	public Circulo(int radio) {
		super();
		this.radio = radio;
	}

	public int getRadio() {
		return radio;
	}

	public void setRadio(int radio) {
		this.radio = radio;
	}

	@Override
	public String toString() {
		return "Circulo [getaArea()=" + getaArea() + ", getRadio()=" + getRadio() + "]";
	}

	@Override
	public void dibujar() {
		System.out.println ("he dibujado el circulo de lado" + this.getRadio());
	}			
	}

