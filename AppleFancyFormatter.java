public class AppleFancyFormatter implements AppleFormatter{

	@Override
	public String toString(Apple a) {
        int weight = a.weight;
        String weightClass = weight > 150 ? "heavy" : "light";
        String color = a.color.toString().toLowerCase();
        return String.format("A %s %s apple with a weight of %dg", weightClass, color, weight );
	}
}
