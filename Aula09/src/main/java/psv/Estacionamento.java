package psv;

import javax.swing.SwingUtilities;

public class Estacionamento {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FrmVeiculo().setVisible(true));
    }
}
