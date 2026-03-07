import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;

public class TaskComponent extends JPanel implements ActionListener {


    private JCheckBox checkBox;


    private JTextPane taskField;
    private JButton deleteButton;

    private JPanel parentPanel;

    public JTextPane getTaskField() {
        return taskField;
    }

    public TaskComponent(JPanel parentPanel) {
        this.parentPanel = parentPanel;

        taskField = new JTextPane();
        getTaskField().setBorder(BorderFactory.createLineBorder(Color.BLACK));
        taskField.setPreferredSize(CommonConstant.TASKFIELD_SIZE);
        taskField.setContentType("text/html");
        taskField.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                taskField.setBackground(Color.white);
            }

            @Override
            public void focusLost(FocusEvent e) {
                taskField.setBackground(null);

            }
        });

        checkBox = new JCheckBox();
        checkBox.setPreferredSize(CommonConstant.CHECKBOX_SIZE);
        checkBox.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        checkBox.addActionListener(this);


        deleteButton = new JButton("x");
        deleteButton.setPreferredSize(CommonConstant.DELETE_BUTTON_SIZE);
        deleteButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        deleteButton.addActionListener(this);



        add(checkBox);
        add(taskField);
        add(deleteButton);

    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if(checkBox.isSelected()) {
            String taskText = taskField.getText().replaceAll(" <[^>]*>","");
            taskField.setText("<html><s>"+ taskText+"</s></html>");

        } else if (!checkBox.isSelected()) {
            String taskText = taskField.getText().replaceAll(" <[^>]*>","");
            taskField.setText(taskText);

        }if (e.getActionCommand().equals("x")) {
            parentPanel.remove(this);
            parentPanel.repaint();
            parentPanel.revalidate();
        }
    }

}
