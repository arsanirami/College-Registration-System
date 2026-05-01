public class Tests {
    public static void main(String[] args) {

       SparseTable st = new SparseTable();


        System.out.println("Adding Students");
       for (int i = 1; i <= 3; i++) {
           st.addStudentNode(i+100);
       }
        System.out.println();

        System.out.println("Adding Courses");
       for (int i = 1; i <= 3; i++) {
           st.addCourseNode(i+200);
       }
       System.out.println();

        System.out.println("Enrolling Students");
        for(int i = 1; i<=3; i++){
            for(int j=1;j<=3;j++){
                st.enrollStudent(i+100,j+200);
            }
        }
        System.out.println();


       // st.addCourseNode(244);

        st.listCoursesByStudent(103);
        st.undo();
        st.listCoursesByStudent(103);
        st.redo();
        //st.undo();
        System.out.println("************************");
        st.listCoursesByStudent(103);

        st.removeEnrollment(103,203);
        st.listCoursesByStudent(103);
        st.undo();

        st.removeCourse(203);
        st.listCoursesByStudent(101);

        st.undo();
        st.listCoursesByStudent(101);


    }
}
