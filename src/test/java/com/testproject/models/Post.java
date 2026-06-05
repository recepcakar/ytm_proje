package com.testproject.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Post {

    private Integer id;
    private Integer userId;
    private String  title;
    private String  body;

    public Post() {}

    public Post(Integer userId, String title, String body) {
        this.userId = userId;
        this.title  = title;
        this.body   = body;
    }

    public Integer getId()               { return id; }
    public void    setId(Integer id)     { this.id = id; }
    public Integer getUserId()           { return userId; }
    public void    setUserId(Integer u)  { this.userId = u; }
    public String  getTitle()            { return title; }
    public void    setTitle(String t)    { this.title = t; }
    public String  getBody()             { return body; }
    public void    setBody(String b)     { this.body = b; }

    @Override
    public String toString() {
        return "Post{id=" + id + ", userId=" + userId +
                ", title='" + title + "', body='" + body + "'}";
    }
}