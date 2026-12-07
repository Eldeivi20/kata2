package software.ulpgc.katas;

import java.io.*;
import java.net.URI;
import java.util.List;

public class Main {
    static void main(String[] args) {
        String source = args.length > 0 ? args[0] : "movies.tsv";
        try {
            try (InputStream in = open(source)){
                run(in, System.out);
            }
            try (InputStream in = open(source); OutputStream out = new FileOutputStream("summary.tsv")){
                run(in, out);
            }
            System.out.println("Summary also written to summary.tsv");
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    static InputStream open(String source) throws IOException {
        if (source.startsWith("http://") || source.startsWith("https://") || source.startsWith("file:"))
            return openUrl(source);
        if (!new File(source).isFile()) throw new FileNotFoundException("File not found: " + source);
        return new FileInputStream(source);
    }

    private static InputStream openUrl(String url) throws IOException {
        try {
            return URI.create(url).toURL().openStream();
        } catch (IllegalArgumentException e) {
            throw new IOException("Invalid URL: " + url);
        } catch (IOException e) {
            throw new IOException("Cannot read URL: " + url, e);
        }
    }

    static void run(InputStream in, OutputStream out) throws IOException {
        List<Movie> movies = new TsvMovieLoader().load(in);
        new SummaryWriter(out).write(MovieSummary.countByDirector(movies));
    }

}
