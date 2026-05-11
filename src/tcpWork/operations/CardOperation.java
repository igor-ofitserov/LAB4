package tcpWork.operations;

import tcpWork.data.MetroCardBank;
import java.io.Serializable;

public abstract class CardOperation implements Serializable {
    private static final long serialVersionUID = 1L;
    public abstract String execute(MetroCardBank bank);
}