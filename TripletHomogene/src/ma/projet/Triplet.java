package ma.projet;

import java.util.Objects;

public class Triplet<T> {
	private final T premier;
	private final T deuxieme;
	private final T troisieme;

	public Triplet(T premier, T deuxieme, T troisieme) {
		this.premier = premier;
		this.deuxieme = deuxieme;
		this.troisieme = troisieme;
	}

	public T getPremier() {
		return premier;
	}

	public T getDeuxieme() {
		return deuxieme;
	}

	public T getTroisieme() {
		return troisieme;
	}

	public void swap(int a, int b) {

	}

	@Override
	public int hashCode() {
		return Objects.hash(premier, deuxieme, troisieme);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null || getClass() != obj.getClass())
			return false;

		Triplet<?> autre = (Triplet<?>) obj;
		return Objects.equals(premier, autre.premier) && Objects.equals(deuxieme, autre.deuxieme)
				&& Objects.equals(troisieme, autre.troisieme);
	}

	public void affiche() {
		System.out.println("Triplet [premier=" + premier + ", deuxieme=" + deuxieme + ", troisieme=" + troisieme + "]");
	}

}
