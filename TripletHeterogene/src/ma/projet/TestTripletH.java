package ma.projet;

import java.util.List;

public class TestTripletH {
	public static void main(String[] args) {
		TripletH<Integer, String, Double> th = new TripletH<Integer, String, Double>(42, "Answer", 3.14);
		th.affiche();

		TripletH<String, Integer, Boolean> th2 = new TripletH<>("Alice", 30, true);
		th2.affiche();

		List<Object> h = th.toList();
		System.out.println(h);

		MultiTuple mt = new MultiTuple(1987, "BigBite", 120.50, "purple", 20.10f);
		mt.affiche();
	}
}
