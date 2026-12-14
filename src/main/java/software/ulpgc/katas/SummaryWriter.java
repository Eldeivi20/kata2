package software.ulpgc.katas;

import java.io.OutputStream;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.Map;

public class SummaryWriter {
    private final OutputStream out;

    public SummaryWriter(OutputStream out){
        this.out = out;
    }

    public void write(Map<String, Integer> summary){
        PrintWriter writer = new PrintWriter(out, false, StandardCharsets.UTF_8);
        for (Map.Entry<String, Integer> entry : summary.entrySet()){
            writer.println(entry.getKey() + "\t" + entry.getValue());
        }
        writer.flush();
    }
}
