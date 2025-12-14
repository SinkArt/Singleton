package app;

public class Main {

    public static void main(String[] args) {

        System.out.println("(Logger 1)");

        app.Logger logger1 = app.Logger.getInstance();
        logger1.log("Start");

        System.out.println("Hash Logger 1: " + logger1.hashCode());

        System.out.println("\n(Logger 2)");

        app.Logger logger2 = app.Logger.getInstance();

        logger2.log("In progress");

        System.out.println("Hash Logger 2: " + logger2.hashCode());

        System.out.println("\nChecking");

        if (logger1 == logger2) {
            System.out.println("Checking successful");
        } else {
            System.out.println("Error");
        }
        System.out.println("\nChecking Logger 1 ");
        logger1.log("Finish.");

    }
}