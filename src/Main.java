import java.util.ArrayList;
import java.util.Scanner;

abstract  class  Person {
    protected  String name;
    protected  int age;

    Person(String name,int age) {
        this.name = name;
        this.age = age;
    }
    abstract  void  displayInfo();
}
class Student extends Person{
    private  int studentId;
    private  String department;
    Student(String name , int age ,int studentId , String department){
        super(name,age);
        this.studentId=studentId;
        this.department=department;
    }
public  int getStudentId(){
        return  studentId;
}
public void setStudentId(int studentId){
        this.studentId = studentId;
}
final void  university() {
        System.out.println("unversity: class point universty");
}

@Override
    void  displayInfo(){
        System.out.println("student Information");
        System.out.println("Name:" + name);
        System.out.println("Age: "+ age);
        System.out.println("student ID: "+ studentId);
        System.out.println("Department: " + department);
    }
}
class GraduateStudent extends Student {
    private String researchTopic;

    GraduateStudent(String name, int age, int studentId, String depaetment, String researchTopic) {
        super(name, age, studentId, depaetment);
        this.researchTopic = researchTopic;
    }

    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("Reserch Topic: " + researchTopic);
    }
}

class phDstudent extends  GraduateStudent{
    private  String thesisTitle;
    phDstudent(String name, int age,int studentId,String department, String researchTopic,String thisisTitle){
        super(name,age,studentId,department,researchTopic);
        this.thesisTitle=thisisTitle;
    }
    @Override
void  displayInfo() {
        super.displayInfo();
        System.out.println("Thesis Title:" + thesisTitle);
    }
    }
    class ClassPonit {
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            ArrayList student = new ArrayList();
            while (true) {
                System.out.println("   ");
                System.out.println("1.Add student");
                System.out.println("2. Add graduate student");
                System.out.println("3. Add phD student");
                System.out.println("4. Add Display All student");
                System.out.println("5. Exit");
                System.out.println("Enter Choice: ");
                try {
                    int choice = input.nextInt();
                    input.nextLine();
                    if (choice == 1) {
                        System.out.println("Enter Name: ");
                        String name = input.nextLine();

                        System.out.println("Enter Age: ");
                        int age = input.nextInt();

                        System.out.println("Enter ID:");
                        int id = input.nextInt();
                        input.nextLine();

                        System.out.println("Enter Department: ");
                        String dept = input.nextLine();

                        Student s1 = new Student(name, age, id, dept);
                        student.add(s1);
                        System.out.println("Student Added");
                    }
                    else if (choice == 2) {
                        System.out.println("Enter Name: ");
                        String gName = input.nextLine();

                        System.out.println("Enter Age: ");
                        int gAge = input.nextInt();

                        System.out.println("Enter ID: ");
                        int gID = input.nextInt();
                        input.nextLine();

                        System.out.println("Enter Department: ");
                        String gDept = input.nextLine();

                        System.out.println("Enter Research Topic: ");
                        String topic = input.nextLine();

                        Student gStudent = new GraduateStudent(gName, gAge, gID, gDept, topic);

                        ArrayList students = new ArrayList();
                        students.add(gStudent);
                        System.out.println("graduate student added");
                    }
                    else if (choice == 3) {
                        System.out.println("Enter Name: ");
                        String pName = input.nextLine();

                        System.out.println("Enter Age: ");
                        int pAge = input.nextInt();

                        System.out.println("Enter ID: ");
                        int pID = input.nextInt();
                        input.nextLine();

                        System.out.println("Enter Department: ");
                        String pDept = input.nextLine();

                        System.out.println("Enter Research Topic: ");
                        String pTopic = input.nextLine();

                        System.out.println("Enter Thesis Title: ");
                        String thesis = input.nextLine();

                        Student phdStudent = new phDstudent(pName, pAge, pID, pDept, pTopic, thesis);
                        ArrayList Student = new ArrayList();
                        student.add(phdStudent);
                        System.out.println("phd student added");
                    } else if (choice == 4) {
                        if (student.isEmpty()) {
                            System.out.println("no student found");
                        } else {
                            for (int i = 0; i < student.size(); i++) {
                                Student st = (Student) student.get(i);
                                st.displayInfo();
                                st.university();
                                if (st instanceof GraduateStudent) ;
                                System.out.println("this is a graduate student");
                            }
                        }
                    } else if (choice == 5) {
                        System.out.println("program ended");
                        System.exit(0);
                    } else {
                        System.out.println("invalid choice");
                    }
                } catch (Exception e) {
                    System.out.println("invalid input pls try again");
                    input.nextLine();
                }
            }
        }
    }
