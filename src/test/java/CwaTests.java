import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public class CwaTests {
    @Test
    void deveResolverExemploDoProblema() throws Exception {

        String input = """
            1100 300
            35515 27615
            0 0
            """;

        String expected = """
            350
            2900
            """;

        InputStream originalIn = System.in;
        PrintStream originalOut = System.out;

        ByteArrayOutputStream output = new ByteArrayOutputStream();

        try {
            System.setIn(
                    new ByteArrayInputStream(
                            input.getBytes(StandardCharsets.UTF_8)
                    )
            );

            System.setOut(
                    new PrintStream(
                            output,
                            true,
                            StandardCharsets.UTF_8
                    )
            );

            Main.main(new String[0]);

        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }

        String actual = output
                .toString(StandardCharsets.UTF_8)
                .replace("\r\n", "\n");

        assertEquals(expected, actual);
    }
}

