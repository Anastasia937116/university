import comparators.StudentComparator;
import comparators.UniversityComparator;
import model.*;
import utils.ComparatorUtil;
import utils.StatisticsUtil;
import utils.XlsWriter;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {


        homework27_8();
    }




    private static void homeworkHW02(){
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

    private static void homeworkHW02_1(){
        // ---------- Университеты ----------
        List<University> universities = new ArrayList<>();

        universities.add(new University()
                .setId("U-01")
                .setFullName("Московский государственный университет")
                .setShortName("МГУ")
                .setYearOfFoundation(1755)
                .setMainProfile(StudyProfile.IT));

        universities.add(new University()
                .setId("U-02")
                .setFullName("Санкт-Петербургский государственный университет")
                .setShortName("СПбГУ")
                .setYearOfFoundation(1724)
                .setMainProfile(StudyProfile.ECONOMICS));

        universities.add(new University()
                .setId("U-03")
                .setFullName("Первый медицинский университет")
                .setShortName("ПМУ")
                .setYearOfFoundation(1906)
                .setMainProfile(StudyProfile.MEDICINE));


        // ---------- Студенты ----------
        List<Student> students = new ArrayList<>();

        students.add(new Student()
                .setFullName("Иванов Иван Иванович")
                .setUniversityId("U-01")
                .setCurrentCourseNumber(3)
                .setAvgExamScore(4.6f));

        students.add(new Student()
                .setFullName("Петров Пётр Петрович")
                .setUniversityId("U-02")
                .setCurrentCourseNumber(2)
                .setAvgExamScore(4.9f));

        students.add(new Student()
                .setFullName("Сидоров Сидор Сидорович")
                .setUniversityId("U-01")
                .setCurrentCourseNumber(4)
                .setAvgExamScore(4.3f));


        // ---------- Сортировка и вывод студентов ----------
        StudentComparator studentComparator =
                ComparatorUtil.getStudentComparator(StudentComparatorType.AVG_SCORE);

        students.stream()
                .sorted(studentComparator)
                .forEach(System.out::println);


        System.out.println();


        // ---------- Сортировка и вывод университетов ----------
        UniversityComparator universityComparator =
                ComparatorUtil.getUniversityComparator(UniversityComparatorType.FULL_NAME);

        universities.stream()
                .sorted(universityComparator)
                .forEach(System.out::println);
    }




    private static void homework27_8(){
        List<Student> students = new ArrayList<>();

        students.add(new Student()
                .setFullName("Иванов Иван Иванович")
                .setUniversityId("U-01")
                .setCurrentCourseNumber(3)
                .setAvgExamScore(4.6f));

        students.add(new Student()
                .setFullName("Петров Пётр Петрович")
                .setUniversityId("U-02")
                .setCurrentCourseNumber(2)
                .setAvgExamScore(4.9f));

        students.add(new Student()
                .setFullName("Сидоров Сидор Сидорович")
                .setUniversityId("U-01")
                .setCurrentCourseNumber(4)
                .setAvgExamScore(4.3f));

        List<University> universities = new ArrayList<>();

        universities.add(new University()
                .setId("U-01")
                .setFullName("Московский государственный университет")
                .setShortName("МГУ")
                .setYearOfFoundation(1755)
                .setMainProfile(StudyProfile.IT));

        universities.add(new University()
                .setId("U-02")
                .setFullName("Санкт-Петербургский государственный университет")
                .setShortName("СПбГУ")
                .setYearOfFoundation(1724)
                .setMainProfile(StudyProfile.ECONOMICS));

        universities.add(new University()
                .setId("U-03")
                .setFullName("Первый медицинский университет")
                .setShortName("ПМУ")
                .setYearOfFoundation(1906)
                .setMainProfile(StudyProfile.MEDICINE));

        // ---------- Сбор статистики ----------
        List<Statistics> statistics = StatisticsUtil.generateStatistics(students, universities);

        // ---------- Создание XLS ----------
        XlsWriter.writeStatisticsToXls(statistics, "statistics.xlsx");

        System.out.println("Файл создан: statistics.xlsx");
    }



}
