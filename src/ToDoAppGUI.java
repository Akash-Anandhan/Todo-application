import javax.swing.*;
import javax.swing.event.ListSelectionListener;
import javax.swing.event.ListSelectionEvent;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ToDoAppGUI extends JFrame implements ActionListener {
    // GUI Components
    private final DefaultListModel<String> taskListModel;
    private final JList<String> taskList;
    private final JTextField taskInputField;
    private final JButton addButton;
    private final JButton deleteButton;

    public ToDoAppGUI() {
        // 1. Setup JFrame (The main window)
        setTitle("Java Swing To-Do App");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 400);
        setLayout(new BorderLayout(10, 10)); // Use BorderLayout for the main frame

        // 2. Initialize Models and Components
        taskListModel = new DefaultListModel<>();
        taskList = new JList<>(taskListModel);
        taskList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Add scroll bar (Hint 9)
        JScrollPane scrollPane = new JScrollPane(taskList);

        taskInputField = new JTextField(20);
        addButton = new JButton("Add Task");
        deleteButton = new JButton("Delete Selected Task");
        deleteButton.setEnabled(false); // Disable delete until an item is selected

        // 3. Setup Panels and Layouts

        // Panel for input field and Add button (uses FlowLayout by default)
        JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        inputPanel.add(new JLabel("New Task:"));
        inputPanel.add(taskInputField);
        inputPanel.add(addButton);

        // Panel for the Delete button (uses FlowLayout by default)
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.add(deleteButton);

        // 4. Add components to the JFrame
        add(inputPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        // 5. Add Event Listeners (ActionListener for buttons)
        addButton.addActionListener(this);
        deleteButton.addActionListener(this);
        taskInputField.addActionListener(this); // Allows adding task on Enter key

        // Add ListSelectionListener to enable/disable the delete button
        taskList.addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()) {
                    // Enable delete button only if an item is selected
                    deleteButton.setEnabled(!taskList.isSelectionEmpty());
                }
            }
        });

        // Make the window visible and centered
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // 6. Event Handling (Implementation of ActionListener method)
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addButton || e.getSource() == taskInputField) {
            addTask();
        } else if (e.getSource() == deleteButton) {
            deleteTask();
        }
    }

    private void addTask() {
        String task = taskInputField.getText().trim();
        if (!task.isEmpty()) {
            taskListModel.addElement(task);
            taskInputField.setText(""); // Clear input field
        } else {
            JOptionPane.showMessageDialog(this,
                    "Please enter a task description.",
                    "Input Error",
                    JOptionPane.WARNING_MESSAGE);
        }
    }

    private void deleteTask() {
        int selectedIndex = taskList.getSelectedIndex();
        if (selectedIndex != -1) {
            taskListModel.remove(selectedIndex);
        }
    }

    public static void main(String[] args) {
        // Run the GUI creation on the Event Dispatch Thread (Hint 5)
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new ToDoAppGUI();
            }
        });
    }
}