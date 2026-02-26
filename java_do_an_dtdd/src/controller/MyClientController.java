package controller;

import view.MyClientView;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MyClientController implements ActionListener {
    private MyClientView myClientView;

    public MyClientController(MyClientView myClientView) {
        this.myClientView = myClientView;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String button = e.getActionCommand();
        if (button.equals("Kết nối")){
            this.myClientView.ketNoi();
        } else if (button.equals("Gửi")) {
            this.myClientView.guiTinNhan();
        }
    }
}
