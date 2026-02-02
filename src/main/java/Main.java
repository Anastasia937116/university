import model.Student;
import model.StudyProfile;
import model.University;

public class Main {
    public static void main(String[] args) {

        University university = new University()
                .setId("U-01")
                .setFullName("Московский государственный университет")
                .setShortName("МГУ")
                .setYearOfFoundation(1755)
                .setMainProfile(StudyProfile.IT);

        Student student = new Student()
                .setFullName("Иванов Иван Иванович")
                .setUniversityId("U-01")
                .setCurrentCourseNumber(3)
                .setAvgExamScore(4.6f);

        System.out.println(university);
        System.out.println("----------------------------------");
        System.out.println(student);

    }
}
