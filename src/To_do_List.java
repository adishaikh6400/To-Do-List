import javax.swing.*;

public class To_do_List extends JFrame {
    public To_do_List(){
        super("To Do List Application");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setPreferredSize(CommonConstant.GUI_SIZE);
        pack();
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(null);

        addGuiComponents();
    }
    private void addGuiComponents(){
        JLabel bannerLabel = new JLabel("To Do List");
    }
}