package software.ulpgc.katas;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class TsvMovieLoader implements MovieLoader {
    static List<Movie> toMovies(List<String> strings) {
        List<Movie> movies = new ArrayList<>();
        for (int i = 1; i < strings.size(); i++){
            String[] fields = toMovie(strings, i);
            movies.add(toMovie(fields));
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

    private static Movie toMovie(String[] fields) {
        return new Movie(fields[0], getYear(fields), fields[2], getDuration(fields));
    }

    private static int getDuration(String[] fields) {
        return Integer.parseInt(fields[3]);
    }

    private static int getYear(String[] fields) {
        return Integer.parseInt(fields[1]);
    }
}
