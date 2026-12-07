package software.ulpgc.katas;

import java.io.*;
import java.util.List;

public class Main {
    static void main() throws IOException {
        try (InputStream in = Main.class.getResourceAsStream("/movies.tsv")){
            List<Movie> movies = new TsvMovieLoader().load(in);
            for (Movie movie : movies){
                System.out.println(movie);
            }
        }
    }

}
