package software.ulpgc.katas;

import java.io.*;
import java.util.List;

public class Main {
    static void main() throws IOException {
        try (InputStream in = new FileInputStream("movies.tsv");
             OutputStream out = new FileOutputStream("summary.tsv")){
            run(in, out);
        }
    }

    private static void run(InputStream in, OutputStream out) throws IOException {
        List<Movie> movies = new TsvMovieLoader().load(in);
        new SummaryWriter(out).write(MovieSummary.countByDirector(movies));
    }

}
