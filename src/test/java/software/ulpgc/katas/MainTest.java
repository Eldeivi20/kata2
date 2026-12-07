package software.ulpgc.katas;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {
    private static final String EXPECTED = "Quentin Tarantino\t2\nRidley Scott\t1\n";

    private static String summaryOf(String source) throws IOException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        try (InputStream in = Main.open(source)){
            Main.run(in, out);
        }
        return normalize(out.toString(StandardCharsets.UTF_8));
    }

    private static String normalize(String text) {
        return text.replace("\r\n", "\n");
    }

    @Test
    void summary_from_file() throws IOException {
        assertEquals(EXPECTED, summaryOf("movies.tsv"));
    }

    @Test
    void summary_from_url_is_the_same_as_from_file() throws IOException {
        assertEquals(EXPECTED, summaryOf(Path.of("movies.tsv").toUri().toString()));
    }

    @Test
    void summary_is_written_to_a_file(@TempDir Path dir) throws IOException {
        Path file = dir.resolve("summary.tsv");
        try (InputStream in = Main.open("movies.tsv"); OutputStream out = new FileOutputStream(file.toFile())){
            Main.run(in, out);
        }
        assertEquals(EXPECTED, normalize(Files.readString(file)));
    }

    @Test
    void reordered_file_gives_the_same_summary(@TempDir Path dir) throws IOException {
        List<String> lines = new ArrayList<>(Files.readAllLines(Path.of("movies.tsv")));
        Collections.reverse(lines.subList(1, lines.size()));
        Path reordered = Files.write(dir.resolve("reordered.tsv"), lines);
        assertEquals(EXPECTED, summaryOf(reordered.toString()));
    }

    @Test
    void empty_file_gives_empty_summary(@TempDir Path dir) throws IOException {
        Path empty = Files.createFile(dir.resolve("empty.tsv"));
        assertEquals("", summaryOf(empty.toString()));
    }

    @Test
    void missing_file_is_reported() {
        FileNotFoundException e = assertThrows(FileNotFoundException.class, () -> Main.open("does-not-exist.tsv"));
        assertEquals("File not found: does-not-exist.tsv", e.getMessage());
    }

    @Test
    void invalid_url_is_reported() {
        IOException e = assertThrows(IOException.class, () -> Main.open("http://bad url"));
        assertEquals("Invalid URL: http://bad url", e.getMessage());
    }
}
