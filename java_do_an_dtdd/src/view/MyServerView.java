package view;

import controller.MyServerController;

import javax.swing.*;
import java.awt.*;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class MyServerView extends JFrame {
    private ServerSocket serverSocket;
    private Socket clientSocket;
    private BufferedReader br;
    private PrintWriter pw;
    private JTextField jTextField_ServerIp;
    private JTextField jTextField_ServerPort;
    private JTextArea jTextArea_NoiDungChat;
    private JTextField jTextField_TinNhan;

    public MyServerView(){
        this.init();
    }

    private void init() {
        this.setTitle("Server");
        this.setSize(520, 600);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout());

        Font font = new Font("Times New Roman", Font.PLAIN, 16);

        MyServerController myServerController = new MyServerController(this);

        JPanel jPanel_TaoServer = new JPanel(new GridLayout(1, 5));
        JLabel jLabel_ServerIp = new JLabel("Server Ip:", JLabel.CENTER);
        jLabel_ServerIp.setFont(font);
        jTextField_ServerIp = new JTextField();
        jTextField_ServerIp.setFont(font);
        JLabel jLabel_ServerPort = new JLabel("Server Port:", JLabel.CENTER);
        jLabel_ServerPort.setFont(font);
        jTextField_ServerPort = new JTextField();
        jTextField_ServerPort.setFont(font);
        JButton jButton_TaoServer = new JButton("Tạo Server");
        jButton_TaoServer.setFont(font);
        jButton_TaoServer.addActionListener(myServerController);
        jPanel_TaoServer.add(jLabel_ServerIp);
        jPanel_TaoServer.add(jTextField_ServerIp);
        jPanel_TaoServer.add(jLabel_ServerPort);
        jPanel_TaoServer.add(jTextField_ServerPort);
        jPanel_TaoServer.add(jButton_TaoServer);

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
        jButton_Gui.addActionListener(myServerController);
        jPanel_GuiTinNhan.add(jTextField_TinNhan);
        jPanel_GuiTinNhan.add(jButton_Gui);

        this.add(jPanel_TaoServer, BorderLayout.NORTH);
        this.add(jPanel_NoiDungChat, BorderLayout.CENTER);
        this.add(jPanel_GuiTinNhan, BorderLayout.SOUTH);

        this.setVisible(true);
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            new MyServerView();
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public void taoServer() {
        try{
            int port = Integer.valueOf(this.jTextField_ServerPort.getText());
            this.serverSocket = new ServerSocket(port);
            this.clientSocket = this.serverSocket.accept();
            JOptionPane.showMessageDialog(this,
                                                "Đã kết nối với client: "+port,
                                                    "Thông báo",
                                                        JOptionPane.PLAIN_MESSAGE);
            this.br = new BufferedReader(new InputStreamReader(this.clientSocket.getInputStream()));
            this.pw = new PrintWriter(this.clientSocket.getOutputStream());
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
        try{
            String message = this.jTextField_TinNhan.getText();
            this.pw.println("Server: "+message);
            this.pw.flush();
            this.jTextArea_NoiDungChat.append("\nServer: "+message);
            this.jTextField_TinNhan.setText("");
        }catch (Exception e){

        }
    }
}
