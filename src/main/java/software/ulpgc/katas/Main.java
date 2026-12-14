package software.ulpgc.katas;

import java.io.*;
import java.nio.file.Path;
import java.util.List;

public class Main {
    static void main() throws IOException {
        try (InputStream in = Path.of("movies.tsv").toUri().toURL().openStream()){
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            run(in, out);
            System.out.print(out);
        }
    }

    private static void run(InputStream in, OutputStream out) throws IOException {
        List<Movie> movies = new TsvMovieLoader().load(in);
        new SummaryWriter(out).write(MovieSummary.countByDirector(movies));
    }

}
