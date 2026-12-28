public class StringDemo {
    public static void main(String[] args) {
        String s = "Java Programming";

        System.out.println("Length: " + s.length());
        System.out.println("Uppercase: " + s.toUpperCase());
        System.out.println("Substring: " + s.substring(0, 4));
        System.out.println("Contains 'Java'? " + s.contains("Java"));
    }
}