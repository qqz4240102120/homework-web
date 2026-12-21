/**
 * Article entity: represents wiki article content
* Name: Qiu QuanZhang
 * Student ID: S1580571
 */
package com.bit235.homework_web.model;

import java.time.LocalDate;

public class Article {
    private Integer id;
    private String title;
    private String content;
    private Integer categoryId;
    private LocalDate createDate;

    public Article() {}

    public Article(Integer id, String title, String content, Integer categoryId, LocalDate createDate) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.categoryId = categoryId;
        this.createDate = createDate;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public Integer getCategoryId() { return categoryId; }
    public void setCategoryId(Integer categoryId) { this.categoryId = categoryId; }
    public LocalDate getCreateDate() { return createDate; }
    public void setCreateDate(LocalDate createDate) { this.createDate = createDate; }
}
