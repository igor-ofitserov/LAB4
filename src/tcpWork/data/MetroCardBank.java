package tcpWork.data;

import java.util.ArrayList;
import java.util.List;

public class MetroCardBank {
    private List<MetroCard> store;

    public MetroCardBank() {
        this.store = new ArrayList<>();
    }

    public synchronized void addCard(MetroCard card) {
        store.add(card);
    }

    public synchronized int findMetroCard(String serNum) {
        for (int i = 0; i < store.size(); i++) {
            if (store.get(i).getSerNum().equals(serNum)) return i;
        }
        return -1;
    }

    public synchronized boolean addMoney(String serNum, double money) {
        int idx = findMetroCard(serNum);
        if (idx != -1) {
            double current = store.get(idx).getBalance();
            store.get(idx).setBalance(current + money);
            return true;
        }
        return false;
    }

    public synchronized List<MetroCard> getStore() {
        return new ArrayList<>(store);
    }
}