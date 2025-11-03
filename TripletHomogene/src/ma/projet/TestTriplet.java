package ma.projet;

public class TestTriplet {
	public static void main(String[] args) {
		Triplet<Integer> tInt = new Triplet<Integer>(1, 2, 3);
		tInt.affiche();

		Triplet<Integer> tInt2 = new Triplet<Integer>(1, 2, 3);
		tInt.affiche();

		Triplet<String> tStr = new Triplet<String>("A", "B", "C");
		tStr.affiche();

		System.out.println("Deuxieme element de tInt : " + tInt.getDeuxieme());
		System.out.println("Deuxieme element de tStr : " + tStr.getDeuxieme());

		System.out.println(tInt.equals(tStr));
		System.out.println(tInt.equals(tInt2));
		System.out.println(tInt.hashCode() == tInt2.hashCode());

		Quadruplet<Integer> qInt = new Quadruplet<Integer>(1, 2, 3, 4);
		qInt.affiche();
		Quadruplet<String> qStr = new Quadruplet<String>("A", "B", "C", "D");
		qStr.affiche();
	}
}
