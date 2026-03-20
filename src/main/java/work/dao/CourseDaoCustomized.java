package work.dao;

public interface CourseDaoCustomized {
    public static record AverageMediana(double average, double median) {}
    double medianLength();
    double averageLength();
    AverageMediana getAverageAndMedianLength();
}
