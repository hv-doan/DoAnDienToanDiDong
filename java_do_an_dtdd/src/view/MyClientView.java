package view;

import controller.MyClientController;

import javax.swing.*;
import java.awt.*;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class MyClientView extends JFrame {
    private Socket socket;
    private BufferedReader br;
    private PrintWriter pw;
    private JTextField jTextField_ClientIp;
    private JTextField jTextField_ClientPort;
    private JTextArea jTextArea_NoiDungChat;
    private JTextField jTextField_TinNhan;

    public MyClientView(){
        this.init();
    }

    private void init() {
        this.setTitle("Client");
        this.setSize(520, 600);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout());

        Font font = new Font("Times New Roman", Font.PLAIN, 16);

        MyClientController myClientController = new MyClientController(this);

        JPanel jPanel_KetNoi = new JPanel(new GridLayout(1, 5));
        JLabel jLabel_ClientIp = new JLabel("Client Ip:", JLabel.CENTER);
        jLabel_ClientIp.setFont(font);
        jTextField_ClientIp = new JTextField();
        jTextField_ClientIp.setFont(font);
        JLabel jLabel_ClientPort = new JLabel("Client Port:", JLabel.CENTER);
        jLabel_ClientPort.setFont(font);
        jTextField_ClientPort = new JTextField();
        jTextField_ClientPort.setFont(font);
        JButton jButton_KetNoi = new JButton("Kết nối");
        jButton_KetNoi.setFont(font);
        jButton_KetNoi.addActionListener(myClientController);
        jPanel_KetNoi.add(jLabel_ClientIp);
        jPanel_KetNoi.add(jTextField_ClientIp);
        jPanel_KetNoi.add(jLabel_ClientPort);
        jPanel_KetNoi.add(jTextField_ClientPort);
        jPanel_KetNoi.add(jButton_KetNoi);

        JPanel jPanel_NoiDungChat = new JPanel(new BorderLayout());
        jTextArea_NoiDungChat = new JTextArea();
        jTextArea_NoiDungChat.setFont(font);
        JScrollPane jScrollPane_NoiDungChat = new JScrollPane(jTextArea_NoiDungChat);
        jScrollPane_NoiDungChat.setFont(font);
        jPanel_NoiDungChat.add(jScrollPane_NoiDungChat, BorderLayout.CENTER);

        JPanel jPanel_GuiTinNhan = new JPanel(new GridLayout(1, 2));
        jTextField_TinNhan = new JTextField();
        jTextField_TinNhan.setFont(font);
        JButton jButton_Gui = new JButton("Gửi");
        jButton_Gui.setFont(font);
        jButton_Gui.addActionListener(myClientController);
        jPanel_GuiTinNhan.add(jTextField_TinNhan);
        jPanel_GuiTinNhan.add(jButton_Gui);

        this.add(jPanel_KetNoi, BorderLayout.NORTH);
        this.add(jPanel_NoiDungChat, BorderLayout.CENTER);
        this.add(jPanel_GuiTinNhan, BorderLayout.SOUTH);

        this.setVisible(true);
    }

    public static void main(String[] args) {
        try{
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            new MyClientView();
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public void ketNoi() {
        try{
            String ip = this.jTextField_ClientIp.getText();
            int port = Integer.valueOf(this.jTextField_ClientPort.getText());
            this.socket = new Socket(ip, port);
            JOptionPane.showMessageDialog(this,
                                                "Đã kết nối với Server: "+port,
                                                       "Thông báo",
                                                            JOptionPane.PLAIN_MESSAGE);
            this.br = new BufferedReader(new InputStreamReader(this.socket.getInputStream()));
            this.pw = new PrintWriter(this.socket.getOutputStream());
            new Thread(()->{
                try{
                    while (true){
                        String message = this.br.readLine();
                        this.jTextArea_NoiDungChat.append("\n"+message);
                    }
                }catch (Exception e){

                }
            }).start();
        }catch (Exception e){

        }
    }

    public void guiTinNhan() {
        try {
            String message = this.jTextField_TinNhan.getText();
            this.pw.println("Client: "+message);
            this.pw.flush();
            this.jTextArea_NoiDungChat.append("\nClient: "+message);
            this.jTextField_TinNhan.setText("");
        }catch (Exception e){

        }
    }
}
