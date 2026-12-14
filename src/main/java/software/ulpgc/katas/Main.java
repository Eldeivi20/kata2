package software.ulpgc.katas;

import java.io.*;
import java.nio.file.Path;
import java.util.List;

public class Main {
    static void main() throws IOException {
        try (InputStream in = Path.of("movies.tsv").toUri().toURL().openStream()){
            List<Movie> movies = new TsvMovieLoader().load(in);
            for (Movie movie : movies){
                System.out.println(movie);
            }
        }
    }

}
