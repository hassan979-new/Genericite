package ma.projet;

import java.util.Arrays;
import java.util.List;

public class MultiTuple {
	private final List<Object> elements;
	
	@SafeVarargs
	public MultiTuple(Object... elements) {
		super();
		this.elements = Arrays.asList(elements);
	}

	public List<Object> getElements() {
		return elements;
	}

	public void affiche() {
		System.out.println("MultiTuple : " + elements);
	}

}
