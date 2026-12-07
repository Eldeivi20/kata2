package software.ulpgc.katas;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class TsvMovieLoader implements MovieLoader {
    static List<Movie> toMovies(List<String> strings) throws MovieFormatException {
        List<Movie> movies = new ArrayList<>();
        for (int i = 1; i < strings.size(); i++){
            if (strings.get(i).isBlank()) continue;
            String[] fields = toMovie(strings, i);
            movies.add(toMovie(fields, i + 1));
        }
        return movies;
    }

    @Override
    public List<Movie> load(InputStream in) throws IOException{
        Reader reader = new InputStreamReader(in, StandardCharsets.UTF_8);
        return toMovies(reader.readAllLines());
    }

    private static String[] toMovie(List<String> strings, int i) {
        return strings.get(i).split("\t");
    }

    private static Movie toMovie(String[] fields, int line) throws MovieFormatException {
        if (fields.length != 4)
            throw new MovieFormatException(line, "expected 4 fields but found " + fields.length);
        try {
            return new Movie(fields[0], getYear(fields), fields[2], getDuration(fields));
        } catch (NumberFormatException e) {
            throw new MovieFormatException(line, "year and duration must be numbers");
        }
    }

    private static int getDuration(String[] fields) {
        return Integer.parseInt(fields[3].trim());
    }

    private static int getYear(String[] fields) {
        return Integer.parseInt(fields[1].trim());
    }
}
