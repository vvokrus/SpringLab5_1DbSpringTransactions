package work.dao;

import jakarta.persistence.*;

@Entity
@Table(name="courses")
public class Course {
    private int id;
    private String title;
    private int length;
    private String description;

    public Course() {}
    public Course(int id, String title, int length, String description) {
        this.id = id;
        this.title = title;
        this.length = length;
        this.description = description;
    }

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="id")
    public int getId() {
        return id;
    }

    @Column(name="title")
    public String getTitle() {
        return title;
    }

    @Column(name="length")
    public int getLength() {
        return length;
    }

    @Column(name="description")
    public String getDescription() {
        return description;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setLength(int length) {
        this.length = length;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return String.format("%-3d %-50s %4d", getId(), getTitle(), getLength());
    }
}
