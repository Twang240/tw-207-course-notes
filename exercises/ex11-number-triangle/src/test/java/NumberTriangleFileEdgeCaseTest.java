import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/** Checks triangle loading at file and input-format boundaries. */
class NumberTriangleFileEdgeCaseTest {

  @TempDir Path directory;

  /** A valid one-row triangle contains only a leaf, reached by an empty path. */
  @Test
  void singleRowLoadsAsALeaf() throws IOException {
    Path file = directory.resolve("single-row.txt");
    Files.writeString(file, "42\n");

    NumberTriangle triangle = NumberTriangle.loadTriangle(file.toString());

    assertTrue(triangle.isLeaf());
    assertEquals(42, triangle.retrieve(""));
  }

  /** Space-separated negative numbers retain their values along both mixed paths. */
  @Test
  void negativeValuesAndExtraSpacesLoadCorrectly() throws IOException {
    Path file = directory.resolve("negative-values.txt");
    Files.writeString(file, " -1 \n -2   -3 \n -4  -5  -6 \n");

    NumberTriangle triangle = NumberTriangle.loadTriangle(file.toString());

    assertEquals(-1, triangle.retrieve(""));
    assertEquals(-5, triangle.retrieve("lr"));
    assertEquals(-5, triangle.retrieve("rl"));
    assertEquals(-6, triangle.retrieve("rr"));
  }

  /** A missing file must report the checked I/O failure to its caller. */
  @Test
  void missingFilePropagatesIOException() {
    Path missing = directory.resolve("missing.txt");

    assertThrows(IOException.class, () -> NumberTriangle.loadTriangle(missing.toString()));
  }
}
