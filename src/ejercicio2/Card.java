package ejercicio2;

public class Card {

	public String suit;//palos
	public String value;//valores
	
	public Card (String suit, String value) {
		this.suit = suit;//palos
		this.value = value;//valores
	}
	
	public String toString () {//Transforma el palo y el valor de la carta en String 
		return (this.suit+"-"+this.value);//Devulve el palo y el valor de la carta con un guion en medio
	}
}
