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
            List<Movie> movies = new ArrayList<>();
            for (int i = 1; i < strings.size(); i++){
                String[] fields = strings.get(i).split("\t");
                movies.add(new Movie(fields[0], Integer.parseInt(fields[1]), fields[2], Integer.parseInt(fields[3])));
            }
            for (Movie movie : movies){
                System.out.println(movie);
            }
        }
    }
}
