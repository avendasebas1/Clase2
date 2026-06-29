package org.core.curso.figura;

public abstract class Mueblejardin {
	private String color;

	public Mueblejardin(String color) {
		super();
		this.color = color;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	@Override
	public String toString() {
		return "Mueblejardin [getColor()=" + getColor() + "]";
	}
	
	
	

}
