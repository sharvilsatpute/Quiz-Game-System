public class MultipleChoiceQuestion extends Question {

    public MultipleChoiceQuestion(String q, String[] opts, int correct) {
        super(q, opts, correct);
    }

    @Override
    public void displayQuestion() {
        System.out.println(questionText);
        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ". " + options[i]);
        }
    }

    @Override
    public boolean checkAnswer(int selected) {
        return selected == correctOption;
    }
}