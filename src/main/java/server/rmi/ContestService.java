package server.rmi;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;
import java.util.Map;
import shared.Question;

public interface ContestService extends Remote {
    List<Question> getQuestions() throws RemoteException;
    void sendAnswer(String clientName, int questionId, String answer) throws RemoteException;
    int getScore(String clientName) throws RemoteException;
    Map<String,Integer> getRanking() throws RemoteException;
    void registerClient(String clientName) throws RemoteException;
}
