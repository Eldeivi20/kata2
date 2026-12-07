package software.ulpgc.katas;

import java.io.IOException;

public class MovieFormatException extends IOException {
    public MovieFormatException(int line, String reason) {
        super("Invalid row at line " + line + ": " + reason);
    }
}
