package god;

public class PlayResult implements Comparable<PlayResult> {

	private final int value;
	
	public PlayResult(int val) {
		this.value = val;
	}

	public int get() { // int -> dette technique si on veut s'abstraire de Dice
		return value;
	}
	
	public int compareTo(PlayResult o) {
		int otherVal = o.get();
		return Integer.compare(value, otherVal);
	}
	
	@Override
	public boolean equals(Object obj) {
		if (obj instanceof PlayResult playResult)
			return (value == playResult.get());
		return false;
	}

	@Override
	public int hashCode() {
		return Integer.hashCode(value);
	}

}

