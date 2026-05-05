import java.io.*;
import java.util.*;

public class QuizLoader {

    public List<Question> loadQuestions(String filePath) throws IOException {
        List<Question> questions = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            int lineNum = 0;

            while ((line = br.readLine()) != null) {
                lineNum++;
                line = line.trim();

                if (line.isEmpty()) continue;

                String[] parts = line.split("\\|");

                if (parts.length != 6) {
                    System.err.println("Skipping malformed line " + lineNum);
                    continue;
                }

                String qText = parts[0].trim();
                String[] opts = {
                    parts[1].trim(),
                    parts[2].trim(),
                    parts[3].trim(),
                    parts[4].trim()
                };

                int correct = Integer.parseInt(parts[5].trim());

                questions.add(new MultipleChoiceQuestion(qText, opts, correct));
            }
        }

        return questions;
    }
}