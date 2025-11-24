package ejercicio2;

import java.util.ArrayList;

public class DeckCards {

	public static void main(String[] args) {

		String[] suits = { "Spades", "Diamonds", "Club", "Heart" };// Palos
		String[] values = { "Ace", "2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King" };// Valores

		ArrayList<Card> deck = new ArrayList<Card>();// Baraja

		for (int i = 0; i < suits.length; i++) {//recorre los palos
			for (int j = 0; j < values.length; j++) {//recorre los valores
				Card card = new Card(suits[i], values[j]);// Crea la carta
				deck.add(card);// Añade la carta a la baraja
			}
		}

		for (int i = 0; i < deck.size(); i++) {
			int j = (int) Math.floor(Math.random() * i);//
			Card tmp = deck.get(i);// Intercambiar cartas
			deck.set(i, deck.get(j));//
			deck.set(j, tmp);
		}

		for (int i = 0; i < 5; i++) {// Muestra las primeras 5 cartas
			System.out.println(deck.get(i));//Las imprime en pantalla
		}

	}


}
