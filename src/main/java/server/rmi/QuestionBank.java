package server.rmi;

import shared.Question;
import java.util.*;

public class QuestionBank {
    public static List<Question> loadQuestions() {
        List<Question> list = new ArrayList<>();
        list.add(new Question(0, "Quelle est la capitale de la Tunisie ?", "Tunis"));
        list.add(new Question(1, "2 + 2 ?", "4"));
        list.add(new Question(2, "Langage principal pour RMI ?", "Java"));
        return list;
    }
}
