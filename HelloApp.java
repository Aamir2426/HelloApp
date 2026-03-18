public class HelloApp {
     public static void main(String[] args) {

        String name;

        // Check if user provided argument
        if (args.length > 0) {
            name = args[0];
        } else {
            name = "World"; // default value
        }

        System.out.println("Hello " + name);
    }
}