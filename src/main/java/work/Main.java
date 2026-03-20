package work;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import work.dao.Course;
import work.dao.CourseDao;
import work.dao.CourseDaoConfig;
import work.dao.CourseDaoCustomized;
import work.service.ReportConfig;
import work.service.ReportService;

import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        try(AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(CourseDaoConfig.class, ReportConfig.class))
        {
            CourseDao dao = context.getBean(CourseDao.class);



//            Course webAsp = dao.findById(7);
//            System.out.println(webAsp);


//
//            webAsp.setTitle("ASP.NET Core MVC1");
//            dao.update(webAsp);
//
//            Course course = new Course();
//            course.setTitle("SPRING. Base2");
//            course.setDescription("SPRING BASE2");
//            course.setLength(40);
//
//            dao.save(course);

//            System.out.println(dao.findByTitle("SPRING. Base"));
//            System.out.println(dao.findByTitle("web"));

//            Optional<Course> cs = dao.findById(2);
//            cs.ifPresent(System.out::println);
//
//            for (Course courses : dao.findAll()) {
//                System.out.println(courses);
//            }

//            dao.delete(10);

//            dao.changeCourseLength(40,48);
//                        for (Course courses : dao.findAll()) {
//                System.out.println(courses);
//            }
            System.out.println(dao.averageLength());
            System.out.println(dao.medianLength());

            CourseDaoCustomized.AverageMediana r = dao.getAverageAndMedianLength();

            System.out.printf("Average course length: %.4f\n", r.average());
            System.out.printf("Mediana course length: %.4f\n", r.median());




//            for(Course c : dao.findShortCourses(30)) {
//                System.out.println(c);
//            }







        }
    }
}