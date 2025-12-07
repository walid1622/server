package server.rmi;

import shared.Question;
import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class ContestServiceImpl extends UnicastRemoteObject implements ContestService {
    private final List<Question> questions;
    private final Map<String,Integer> scores = new ConcurrentHashMap<>();

    public ContestServiceImpl() throws RemoteException {
        super();
        questions = QuestionBank.loadQuestions();
    }

    @Override
    public List<Question> getQuestions() throws RemoteException {
        return questions;
    }

    @Override
    public void sendAnswer(String clientName, int questionId, String answer) throws RemoteException {
        if (questionId < 0 || questionId >= questions.size()) return;
        Question q = questions.get(questionId);
        if (q.getAnswer().equalsIgnoreCase(answer.trim())) {
            scores.merge(clientName, 1, Integer::sum);
        }
    }

    @Override
    public int getScore(String clientName) throws RemoteException {
        return scores.getOrDefault(clientName, 0);
    }

    @Override
    public Map<String, Integer> getRanking() throws RemoteException {
        // return a snapshot
        return new HashMap<>(scores);
    }

    @Override
    public void registerClient(String clientName) throws RemoteException {
        scores.putIfAbsent(clientName, 0);
    }
}
