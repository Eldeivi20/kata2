package software.ulpgc.katas;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;

public class Main {
    static void main() throws IOException {
        try (Reader reader = new FileReader(new File("src/main/resources/movies.tsv"))){
            List<String> strings = reader.readAllLines();
            List<Movie> movies = toMovies(strings);
            for (Movie movie : movies){
                System.out.println(movie);
            }
        }
    }

    private static List<Movie> toMovies(List<String> strings) {
        List<Movie> movies = new ArrayList<>();
        for (int i = 1; i < strings.size(); i++){
            String[] fields = toMovie(strings, i);
            movies.add(toMovie(fields));
        }
        return movies;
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
