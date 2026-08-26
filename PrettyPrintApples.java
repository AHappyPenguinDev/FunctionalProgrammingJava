import java.util.ArrayList;
import java.util.List;

public class PrettyPrintApples {
    public static void prettyPrint(List<Apple> apples, AppleFormatter p) {
        for (Apple apple : apples) {
            String output = p.toString(apple);
            System.out.println(output);
        }
    }

    public static void main(String[] args) {
        Apple apple1 = new Apple(Color.RED, 152);
        Apple apple2 = new Apple(Color.GREEN, 92);
        Apple apple3 = new Apple(Color.GREEN, 105);
        List<Apple> apples = new ArrayList<>();
        apples.add(apple1);
        apples.add(apple2);
        apples.add(apple3);

        AppleFormatter simple = new AppleSimpleFormatter();
        AppleFormatter fancy = new AppleFancyFormatter();

        System.out.println("-------------- Simple --------------");
        prettyPrint(apples, simple);
        System.out.println("-------------- Fancy ---------------");
        prettyPrint(apples, fancy);
        System.out.println("-------------- Lambda --------------");
        prettyPrint(apples,
                (Apple apple) -> String.format(
                        "Fancy apple formatter done with a Lambda Expression:\n\tA %s %s apple with a weight of %dg",
                        apple.color.toString().toLowerCase(), apple.weight > 150 ? "heavy" : "light", apple.weight));
    }
}
