import javax.swing.*;

public class To_do_List extends JFrame {

    //Task Panel will act as a container for the taskComponentPanel
    //taskComponentPanel will store all the TaskComponents.

    private JPanel taskpanel, taskComponentPanel;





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
        bannerLabel.setBounds((CommonConstant.GUI_SIZE.width - bannerLabel.getPreferredSize().width)/2,15,CommonConstant.BANNER_SIZE.width, CommonConstant.BANNER_SIZE.height);


        taskpanel = new JPanel();
        taskComponentPanel = new JPanel();
        taskComponentPanel.setLayout(new BoxLayout(taskComponentPanel,BoxLayout.Y_AXIS));
        taskpanel.add(taskComponentPanel);

        //add scrolling to the task panel
        JScrollPane scrollPane = new JScrollPane(taskpanel);
        scrollPane.setBounds(8,70,CommonConstant.TASKPANEL_SIZE.width, CommonConstant.TASKPANEL_SIZE.height);
        scrollPane.setMaximumSize(CommonConstant.TASKPANEL_SIZE);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);


        //add Task Button
        JButton addTaskButton = new JButton("Add Task");
        addTaskButton.setBounds(-5,CommonConstant.GUI_SIZE.height-88,CommonConstant.ADDTASK_BUTTON_SIZE.width, CommonConstant.ADDTASK_BUTTON_SIZE.height);





        //add to frame
        this.getContentPane().add(bannerLabel);
        this.getContentPane().add(scrollPane);
        this.getContentPane().add(addTaskButton);
    }
}