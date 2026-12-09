/**
 * Exercise (Chapter 1: Introduction to Java) — Strings and StringBuilder.
 *
 * Complete {@link #firstLetters(String)} below.
 *
 *
 * Relevant reading: 1.4. Strings and 1.4.4. StringBuilder.
 */
public class FirstLetters {

    public static void main(String[] args) {
        String phrase = "Idol Long Oolong Vertical Europe University Toyota";
        // Should print ILOVEUT once firstLetters is implemented.
        System.out.println("First letters of \"" + phrase + "\": " + firstLetters(phrase));
    }

    /**
     * Given a string of words separated by single spaces, returns a new string
     * made of the first character of each word, in order. You may assume the
     * input contains at least one word.
     *
     * Example: {@code firstLetters("Good Morning")} returns {@code "GM"}.
     *
     * @param phrase a non-empty string of words separated by single spaces
     * @return the first character of each word, concatenated
     */
    public static String firstLetters(String phrase) {
        String[] words = phrase.split(" ");
        String new_phrase = new String("");
        for (String word: words){
            new_phrase = new_phrase + word.charAt(0);
        }
        return new_phrase;
    }
}
