package com.shubham.kafkademo.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Course {

    @JsonProperty("courseId")
    private String courseId;

    @JsonProperty("title")
    private String title;

    @JsonProperty("trainer")
    private String trainer;

    @JsonProperty("price")
    private double price;


    public Course(){}

    @Override
    public String toString() {
        return "Course{" +
                "courseId='" + courseId + '\'' +
                ", title='" + title + '\'' +
                ", trainer='" + trainer + '\'' +
                ", price=" + price +
                '}';
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public String getTrainer() {
        return trainer;
    }

    public void setTrainer(String trainer) {
        this.trainer = trainer;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
