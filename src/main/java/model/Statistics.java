package model;

import java.util.List;

public class Statistics {
    private StudyProfile profile;
    private double avgScore;
    private int studentCount;
    private int universityCount;
    private List<String> universityNames;

    public Statistics() {}

    public Statistics(StudyProfile profile, double avgScore, int studentCount,
                      int universityCount, List<String> universityNames) {
        this.profile = profile;
        this.avgScore = avgScore;
        this.studentCount = studentCount;
        this.universityCount = universityCount;
        this.universityNames = universityNames;
    }

    public StudyProfile getProfile() { return profile; }
    public void setProfile(StudyProfile profile) { this.profile = profile; }

    public double getAvgScore() { return avgScore; }
    public void setAvgScore(double avgScore) { this.avgScore = avgScore; }

    public int getStudentCount() { return studentCount; }
    public void setStudentCount(int studentCount) { this.studentCount = studentCount; }

    public int getUniversityCount() { return universityCount; }
    public void setUniversityCount(int universityCount) { this.universityCount = universityCount; }

    public List<String> getUniversityNames() { return universityNames; }
    public void setUniversityNames(List<String> universityNames) { this.universityNames = universityNames; }

    @Override
    public String toString() {
        return "Statistics{" +
                "profile=" + profile +
                ", avgScore=" + avgScore +
                ", studentCount=" + studentCount +
                ", universityCount=" + universityCount +
                ", universityNames=" + universityNames +
                '}';
    }
}