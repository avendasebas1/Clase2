package org.core.curso.figura;

public class Hamaca extends Mueblejardin implements IDibujable, IRotable{
	private String tipoMaterial;

	public Hamaca(String color, String tipoMaterial) {
		super(color);
		this.tipoMaterial = tipoMaterial;
	}

	public String getTipoMaterial() {
		return tipoMaterial;
	}

	public void setTipoMaterial(String tipoMaterial) {
		this.tipoMaterial = tipoMaterial;
	}

	@Override
	public String toString() {
		return "Hamaca [getTipoMaterial()=" + getTipoMaterial() + ", getColor()=" + getColor() + "]";
	}

	@Override
	public void rotar() {
		// TODO Auto-generated method stub
		System.out.println("He dibjuado la hamaca de materia"
		+ this.getTipoMaterial());
	}

	@Override
	public void dibujar() {
		// TODO Auto-generated method stub
		System.out.println("He rotado la hamaca de materia"
				+ this.getTipoMaterial());
		
	}
	
	
	

}
