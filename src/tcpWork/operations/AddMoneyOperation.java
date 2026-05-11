package tcpWork.operations;

import tcpWork.data.MetroCardBank;

public class AddMoneyOperation extends CardOperation {
    private String serNum;
    private double money;

    public AddMoneyOperation(String serNum, double money) {
        this.serNum = serNum;
        this.money = money;
    }

    @Override
    public String execute(MetroCardBank bank) {
        boolean success = bank.addMoney(serNum, money);
        return success ? "SUCCESS: Added " + money + " to card " + serNum
                : "ERROR: Card not found.";
    }
}