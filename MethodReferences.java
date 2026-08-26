import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;
import java.util.function.Function;

public class MethodReferences {
    public static void main(String[] args) {
        List<String> words = new ArrayList<>();
        words.add("dog");
        words.add("chess");
        words.add("paper");
        words.add("cable");

        BiPredicate<List<String>, String> contains = List::contains;
        String word = "dog";
        System.out.printf("Words %s %s\n", contains.test(words, word) ? "contains" : "does not contain", word);

        Function<Apple, Color> getAppleColor = Apple::getColor;
        System.out.printf("The color of the apple is %s\n",
                getAppleColor.apply(new Apple(Color.GREEN, 150)).toString().toLowerCase());

    }
}
