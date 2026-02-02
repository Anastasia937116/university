package utils;

import comparators.*;
import model.StudentComparatorType;
import model.UniversityComparatorType;

public final class ComparatorUtil {

    private ComparatorUtil() {
    }

    public static StudentComparator getStudentComparator(StudentComparatorType type) {
        switch (type) {
            case FULL_NAME:
                return new StudentFullNameComparator();
            case UNIVERSITY_ID:
                return new StudentUniversityIdComparator();
            case COURSE:
                return new StudentCourseComparator();
            case AVG_SCORE:
                return new StudentAvgScoreComparator();
            default:
                throw new IllegalArgumentException("Unknown StudentComparatorType");
        }
    }

    public static UniversityComparator getUniversityComparator(UniversityComparatorType type) {
        switch (type) {
            case FULL_NAME:
                return new UniversityFullNameComparator();
            case YEAR:
                return new UniversityYearComparator();
            default:
                throw new IllegalArgumentException("Unknown UniversityComparatorType");
        }
    }
}