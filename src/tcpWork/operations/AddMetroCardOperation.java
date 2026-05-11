package tcpWork.operations;

import tcpWork.data.MetroCard;
import tcpWork.data.MetroCardBank;

public class AddMetroCardOperation extends CardOperation {
    private MetroCard card;

    public AddMetroCardOperation(MetroCard card) {
        this.card = card;
    }

    @Override
    public String execute(MetroCardBank bank) {
        if (bank.findMetroCard(card.getSerNum()) == -1) {
            bank.addCard(card);
            return "SUCCESS: Card " + card.getSerNum() + " added.";
        }
        return "ERROR: Card already exists.";
    }
}