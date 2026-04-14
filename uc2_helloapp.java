public class uc2_helloapp {
    public static void main(String[] args) {
        // Check if user provided an argument
        if (args.length > 0) {
            String name = args[0];
            System.out.println("Hello, " + name + "!");
        } else {
            System.out.println("Hello! Please provide your name as an argument.");
        }
    }
}