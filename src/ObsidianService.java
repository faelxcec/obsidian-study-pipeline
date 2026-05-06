import io.github.cdimascio.dotenv.Dotenv;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class ObsidianService {
    static Dotenv dotenv = Dotenv.load();

    private static final String VAULT_PATH = dotenv.get("OBSIDIAN_DIR");
    private static final String GRAPH_PATH = VAULT_PATH + "/.obsidian/graph.json";



    public void criarMateria(String nome) {
        File pasta = new File(VAULT_PATH + "/" + nome);
        pasta.mkdirs();
        System.out.println("Matéria criada!");
    }

    public void criarTopico(String materia, String topico) throws Exception {
        String path = VAULT_PATH + "/" + materia + "/" + topico + ".md";

        FileWriter writer = new FileWriter(path);

        String tag = materia.toLowerCase().replace(" ", "");

        writer.write("# " + topico + "\n\n");
        writer.write("tags: #" + tag + "\n\n");
        writer.write("---\n\n");

        writer.close();

        System.out.println("Tópico criado!");
    }
    public void criarCor() throws IOException {
        Set<String> tags = new HashSet<>();
        Files.walk(Path.of(VAULT_PATH ))
                .filter(path -> path.toString().endsWith(".md"))
                .forEach(path -> extractTags(path, tags));
    }
    private void extractTags(Path path, Set<String> tags){
        Pattern pattern = Pattern.compile("#(\\w+)");
        try {
            List<String> lines = Files.readAllLines(path);
            for (String line : lines) {
                Matcher matcher = pattern.matcher(line);
                while (matcher.find()) {
                    tags.add(matcher.group(1));
                }
            }
            System.out.println(tags);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}