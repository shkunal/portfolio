package com.android.portfolio;

public class ProjectItem {
    private String title;
    private String language;
    private String author;
    private String grade;
    private int imageRes;

    public ProjectItem(String title, String language, String author, String grade, int imageRes) {
        this.title = title;
        this.language = language;
        this.author = author;
        this.grade = grade;
        this.imageRes = imageRes;
    }

    public String getTitle() { return title; }
    public String getLanguage() { return language; }
    public String getAuthor() { return author; }
    public String getGrade() { return grade; }
    public int getImageRes() { return imageRes; }
}
