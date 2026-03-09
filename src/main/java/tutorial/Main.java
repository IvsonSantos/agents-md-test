package tutorial;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome!");

        for (int i = 1; i <= 5; i++) {
            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
            System.out.println("i = " + i);
        }
    }

    /**
     * Divides the dividend by the divisor and returns the quotient.
     *
     * <p>This method performs arithmetic division of two double values.
     * It includes validation to prevent division by zero errors.
     *
     * @param dividend the number to be divided (numerator)
     * @param divisor the number to divide by (denominator)
     * @return the quotient of dividend divided by divisor
     * @throws IllegalArgumentException if divisor is zero
     *
     * @example
     * <pre>
     * double result = divide(10.0, 2.0);  // Returns 5.0
     * double result = divide(7.0, 3.0);   // Returns 2.333...
     * double result = divide(100.0, 4.0); // Returns 25.0
     * </pre>
     *
     * @see Math for other mathematical operations
     */
    public static double divide(double dividend, double divisor) {
        // Validate that divisor is not zero to prevent division by zero error
        if (divisor == 0.0) {
            throw new IllegalArgumentException("Divisor cannot be zero");
        }

        // Perform and return the division operation
        return dividend / divisor;
    }
}