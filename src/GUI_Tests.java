import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GUI_Tests {

        public static void createGUI() {

                // creating the window

                JFrame frame = new JFrame("CRS GUI");
                frame.setSize(600, 680);
                frame.setLocationRelativeTo(null); // centers the window
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // exits the program after the user closes the program's window


                // creating the main content area

                JPanel mainPanel = new JPanel();
                mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
                mainPanel.setBackground(new Color(239, 236, 233));
                mainPanel.add(Box.createVerticalStrut(20)); // adds some vertical spacing between each row


                // making the title

                JLabel title = new JLabel("College Registration System");
                title.setFont(new Font("Arial", Font.BOLD, 22));
                title.setBorder(BorderFactory.createEmptyBorder(2, 5, 2, 5)); // adding some padding

                JPanel titlePanel = new JPanel(new BorderLayout());

                titlePanel.setBorder(new LineBorder(Color.BLACK, 2, true));
                titlePanel.setBackground(new Color(217, 217, 217));
                titlePanel.add(title, BorderLayout.CENTER);

                // I made another panel because BoxLayout makes the panel take the whole size of the row it's in
                // so if I add the titlePanel directly to the mainPanel it'll be stretched to fill the whole row
                // by putting it in titleSection and centering it in it and then adding the titleSection to the mainPanel
                // I made the titlePanel appear centered in the row
                // Note: JPanel uses FlowLayout.Center by default so I don't really need to specify a layout manager
                JPanel titleSection = new JPanel();

                // this makes the titleSection's background have the same color as the mainPanel's background (otherwise the row will have a white background)
                titleSection.setOpaque(false);

                titleSection.add(titlePanel);
                mainPanel.add(titleSection);

                mainPanel.add(Box.createVerticalStrut(15)); // adds some vertical space

                // creating the radio buttons

                JLabel label1 = new JLabel("Which list to you want to use: ");

                JRadioButton studentRadio = new JRadioButton("Students");
                JRadioButton courseRadio = new JRadioButton("Courses");
                studentRadio.setSelected(true); // makes the student's radio button selected by default

                Font biggerFont = new Font("SansSerif", Font.PLAIN, 15); // those are settings to make a font appear a bit bigger than the default font size

                label1.setFont(biggerFont);
                studentRadio.setFont(biggerFont);
                courseRadio.setFont(biggerFont);

                // making a button group for the radio buttons to only allow one of them to be selected

                ButtonGroup radioButtons = new ButtonGroup();
                radioButtons.add(studentRadio);
                radioButtons.add(courseRadio);

                JPanel radioSection = new JPanel();
                radioSection.setOpaque(false);

                radioSection.add(label1);
                radioSection.add(studentRadio);
                radioSection.add(courseRadio);

                mainPanel.add(radioSection);

                mainPanel.add(Box.createVerticalStrut(25)); // adds some vertical space


                // creating the ID text field and the add and remove buttons

                JLabel label2 = new JLabel("Enter an ID");
                label2.setFont(biggerFont);

                JTextField idTextField = new JTextField(8);
                idTextField.setFont(biggerFont);

                JButton addButton = new JButton("Add");
                setButtonAppearance(addButton);

                JButton removeButton = new JButton("Remove");
                setButtonAppearance(removeButton);

                JPanel addRemoveSection = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 0));
                addRemoveSection.setOpaque(false);

                addRemoveSection.add(label2);
                addRemoveSection.add(idTextField);
                addRemoveSection.add(addButton);
                addRemoveSection.add(removeButton);

                mainPanel.add(addRemoveSection);


                mainPanel.add(Box.createVerticalStrut(25)); // adds some vertical space
                mainPanel.add(createSeparator());                  // adding a separator
                mainPanel.add(Box.createVerticalStrut(20));


                // creating the enrollment section

                JLabel label3 = new JLabel("Enter an ID for a student and a course:");

                JTextField enrollStudentID = new JTextField(6);
                JTextField enrollCourseID = new JTextField(6);

                label3.setFont(biggerFont);
                enrollStudentID.setFont(biggerFont);
                enrollCourseID.setFont(biggerFont);

                // this is a panel for the label and the 2 text fields
                JPanel enrollmentFieldsSection = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 0));
                enrollmentFieldsSection.setOpaque(false);

                enrollmentFieldsSection.add(label3);
                enrollmentFieldsSection.add(enrollStudentID);
                enrollmentFieldsSection.add(enrollCourseID);

                mainPanel.add(enrollmentFieldsSection);
                mainPanel.add(Box.createVerticalStrut(10));


                JButton enrollButton = new JButton("Enroll");
                setButtonAppearance(enrollButton);

                JButton removeEnrollmentButton = new JButton("Remove Enrollment");
                setButtonAppearance(removeEnrollmentButton);

                // this is a panel for the enrollment buttons
                JPanel enrollmentButtonsSection = new JPanel(new FlowLayout(FlowLayout.CENTER, 60, 0));
                enrollmentButtonsSection.setOpaque(false);

                enrollmentButtonsSection.add(enrollButton);
                enrollmentButtonsSection.add(removeEnrollmentButton);

                // adding some padding
                enrollmentButtonsSection.setBorder(BorderFactory.createEmptyBorder(10, 50, 10, 0));

                mainPanel.add(enrollmentButtonsSection);


                // creating the extra utilities

                JButton sortButton = new JButton("Sort By ID");
                setButtonAppearance(sortButton);

                JButton undoButton = new JButton("Undo");
                JButton redoButton = new JButton("Redo");
                setButtonAppearance(undoButton);
                setButtonAppearance(redoButton);

                // making a separate panels for the sort, undo and redo buttons to be able to put them at the EAST and WEST of the BorderLayout
                // since it can only put one component at the direction and it stretch the buttons if not putted in a separate panel (easy fix for the sort button)

                JPanel sortButtonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
                sortButtonPanel.setOpaque(false);
                sortButtonPanel.add(sortButton);


                JPanel undoRedoPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
                undoRedoPanel.setOpaque(false);
                undoRedoPanel.add(undoButton);
                undoRedoPanel.add(redoButton);


                JPanel extrasSection = new JPanel(new BorderLayout());
                extrasSection.setOpaque(false);

                extrasSection.add(sortButtonPanel, BorderLayout.WEST);
                extrasSection.add(undoRedoPanel, BorderLayout.EAST);

                extrasSection.setBorder(BorderFactory.createEmptyBorder(15, 35, 0, 15));

                mainPanel.add(extrasSection);

                mainPanel.add(Box.createVerticalStrut(30));
                mainPanel.add(createSeparator());    // adding a separator
                mainPanel.add(Box.createVerticalStrut(20));


                // creating the display section

                String[] displayChoices = {"Choose What To Display", "Last Added Student", "Last Added Course", "Students By a Course", "Courses By a Student", "All Students", "All Courses", "Actions History"};
                JComboBox<String> displayMenu = new JComboBox<>(displayChoices);
                displayMenu.setFont(biggerFont);


                JLabel label5 = new JLabel("Enter an ID if needed");
                label5.setFont(biggerFont);

                JTextField displayIdField = new JTextField(8);
                displayIdField.setFont(biggerFont);


                // making a panel for the display components that are on the left

                JPanel displaySection1 = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 10));
                displaySection1.setOpaque(false);

                displaySection1.setPreferredSize(new Dimension(220, 300));

                displaySection1.add(Box.createVerticalStrut(50));
                displaySection1.add(displayMenu);
                displaySection1.add(label5);
                displaySection1.add(displayIdField);


                // making a panel for the display components that are on the right
                JPanel displaySection2 = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 10));
                displaySection2.setOpaque(false);

                displaySection2.setPreferredSize(new Dimension(245, 300));

                // creating a text area
                JTextArea textArea = new JTextArea(7, 20);

                textArea.setEditable(false);     // makes the text area "read only"
                textArea.setLineWrap(true);      // enables line wrapping to avoid horizontal scrolling
                textArea.setWrapStyleWord(true); // ensures that line wrapping won't separate a word

                // making the textarea scrollable by adding it into a scroll pane
                JScrollPane displayArea = new JScrollPane(textArea);
                displayArea.setFont(biggerFont);

                displaySection2.add(displayArea);

                JButton displayButton = new JButton("Display");
                setButtonAppearance(displayButton);

                displayButton.setMaximumSize(displayButton.getPreferredSize());
                displaySection2.add(displayButton);


                // making the panel to contain the two panels that contain the display components (the left and right)
                JPanel displaySections = new JPanel(new BorderLayout());
                displaySections.setOpaque(false);

                displaySections.add(displaySection1, BorderLayout.WEST);
                displaySections.add(displaySection2, BorderLayout.EAST);

                displaySections.setBorder(BorderFactory.createEmptyBorder(0, 30, 0, 50));

                mainPanel.add(displaySections);




                addButton.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                                textArea.append(idTextField.getText() + " " + studentRadio.getActionCommand() + '\n');
                        }
                });



                // adding the main panel to the window
                frame.setContentPane(mainPanel);

                // Show the window
                frame.setVisible(true);

        }

        private static void setButtonAppearance(JButton button) {
                button.setBackground(new Color(44, 44, 44));
                button.setForeground(Color.WHITE); // sets the text color to white
                button.setFocusPainted(false);     // Disables the border highlight that shows up when a button is clicked
                button.setBorderPainted(false);    // removes a weird border like thing that is painted around buttons

                // makes the button's font appear a bit bigger than the default font size
                button.setFont(new Font("SansSerif", Font.PLAIN, 15));
        }


        private static JPanel createSeparator() {
                JSeparator separator = new JSeparator(SwingConstants.HORIZONTAL);
                separator.setPreferredSize(new Dimension(350, 10));

                // making a panel that has a layout manager that respects the separator's size to add the separator to
                // because otherwise (if added directly to the main panel) the separator will just be stretched to match the width of the entire window
                JPanel separatorPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));

                separatorPanel.add(separator);
                separatorPanel.setOpaque(false);

                return separatorPanel;
        }

}



// for adding margins
//panel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15)); // top, left, bottom, right










// // scrapped idea for making the user choose the IDs instead of manually writing them (went for the simpler alternative)
// String[] studentIDs = {"123456", "234567", "345678"};
// JComboBox<String> studentIdMenu = new JComboBox<>(studentIDs);

// String[] courseIDs = {"654321", "765432", "876543"};
// JComboBox<String> courseIdMenu = new JComboBox<>(courseIDs);

// panel.add(studentIdMenu);
// panel.add(courseIdMenu);

