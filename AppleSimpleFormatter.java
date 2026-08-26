public class AppleSimpleFormatter implements AppleFormatter{
	@Override
	public String toString(Apple a) {
        int weight = a.weight;
        return String.format("Apple weight: %dg", weight);
	}
}
