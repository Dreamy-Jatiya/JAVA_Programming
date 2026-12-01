// WAP to demonstrate abstract class and abstract method
// by implementing different types of exams in Java.

abstract class ExamDU {
    String examName;

    // Concrete method
    void dispExamNm(String examName) {
        this.examName = examName;
        System.out.println("ExamName:" + examName);
    }

    // Abstract method (method without body)
    abstract void dispResult();
}

// Child class extending abstract class
class MCQExam extends ExamDU {

    // Implementing abstract method
    @Override
    void dispResult() {
        System.out.println("MCQ exam gives Grade");
    }
}

// Child class extending MCQExam
class MCQchild extends MCQExam {}

// Another child class extending abstract class
class PracticalExm extends ExamDU {

    // Implementing abstract method
    @Override
    void dispResult() {
        System.out.println("Practical exam gives Percentage");
    }
}

public class AbstractDemoA1 {
    public static void main(String[] args) {

        // Cannot create an object of an abstract class
        // ExamDU e = new ExamDU();

        // Dynamic Method Dispatch
        // ExamDU e = new MCQExam();

        MCQExam m = new MCQExam();
        PracticalExm p = new PracticalExm();

        m.dispExamNm("MCQ");
        p.dispExamNm("Practical");

        m.dispResult();
        p.dispResult();
    }
}