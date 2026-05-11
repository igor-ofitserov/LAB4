package tcpWork.operations;

import tcpWork.data.MetroCard;
import tcpWork.data.MetroCardBank;

public class ExportToXmlOperation extends CardOperation {
    @Override
    public String execute(MetroCardBank bank) {
        StringBuilder xml = new StringBuilder();
        xml.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
        xml.append("<MetroCards>\n");
        for (MetroCard card : bank.getStore()) {
            xml.append("\t<Card serial=\"").append(card.getSerNum()).append("\">\n");
            xml.append("\t\t<User>").append(card.getUsr().getName()).append("</User>\n");
            xml.append("\t\t<Balance>").append(card.getBalance()).append("</Balance>\n");
            xml.append("\t</Card>\n");
        }
        xml.append("</MetroCards>");
        return "SUCCESS: XML Generated:\n" + xml.toString();
    }
}