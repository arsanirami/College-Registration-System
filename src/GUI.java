import javax.swing.*; // the main gui library
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import com.formdev.flatlaf.FlatIntelliJLaf; // for the theme

public class GUI {

    public static void main(String[] args) {

        // setting a theme to the GUI (doesn't work in vs code)
        FlatIntelliJLaf.setup();

        // scheduling the creation of the GUI on the EDT (here I used a lambda function to pass the runnable method)
        SwingUtilities.invokeLater(() -> createGUI());

        // for running the testing file
        // SwingUtilities.invokeLater(() -> GUI_Tests.createAndShowGUI());
    }


    public static void createGUI() {

        // creating the window

        JFrame frame = new JFrame("CRS GUI");             // creating the GUI's window and setting it's title
        frame.setSize(600, 680);                  // setting the dimensions of the GUI's window
        frame.setLocationRelativeTo(null);                    // centers the window
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // exits the program after the user closes the program's window
        frame.setResizable(false);                            // disables window resizing since the design is static and made only for the used dimensions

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
        studentRadio.setActionCommand("students");

        JRadioButton courseRadio = new JRadioButton("Courses");
        courseRadio.setActionCommand("courses");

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

        JTextField sortID = new JTextField(8);
        sortID.setFont(biggerFont);

        JButton undoButton = new JButton("Undo");
        JButton redoButton = new JButton("Redo");
        setButtonAppearance(undoButton);
        setButtonAppearance(redoButton);

        // making a separate panels for the sort, undo and redo buttons to be able to put them at the EAST and WEST of the BorderLayout
        // since it can only put one component at the direction and it stretch the buttons if not putted in a separate panel (easy fix for the sort button)

        JPanel sortButtonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        sortButtonPanel.setOpaque(false);
        sortButtonPanel.add(sortButton);
        sortButtonPanel.add(Box.createHorizontalStrut(10));
        sortButtonPanel.add(sortID);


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

        String[] displayChoices = {"Choose What To Display",
                                   "Students By a Course",
                                   "Courses By a Student",
                                   "Last Added Student",
                                   "Last Added Course",
                                   "Is Normal Student",
                                   "Is Full Course",
                                   "All Courses",
                                   "All Students"};

        JComboBox<String> displayMenu = new JComboBox<>(displayChoices);
        displayMenu.setFont(biggerFont);


        JLabel label5 = new JLabel("Enter an ID if needed");
        label5.setFont(biggerFont);

        JTextField displayIdField = new JTextField(8);
        displayIdField.setFont(biggerFont);


        // making a panel for the display components that are on the left

        JPanel displaySection1 = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 10));
        displaySection1.setOpaque(false);

        // giving the displaySection1 panel a fixed size to ensure that the components will wrap and appear stacked ontop of each other
        displaySection1.setPreferredSize(new Dimension(220, 300));

        displaySection1.add(Box.createVerticalStrut(50));
        displaySection1.add(displayMenu);
        displaySection1.add(label5);
        displaySection1.add(displayIdField);


        // making a panel for the display components that are on the right
        JPanel displaySection2 = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 10));
        displaySection2.setOpaque(false);

        displaySection2.setPreferredSize(new Dimension(265, 300));

        // creating a text area
        JTextArea textArea = new JTextArea(7, 23);

//        System.out.println(textArea.getPreferredSize());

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


        // adding the main panel to the window
        frame.setContentPane(mainPanel);

        // making the GUI's window visible
        frame.setVisible(true);

// --------------------------------------------------------------------------------------------------------------------

        // The Back End:

        // logic of the add button

        SparseTable sparse = new SparseTable();

        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                int id = getIDFromField(idTextField);

                String temp = radioButtons.getSelection().getActionCommand();
                // if there was a valid id in the text field
                if (id != -1) {
                    // this is a pop up message

                    // writing a message in the text area
                    if(temp.equals("students")){
                        JOptionPane.showMessageDialog(mainPanel, sparse.addStudentNode(id), "Add Student", JOptionPane.PLAIN_MESSAGE);
                    }
                    else{
                        JOptionPane.showMessageDialog(mainPanel, sparse.addCourseNode(id), "Add Course", JOptionPane.PLAIN_MESSAGE);
                    }
                    //textArea.append("The inputted " + temp + " ID: " + id + '\n');
                }

            }
        });


        // the logic of the remove button
        removeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                int id = getIDFromField(idTextField);
                String temp = radioButtons.getSelection().getActionCommand();
                // if there was a valid id in the text field

                if (id != -1) {
                    if(temp.equals("students")){
                        JOptionPane.showMessageDialog(mainPanel, sparse.removeStudent(id), "Remove Student", JOptionPane.PLAIN_MESSAGE);
                    }
                    else{
                        JOptionPane.showMessageDialog(mainPanel, sparse.removeCourse(id), "Remove Course", JOptionPane.PLAIN_MESSAGE);

                    }

                }
            }
        });


        // the logic of the enroll button
        enrollButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                int studentId = getIDFromField(enrollStudentID);
                // only continuing if a valid student ID was inputted in the filed
                if (studentId == -1)
                    return;

                int courseId = getIDFromField(enrollCourseID); // -1 means that no ID was inputted
                if (courseId == -1)
                    return;

                // this is a pop up message
                JOptionPane.showMessageDialog(mainPanel, sparse.enrollStudent(studentId,courseId), "Enroll Student", JOptionPane.PLAIN_MESSAGE);

                // writing a message in the text area
                //textArea.append("The Inputted student ID: " + studentId + '\n');
               // textArea.append("The Inputted course ID: " + courseId + "\n\n");
            }
        });


        // the logic of the remove enrollment button
        removeEnrollmentButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                int studentId = getIDFromField(enrollStudentID);
                if (studentId == -1)
                    return;

                int courseId = getIDFromField(enrollCourseID); // -1 means that no ID was inputted
                if (courseId == -1)
                    return;

                // this is a pop up message
                JOptionPane.showMessageDialog(mainPanel, sparse.removeEnrollment(studentId,courseId), "Remove Enrollment", JOptionPane.PLAIN_MESSAGE);

            }
        });


        // the logic of the sort button
        sortButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                int id = getIDFromField(sortID);

                if (id != -1) {
                    // this shows a message that asks the user whether if they want to sort a student's list or a course's list
                    // if the user chose student then 'choice' will have 0, if they chose course then it'll have 1
                    String[] options = {"Student", "Course"};
                    int choice = JOptionPane.showOptionDialog(null,
                            "What do you want to sort?",
                            "Choose",
                            JOptionPane.DEFAULT_OPTION,   // this means that I'll make my own options
                            JOptionPane.QUESTION_MESSAGE, // the dialogue type
                            null,                         // no icon
                            options,                      // the options array
                            null);                        // no default selection

                    // setting the value in the corresponding hash map to true when the button is pressed
                    if(choice == 0)
                        SparseTable.student_is_sorted.put(id, true);

                    else
                        SparseTable.course_is_sorted.put(id, true);


//                    JOptionPane.showMessageDialog(mainPanel, "The Sort button was pressed!", "Sort", JOptionPane.PLAIN_MESSAGE);
                }

            }
        });


        // the logic of the undo button
        undoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(mainPanel, sparse.undo(), "Undo", JOptionPane.PLAIN_MESSAGE);
            }
        });


        // the logic of the remove button
        redoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(mainPanel, sparse.redo(), "Redo", JOptionPane.PLAIN_MESSAGE);
            }
        });


        // the logic of the display button
        displayButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                textArea.setText(""); // clearing the text area

                // getting the selected display option from the display menu
                String displayOption = (String) displayMenu.getSelectedItem();

                int displayID = -1;

                if (displayOption.equals("Is Full Course") || displayOption.equals("Is Normal Student") || displayOption.equals("Students By a Course") || displayOption.equals("Courses By a Student"))
                {
                    displayID = getIDFromField(displayIdField);

                    if (displayID == -1) return;
                }

                // Running the chosen display option's corresponding method and updating the text area with the output
                switch (displayOption) {

                    case "Courses By a Student":
                        textArea.append(sparse.listCoursesByStudent(displayID));
                        break;

                    case "Students By a Course":
                        textArea.append(sparse.listStudentsByCourse(displayID));
                        break;

                    case "Last Added Course":
                        textArea.append(sparse.getLastCourseAdded());
                        break;

                    case "Last Added Student":
                        textArea.append(sparse.getLastStudentAdded());
                        break;

                    case "All Courses":
                        textArea.append(sparse.allCourses());
                        break;

                    case "All Students":
                        textArea.append(sparse.allStudents());
                        break;

                    case "Is Normal Student":
                        textArea.append(sparse.isNormalStudent(displayID));
                        break;

                    case "Is Full Course":
                        textArea.append(sparse.isFullCourse(displayID));
                        break;

                    // if the user left the menu on the first option (which is an invalid option since it's only a message)
                    default:
                        JOptionPane.showMessageDialog(mainPanel, "Please choose a display option", "Choice Error", JOptionPane.ERROR_MESSAGE);
                        break;

                }
               // textArea.append("The selected display option is:\n" + displayOption + '\n');

                // int displayID = getIDFromField(displayIdField); // uncomment when needed
            }
        });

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

    // this method checks if a text field has only numeric characters in it and if so returns the inputted ID else it returns -1
    private static int getIDFromField (JTextField field) {
        String input = field.getText();

//        field.setText(""); // clearing the text field

        boolean isNumeric = true;

        if (!input.isEmpty()) {

            for (int i = 0; i < input.length(); i++)
            {
                if (!Character.isDigit(input.charAt(i))) // if the character is not a digit
                {
                    isNumeric = false;
                    break;
                }
            }

        }
        else {
            JOptionPane.showMessageDialog(null, "Please enter an ID!", "Input Error", JOptionPane.WARNING_MESSAGE);
            return -1;
        }

        if (isNumeric && !input.equals("0"))
            // return the number from the text field after converting it from a string to an int
            return Integer.parseInt(input);

        else {
            JOptionPane.showMessageDialog(null, "Please enter only positive numbers!", "Input Error", JOptionPane.WARNING_MESSAGE);
            return -1;
        }

    }

}



//---------------------------------------------------------------------------------------------------------------------------------------------------------------------
//                                                                               Draft

// // To clear the window (if you have multiple pages)

// method 1: replacing the old content panel with a new one (this won't delete the old panel)
//                frame.setContentPane(newContentPanel);

// method 2: delete everything in the content panel
//                frame.getContentPane().removeAll();

// refreshing the gui (use for both methods)
//                frame.revalidate();
//                frame.repaint();





// // scrapped idea for making the user choose the IDs instead of manually writing them (went for the simpler alternative)

// String[] studentIDs = {"123456", "234567", "345678"};
// JComboBox<String> studentIdMenu = new JComboBox<>(studentIDs);

// String[] courseIDs = {"654321", "765432", "876543"};
// JComboBox<String> courseIdMenu = new JComboBox<>(courseIDs);

// panel.add(studentIdMenu);
// panel.add(courseIdMenu);


