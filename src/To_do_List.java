import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class To_do_List extends JFrame implements ActionListener {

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
        bannerLabel.setFont(createFont("LEMONMILK-Light.otf",36f));
        bannerLabel.setBounds((CommonConstant.GUI_SIZE.width - bannerLabel.getPreferredSize().width)/2,15,CommonConstant.BANNER_SIZE.width, CommonConstant.BANNER_SIZE.height);


        taskpanel = new JPanel();
        taskComponentPanel = new JPanel();
        taskComponentPanel.setLayout(new BoxLayout(taskComponentPanel,BoxLayout.Y_AXIS));
        taskpanel.add(taskComponentPanel);

        //add scrolling to the task panel
        JScrollPane scrollPane = new JScrollPane(taskpanel);
        scrollPane.setBounds(8,70,CommonConstant.TASKPANEL_SIZE.width, CommonConstant.TASKPANEL_SIZE.height);
        scrollPane.setBorder(BorderFactory.createLoweredBevelBorder());
        scrollPane.setMaximumSize(CommonConstant.TASKPANEL_SIZE);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        JScrollBar verticalScollBar = scrollPane.getVerticalScrollBar();
        verticalScollBar.setUnitIncrement(20);


        //add Task Button
        JButton addTaskButton = new JButton("Add Task");
        addTaskButton.setFont(createFont("LEMONMILK-Light.otf",18f));
        addTaskButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        addTaskButton.setBounds(-5,CommonConstant.GUI_SIZE.height-88,CommonConstant.ADDTASK_BUTTON_SIZE.width, CommonConstant.ADDTASK_BUTTON_SIZE.height);
        addTaskButton.addActionListener(this);




        //add to frame
        this.getContentPane().add(bannerLabel);
        this.getContentPane().add(scrollPane);
        this.getContentPane().add(addTaskButton);
    }

    private Font createFont(String resourceName, float size) {
        try (var stream = getClass().getClassLoader().getResourceAsStream(resourceName)) {
            if (stream == null) {
                System.out.println("Error: Font resource not found → " + resourceName);
                return new Font("Arial", Font.PLAIN, (int) size); // fallback font
            }
            return Font.createFont(Font.TRUETYPE_FONT, stream).deriveFont(size);
        } catch (Exception e) {
            System.out.println("Error loading font: " + e);
            return new Font("Arial", Font.PLAIN, (int) size); // fallback font
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String command = e.getActionCommand();
        if(command.equalsIgnoreCase("Add Task")){

            TaskComponent taskComponent = new TaskComponent(taskComponentPanel);
            taskComponentPanel.add(taskComponent);

            if (taskComponentPanel.getComponentCount() > 1){
                TaskComponent previousTask = (TaskComponent) taskComponentPanel.getComponent(taskComponentPanel.getComponentCount()-2);
                previousTask.getTaskField().setBackground(null);
            }

            taskComponent.getTaskField().requestFocus();
            repaint();
            revalidate();

        }

    }
}