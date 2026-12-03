/*
 * Name:
 * Description:
 * Created by:
 * Last edited:
 */
import java.util.Scanner;

/**
 * Draws a pyramid of stacked cups and counts how many cups it needs.
 * The top row has 1 cup, and each row below has one more.
 *
 * @author Mr Kowalczewski
 */
public class CupPyramid {

    /**
     * Reads the number of rows, draws the pyramid, and prints the total.
     * This method is finished. Don't change it.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rows = Integer.parseInt(sc.nextLine().trim());

        // top row first: row 1 has 1 cup, the bottom row has 'rows' cups
        for (int r = 1; r <= rows; r++) {
            System.out.println(" ".repeat(rows - r) + buildRow(r));
        }
        System.out.println("Total cups: " + totalCups(rows));
    }

    /**
     * Counts the cups in a pyramid. A pyramid with this many rows has
     * a bottom row of 'rows' cups sitting under a smaller pyramid.
     *
     * Precondition: rows is at least 1.
     *
     * @param rows the number of rows in the pyramid
     * @return the total number of cups
     */
    public static int totalCups(int rows) {
        return 0;    // replace this line
    }

    /**
     * Builds one row of cups: a "U" for each cup, with one space between
     * cups and no space at either end. buildRow(3) returns "U U U".
     *
     * Precondition: cups is at least 1.
     *
     * @param cups the number of cups in the row
     * @return the row as a String
     */
    public static String buildRow(int cups) {
        return "";    // replace this line
    }
}
