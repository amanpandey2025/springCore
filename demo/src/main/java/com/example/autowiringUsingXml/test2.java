package com.example.autowiringUsingXml;

public class test2 {
    private String course;
    private int year;

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public test2(String course, int year) {
        this.course = course;
        this.year = year;
    }
    public test2(){
        super();
    }

    @Override
    public String toString() {
        return "test2{" +
                "course='" + course + '\'' +
                ", year=" + year +
                '}';
    }
}
