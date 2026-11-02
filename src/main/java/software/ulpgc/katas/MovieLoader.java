package software.ulpgc.katas;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public interface MovieLoader {
    List<Movie> load(InputStream in) throws IOException;
}
