import java.util.Stack;
import java.util.HashMap;

public class SparseTable {

    private LinkedList students;
    private LinkedList courses;

    // creating hash maps that will store whether if a student's or a course's nodes should be printed before being displayed or not
    // its key is the id of a student or a course and its value is a boolean that answers the question (should we sort its nodes?)
    public static HashMap<Integer, Boolean> student_is_sorted = new HashMap<>();
    public static HashMap<Integer, Boolean> course_is_sorted = new HashMap<>();

    private Stack<Action> undo_st = new Stack<>();
    private Stack<Action> redo_st = new Stack<>();

    // initialize the sparse table

    public SparseTable() {
        students = new LinkedList();
        courses = new LinkedList();
    }


    // redo/undo functions

    public  String undo(){

        if(undo_st.isEmpty())
            return "there is nothing to undo!";

        Action action = undo_st.pop();
        String str = "";


        switch (action.type){
            case Action.operation.addstudent:
                str = removeStudent(action.ID);
                break;

            case Action.operation.addcourse:
                str = removeCourse(action.ID);
                break;

            case Action.operation.removestuddent:
                str = addStudentNode(action.ID);
                break;

            case Action.operation.removecourse:
                str = addCourseNode(action.ID);
                break;

            case Action.operation.enrollstudent:
                str = removeEnrollment(action.studentID, action.courseID);
                break;

            case Action.operation.removeenrollment:
                str = enrollStudent(action.studentID, action.courseID);
                break;
        }

        // to not make the undo function make undo for the function we use to undo the function we want
        // example if the last operation was remove then when undo the undo function use function add
        // so we don't want to push the add function that we used to the undo stack
        undo_st.pop();
        redo_st.push(action);
        return str;

    }


    public String redo(){

        if(redo_st.isEmpty())
            return "there is nothing to redo!";

        Action action = redo_st.pop();
        String str = "";

        switch (action.type) {
            case Action.operation.addstudent:
                str = addStudentNode(action.ID);
                break;

            case Action.operation.addcourse:
                str = addCourseNode(action.ID);
                break;

            case Action.operation.removecourse:
                str = removeCourse(action.ID);
                break;

            case Action.operation.removestuddent:
                str = removeStudent(action.ID);
                break;

            case Action.operation.removeenrollment:
                str = removeEnrollment(action.studentID, action.courseID);
                break;

            case Action.operation.enrollstudent:
                str = enrollStudent(action.studentID, action.courseID);
                break;
        }

        return str;
    }


    public String addStudentNode(int studentId){

        // check if the student not exist and the ID is valid

        boolean found = (students.findNode(students.head,studentId,false) != null || studentId <= 0);


        if (!found){

            // redo/undo

            undo_st.push(new Action(Action.operation.addstudent,studentId));
            redo_st.clear();

            students.addNode(students.head, studentId, false);

            student_is_sorted.put(studentId , false);

            return "The student (" + studentId + ") has been added to the system successfully!";
        }
        else{
            return "The student (" + studentId + ") already exists!";
        }

    }



    public String addCourseNode(int courseId){
        boolean found = (courses.findNode(courses.head, courseId,true) != null || courseId <= 0);

        if (!found){
            courses.addNode(courses.head, courseId,true);

            //undo stack

            undo_st.push(new Action(Action.operation.addcourse,courseId));
            redo_st.clear();

            course_is_sorted.put(courseId , false);

            return "The course (" + courseId + ") has been added to the system successfully!";

        }
        else
            return "The course (" + courseId + ") already exists!";


    }


    public String removeStudent(int studentId){

        Node current = students.findNode(students.head,studentId,false);

        if (current == null){
            return"Student (" + studentId + ") not found";
        }
        else {
            Node student = current;
            current = current.down;

            // remove the node of enrollment of this student

            while (current != null) {
                Node course = courses.findNode(courses.head, current.info2, true);
                Node next = current.down;

                if (current.left != null)
                    current.left.right = current.right;

                if (current.right != null)
                    current.right.left = current.left;

                if (course != null)
                    course.size--;

                current = next;
            }

            // if student = head then remove it and update head
            if (student == students.head){
                students.head = student.right;
                students.head.left = null;
            }

            // if student = tail then remove it and update tail
            if (student == students.tail) {
                students.tail = student.left;
                students.tail.right = null;
            }

            if (student.left != null)
                student.left.right = student.right;

            if (student.right != null)
                student.right.left = student.left;


            // undo stack

            undo_st.push(new Action(Action.operation.removestuddent, studentId));
            redo_st.clear();

            return "The student (" + studentId + ") has been removed from the system successfully!";

        }

    }


    public String removeCourse(int courseId){


        Node current = courses.findNode(courses.head,courseId,true);

        if (current == null)
            return "Course (" + courseId + ") not found";

        else{

            Node course = current;
            current = current.right;

            while (current != null){
                Node student = students.findNode(students.head,current.info,false);
                Node next = current.right;

                if (current.up != null)
                    current.up.down = current.down;
                if (current.down != null)
                    current.down.up = current.up;

                if(student != null)
                    student.size--;

                current = next;
            }

            // if course = head remove it and update head
            if (course == courses.head){
                courses.head = course.down;
                courses.head.up = null;
            }

            // if course = tail remove it and update tail
            if (course == courses.tail){
                courses.tail = course.up;
                courses.tail.down = null;
            }


            if (course.up != null)
                course.up.down = course.down;
            if (course.down != null)
                course.down.up = course.up;



            // undo stack
            undo_st.push(new Action(Action.operation.removecourse,courseId));
            redo_st.clear();

            return "The course (" + courseId + ") has been removed from the system successfully!";

        }



    }


    public String getLastStudentAdded(){
        if (students.tail == null)
            return "No students added!";

        else
            return "The last student's ID is: " + students.tail.info;


    }

    public String getLastCourseAdded(){
        if (courses.tail == null)
            return "No courses were added!";

        else
            return "The last course's ID is: " + courses.tail.info ;

    }


    public String enrollStudent(int studentId, int courseId){

        Node student = students.findNode(students.head,studentId,false);
        Node course = courses.findNode(courses.head,courseId,true);

        if (student == null)
            return "Student (" + studentId + ") not found";

        else if (course == null)
            return "Course (" + courseId + ") not found";

        else if (course.size >= 30)
            return  "The course (" + courseId + ") is full";

        else if(student.size >= 7)
            return "The student (" + studentId + ") can’t enroll in more than 7 courses";


        else {
            if (courses.findNode(course.right, studentId, false) != null)
                return "The student (" + studentId + ") is already enrolled in course (" + courseId + ")";

            Node enrollment = new Node(studentId, courseId);

            student_is_sorted.put(studentId,false);
            course_is_sorted.put(courseId,false);

            if (student.down == null) {
                student.down = enrollment;
                enrollment.up = student;
            }

            else {
                Node temp = student.down;

                while (temp.down != null)
                    temp = temp.down;

                temp.down = enrollment;
                enrollment.up = temp;
            }

            if (course.right == null) {
                course.right = enrollment;
                enrollment.left = course;
            }
            else {
                Node temp = course.right;

                while (temp.right != null)
                    temp = temp.right;

                temp.right = enrollment;
                enrollment.left = temp;
            }


            // undo stack

            undo_st.push(new Action(Action.operation.enrollstudent, studentId, courseId));
            redo_st.clear();

            student.size++;
            course.size++;

            return "The student (" + studentId + ") has been enrolled in course (" + courseId + ") successfully!";
        }
    }


    public String removeEnrollment(int studentId, int courseId){

        Node student = students.findNode(students.head,studentId,false);
        Node course = courses.findNode(courses.head,courseId,true);

        if (student == null){
            return "Student (" + studentId + ") not found";
        }
        else if (course == null){
            return "Course (" + courseId + ") not found";
        }

        Node current = student.down;
        while(current != null && current.info2 != courseId)
            current = current.down;

        if (current == null){
            return"The student (" + studentId + ") is not enrolled in course (" + courseId + ")";
        }
        else{

            if (current.down != null)
                current.down.up = current.up;

            if (current.up != null)
                current.up.down = current.down;

            if (current.left != null)
                current.left.right = current.right;

            if (current.right != null)
                current.right.left = current.left;


            // undo stack

            undo_st.push(new Action(Action.operation.removeenrollment,studentId,courseId));
            redo_st.clear();

            student.size--;
            course.size--;

            return "The student’s (" + studentId + ") enrollment in the course (" + courseId + ") has been cancelled.";

        }
    }


    private int[] getIDS(Node node, boolean ver){

        int[] arr = new int[node.size];

        Node current;
        int i = 0;

        if (ver) {
            current = node.down;

            while (current != null) {
                arr[i] = current.info2;
                current = current.down;
                i++;
            }

        }
        else {
            current = node.right;

            while (current != null) {
                arr[i] = current.info;
                current = current.right;
                i++;
            }
        }

        return arr;
    }

    public String listCoursesByStudent(int studentId){
        Node student = students.findNode(students.head,studentId,false);


        if (student == null)
            return "Student not found!";

        else if (student.down == null)
            return "Student is not enrolled in any course!";

        else {

            int[] arr = getIDS(student, true);

            if (SparseTable.student_is_sorted.get(studentId))
                mergeSort(arr);

            String str = "";
            for (int id : arr) {

                str += "* " + id + '\n';
            }

            return "Courses enrolled by student " + studentId + ":\n" + str;

        }
    }


    public String listStudentsByCourse(int courseID){
        Node course = courses.findNode(courses.head, courseID, true);

        if (course == null)
            return "Course not found";

        else if (course.right== null)
            return "No students enrolled in this course";

        else {

            int[] arr = getIDS(course, false);

            if (SparseTable.course_is_sorted.get(courseID))
                mergeSort(arr);

            String str = "";

            for (int i = 0; i < arr.length; i++) {

                str += "* " + arr[i] + '\n';
            }

            return "Students Enrolled in course " + courseID + ":\n" + str;

        }
    }

    public String isFullCourse(int courseID){
        Node course = courses.findNode(courses.head,courseID,true);

        if (course == null)
            return "Course not found!";

        else if (course.size == 30)
            return "The Course (" + courseID + ") is FULL.";

        else {
            return "The Course (" + courseID + ") is NOT FULL. \n\n(The Course has " + course.size + " students)";
        }

    }

    public String isNormalStudent(int studentId){
        Node student = students.findNode(students.head,studentId,false);

        if (student == null)
            return "Student not found";

        else if (student.size >= 2 && student.size <= 7)
            return "The Student (" + studentId + ") is Normal";

        else{
            return "The Student (" + studentId + ") is Not Normal"+'\n'+
                    "The Student (" + studentId + ") has " + student.size + " courses";
        }
    }

    public String allCourses(){
        if (courses.head == null)
            return "There is no courses!";

        else{
            String str="All the added courses:\n";

            Node current = courses.head;

            while (current != null){

                str += "* " + Integer.toString(current.info) + '\n';

                current = current.down;
            }

            return str;
        }
    }

    public String allStudents(){
        if (students.head == null)
            return "There is no students!";

        else{
            String str = "All the added students:\n";

            Node current = students.head;

            while (current != null){

                str += "* " + Integer.toString(current.info) + '\n';

                current = current.right;
            }

            return str;
        }
    }

    private static void mergeSort(int[] arr) {
        int length = arr.length;
        if (length <= 1) return;

        int mid = length / 2;
        int[] left_arr = new int[mid];
        int[] right_arr = new int[length - mid];

        int l = 0, r = 0;

        for (int i = 0; i < length; i++) {
            if (i < mid) {
                left_arr[l] = arr[i];
                l++;
            } else {
                right_arr[r] = arr[i];
                r++;
            }
        }

        mergeSort(left_arr);
        mergeSort(right_arr);
        merge(left_arr, right_arr, arr);
    }

    private static void merge(int[] left_arr, int[] right_arr, int[] arr) {
        int left_size = left_arr.length;
        int right_size = right_arr.length;
        int c = 0, i = 0, j = 0;

        while (i < left_size && j < right_size) {
            if (left_arr[i] < right_arr[j]) {
                arr[c] = left_arr[i];
                i++;
            } else {
                arr[c] = right_arr[j];
                j++;
            }
            c++;
        }

        while (i < left_size) {
            arr[c] = left_arr[i];
            i++;
            c++;
        }

        while (j < right_size) {
            arr[c] = right_arr[j];
            j++;
            c++;
        }
    }


}
