/*
 * CupPyramidTest.java -- unit tests for the Lesson 17 exercise
 * ICS 4U0 - Lesson 17 Exercise: CupPyramid
 *
 * Three kinds of tests:
 *   - An output test runs CupPyramid.main(): it types the input on
 *     System.in and checks the pyramid it prints.
 *   - Method tests call totalCups and buildRow directly.
 *   - A structure test reads src/CupPyramid.java as text to check that
 *     both methods use recursion, not loops.
 * You don't need to change this file -- just run the tests (see README.md)
 * and fix CupPyramid.java until they all pass.
 */
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CupPyramidTest {

    private InputStream originalIn;
    private PrintStream originalOut;
    private Locale originalLocale;

    @BeforeEach
    public void redirectIoAndPinLocale() {
        originalIn = System.in;
        originalOut = System.out;
        originalLocale = Locale.getDefault();
        // printf follows the default locale -- pin it so output is the
        // same on every machine.
        Locale.setDefault(Locale.CANADA);
    }

    @AfterEach
    public void restoreIoAndLocale() {
        System.setIn(originalIn);
        System.setOut(originalOut);
        Locale.setDefault(originalLocale);
    }

    /**
     * Feeds {@code input} to CupPyramid.main() on System.in and returns
     * everything it printed to System.out.
     */
    private String run(String input) {
        System.setIn(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));
        ByteArrayOutputStream captured = new ByteArrayOutputStream();
        System.setOut(new PrintStream(captured, true, StandardCharsets.UTF_8));

        CupPyramid.main(new String[0]);

        return captured.toString(StandardCharsets.UTF_8);
    }

    /**
     * Compares output line by line, trimming trailing whitespace on each
     * line and ignoring one blank line at the very end (println's final
     * newline). Everything else -- including every leading space -- is
     * compared exactly.
     */
    private void assertOutputEquals(String expected, String actual) {
        String[] expectedLines = expected.stripTrailing().split("\n", -1);
        String[] actualLines = actual.stripTrailing().split("\n", -1);

        assertEquals(expectedLines.length, actualLines.length,
                "Expected " + expectedLines.length + " line(s) of output, got " + actualLines.length
                        + ".\n--- expected ---\n" + expected + "--- actual ---\n" + actual);

        for (int i = 0; i < expectedLines.length; i++) {
            assertEquals(expectedLines[i].stripTrailing(), actualLines[i].stripTrailing(),
                    "Line " + (i + 1) + " didn't match.\n--- expected ---\n" + expected
                            + "--- actual ---\n" + actual);
        }
    }

    // ------------------------------------------------------------------
    // Output test: CupPyramid.main
    // ------------------------------------------------------------------

    @Test
    public void exampleFromReadme() {
        String input = "4\n";
        String expected = "   U\n"
                + "  U U\n"
                + " U U U\n"
                + "U U U U\n"
                + "Total cups: 10\n";
        assertOutputEquals(expected, run(input));
    }

    // ------------------------------------------------------------------
    // Method tests: totalCups
    // ------------------------------------------------------------------

    @Test
    public void totalCupsOneRowIsOneCup() {
        // The base case. A pyramid with 1 row is a single cup.
        assertEquals(1, CupPyramid.totalCups(1), "totalCups(1)");
    }

    @Test
    public void totalCupsAddsTheBottomRowEachTime() {
        // 3 + 2 + 1 = 6. Returning totalCups(rows - 1) on its own drops the
        // bottom row every time, so every answer comes out as 1.
        assertEquals(6, CupPyramid.totalCups(3), "totalCups(3)");
        assertEquals(55, CupPyramid.totalCups(10), "totalCups(10)");
    }

    @Test
    public void totalCupsReachesItsBaseCase() {
        // If the recursive call isn't smaller (totalCups(rows)) or goes the
        // wrong way (totalCups(rows + 1)), it never reaches the base case.
        try {
            CupPyramid.totalCups(5);
        } catch (StackOverflowError e) {
            fail("totalCups(5) never stopped (StackOverflowError). Check that the recursive "
                    + "call is on a smaller pyramid, and that it can reach your base case.");
        }
    }

    // ------------------------------------------------------------------
    // Method tests: buildRow
    // ------------------------------------------------------------------

    @Test
    public void buildRowOneCupIsJustU() {
        // The base case. One cup, no spaces.
        assertEquals("U", CupPyramid.buildRow(1), "buildRow(1)");
    }

    @Test
    public void buildRowHasNoSpaceAtTheEnd() {
        // A base case of "" with "U " + buildRow(cups - 1) leaves a space
        // after the last cup: "U U U " instead of "U U U".
        assertEquals("U U U", CupPyramid.buildRow(3), "buildRow(3)");
        assertEquals("U U U U U U", CupPyramid.buildRow(6), "buildRow(6)");
    }

    @Test
    public void buildRowReachesItsBaseCase() {
        try {
            CupPyramid.buildRow(5);
        } catch (StackOverflowError e) {
            fail("buildRow(5) never stopped (StackOverflowError). Check that the recursive "
                    + "call is on a smaller row, and that it can reach your base case.");
        }
    }

    // ------------------------------------------------------------------
    // Structure test: reads CupPyramid.java as text
    // ------------------------------------------------------------------

    /** CupPyramid.java with // and block comments removed. */
    private String exerciseCode() {
        Path path = Path.of("src", "CupPyramid.java");
        if (!Files.exists(path)) {
            path = Path.of("..", "src", "CupPyramid.java");
        }
        try {
            String code = Files.readString(path, StandardCharsets.UTF_8);
            code = code.replaceAll("(?s)/\\*.*?\\*/", "");
            code = code.replaceAll("//[^\n]*", "");
            return code;
        } catch (IOException e) {
            fail("Couldn't read src/CupPyramid.java: " + e.getMessage());
            return null;
        }
    }

    /** The code between a method's opening { and its matching }. */
    private String methodBody(String code, String header) {
        int start = code.indexOf(header);
        if (start < 0) {
            fail("Couldn't find \"" + header + "\" in CupPyramid.java. Don't change the method headers.");
        }
        int open = code.indexOf('{', start);
        int depth = 0;
        for (int i = open; i < code.length(); i++) {
            if (code.charAt(i) == '{') {
                depth++;
            } else if (code.charAt(i) == '}') {
                depth--;
                if (depth == 0) {
                    return code.substring(open + 1, i);
                }
            }
        }
        fail("Couldn't find the end of " + header + ".");
        return null;
    }

    @Test
    public void methodsUseRecursionNotLoops() {
        String code = exerciseCode();
        String[][] methods = {
            {"totalCups", methodBody(code, "public static int totalCups(")},
            {"buildRow", methodBody(code, "public static String buildRow(")}
        };
        for (String[] method : methods) {
            String name = method[0];
            String body = method[1];
            assertFalse(body.matches("(?s).*\\b(for|while)\\s*\\(.*"),
                    name + " uses a loop. Solve it with recursion instead: no for or while.");
            assertTrue(body.contains(name + "("),
                    name + " never calls itself. A recursive method needs a recursive call.");
        }
    }
}
