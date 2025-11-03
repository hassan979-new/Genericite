package ma.projet;

import java.util.Objects;

public class Quadruplet<T> {

	private final T premier;
	private final T deuxieme;
	private final T troisieme;
	private final T quatrieme;

	public Quadruplet(T premier, T deuxieme, T troisieme, T quatrieme) {
		super();
		this.premier = premier;
		this.deuxieme = deuxieme;
		this.troisieme = troisieme;
		this.quatrieme = quatrieme;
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

	public T getQuatrieme() {
		return quatrieme;
	}

	@Override
	public int hashCode() {
		return Objects.hash(deuxieme, premier, quatrieme, troisieme);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Quadruplet<?> other = (Quadruplet<?>) obj;
		return Objects.equals(deuxieme, other.deuxieme) && Objects.equals(premier, other.premier)
				&& Objects.equals(quatrieme, other.quatrieme) && Objects.equals(troisieme, other.troisieme);
	}

	public void affiche() {
		System.out.println("Quadruplet [premier=" + premier + ", deuxieme=" + deuxieme + ", troisieme=" + troisieme
				+ ", quatrieme=" + quatrieme + "]");
	}

}
