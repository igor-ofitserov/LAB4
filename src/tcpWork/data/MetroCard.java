package tcpWork.data;

import java.io.Serializable;

public class MetroCard implements Serializable {
    private static final long serialVersionUID = 1L;
    private String serNum;
    private User usr;
    private String colledge;
    private double balance;

    public MetroCard(String serNum, User usr, String colledge, double balance) {
        this.serNum = serNum;
        this.usr = usr;
        this.colledge = colledge;
        this.balance = balance;
    }

    public String getSerNum() { return serNum; }
    public User getUsr() { return usr; }
    public String getColledge() { return colledge; }
    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }

    @Override
    public String toString() {
        return "Card N: " + serNum + " | User: " + usr + " | Balance: " + balance;
    }
}