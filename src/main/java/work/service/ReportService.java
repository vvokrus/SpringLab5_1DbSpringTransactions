package work.service;

public interface ReportService {
    public record CourseStatistics(int total,
                                   double averageLength,
                                   double medianaLength){

    }

    CourseStatistics getCourseStatistics();
}
