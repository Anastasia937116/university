package utils;

import model.Statistics;
import model.Student;
import model.StudyProfile;
import model.University;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.OptionalDouble;
import java.util.stream.Collectors;

public class StatisticsUtil {

    private StatisticsUtil() {} // запрет на создание экземпляра

    public static List<Statistics> generateStatistics(List<Student> students, List<University> universities) {

        List<Statistics> result = new ArrayList<>();

        // Группировка университетов по профилю
        Map<StudyProfile, List<University>> uniByProfile = universities.stream()
                .collect(Collectors.groupingBy(University::getMainProfile));

        for (Map.Entry<StudyProfile, List<University>> entry : uniByProfile.entrySet()) {
            StudyProfile profile = entry.getKey();
            List<University> uniList = entry.getValue();

            // Студенты, которые учатся в этих университетах
            List<Student> studentsInProfile = students.stream()
                    .filter(s -> uniList.stream().anyMatch(u -> u.getId().equals(s.getUniversityId())))
                    .collect(Collectors.toList());

            // Средний балл (Optional, округление BigDecimal)
            OptionalDouble avgOpt = studentsInProfile.stream()
                    .mapToDouble(Student::getAvgExamScore)
                    .average();

            double avgScore = avgOpt.isPresent() ?
                    BigDecimal.valueOf(avgOpt.getAsDouble())
                            .setScale(2, RoundingMode.HALF_UP)
                            .doubleValue()
                    : 0.0;

            List<String> uniNames = uniList.stream()
                    .map(University::getFullName)
                    .collect(Collectors.toList());

            Statistics stat = new Statistics(
                    profile,
                    avgScore,
                    studentsInProfile.size(),
                    uniList.size(),
                    uniNames
            );

            result.add(stat);
        }

        return result;
    }
}