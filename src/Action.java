class Action {

    // this make constant action in the Action class

    enum operation { addstudent,removestuddent,addcourse,removecourse,
    enrollstudent,removeenrollment}

    operation type;
    int studentID;
    int courseID;
    int ID;

    // if the Action is enrollment or remove enrollment
    public Action(operation type, int studentID, int courseID) {
        this.type = type;
        this.studentID = studentID;
        this.courseID = courseID;
    }

    public Action(operation type, int ID) {
        this.type = type;
        this.ID = ID;
    }


}
