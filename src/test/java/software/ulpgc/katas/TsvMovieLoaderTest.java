package software.ulpgc.katas;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TsvMovieLoaderTest {
    private static final String HEADER = "name\tyear\tdirector\tduration\n";

    private static InputStream memory(String text) {
        return new ByteArrayInputStream(text.getBytes(StandardCharsets.UTF_8));
    }

    @Test
    void loads_movies_from_file() throws IOException {
        try (InputStream in = new FileInputStream("movies.tsv")){
            List<Movie> movies = new TsvMovieLoader().load(in);
            assertEquals(3, movies.size());
            assertEquals(new Movie("Pulp Fiction", 1994, "Quentin Tarantino", 154), movies.getFirst());
        }
    }

    @Test
    void loads_movies_from_memory() throws IOException {
        List<Movie> movies = new TsvMovieLoader().load(memory(HEADER + "Alien\t1979\tRidley Scott\t117\n"));
        assertEquals(List.of(new Movie("Alien", 1979, "Ridley Scott", 117)), movies);
    }

    @Test
    void empty_file_gives_no_movies() throws IOException {
        assertTrue(new TsvMovieLoader().load(memory("")).isEmpty());
        assertTrue(new TsvMovieLoader().load(memory(HEADER)).isEmpty());
    }

    @Test
    void row_with_missing_fields_is_reported() {
        MovieFormatException e = assertThrows(MovieFormatException.class,
                () -> new TsvMovieLoader().load(memory(HEADER + "Alien\t1979\n")));
        assertEquals("Invalid row at line 2: expected 4 fields but found 2", e.getMessage());
    }

    @Test
    void row_with_text_instead_of_number_is_reported() {
        MovieFormatException e = assertThrows(MovieFormatException.class,
                () -> new TsvMovieLoader().load(memory(HEADER + "Alien\t1979\tRidley Scott\t117\nJaws\tabc\tSteven Spielberg\t124\n")));
        assertEquals("Invalid row at line 3: year and duration must be numbers", e.getMessage());
    }
}
