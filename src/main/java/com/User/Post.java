package com.User;

import java.util.Date;
import com.User.UserDetails;

@SuppressWarnings("unused")
public class Post {
    private int id;
    private String title;
    private String content;
    private Date pdate;
    private UserDetails user;

    // Parameterized constructor
    public Post(int id, String title, String content, Date pdate, UserDetails user) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.pdate = pdate;
        this.user = user;
    }

    // Default constructor with current date
    public Post() {
        this.pdate = new Date();
    }

    // Getters and setters
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getContent() {
        return content;
    }
    public void setContent(String content) {
        this.content = content;
    }
    public Date getPdate() {
        return pdate;
    }
    public void setPdate(Date pdate) {
        this.pdate = pdate;
    }
    public UserDetails getUser() {
        return user;
    }
    public void setUser(UserDetails user) {
        this.user = user;
    }

    @Override
    public String toString() {
        return "Post [id=" + id + ", title=" + title + ", content=" + content + ", pdate=" + pdate + ", user=" + user + "]";
    }
}
