package controller;

import view.MyServerView;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MyServerController implements ActionListener {
    private MyServerView myServerView;

    public MyServerController(MyServerView myServerView) {
        this.myServerView = myServerView;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String button = e.getActionCommand();
        if (button.equals("Tạo Server")){
            this.myServerView.taoServer();
        } else if (button.equals("Gửi")) {
            this.myServerView.guiTinNhan();
        }
    }
}
