package software.ulpgc.katas;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class MovieSummary {
    public static Map<String, Integer> countByDirector(List<Movie> movies){
        Map<String, Integer> result =new TreeMap<>();
        for (Movie movie : movies){
            result.merge(movie.director(), 1, Integer::sum);
        }
        return result;
    }
}
