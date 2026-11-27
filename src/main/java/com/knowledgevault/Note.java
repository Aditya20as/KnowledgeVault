package com.knowledgevault;

public class Note {

    private int id;
    private String title;
    private String content;
    private String category;
    private boolean favorite;

    public Note(int id, String title, String content,
                String category, boolean favorite) {

        this.id = id;
        this.title = title;
        this.content = content;
        this.category = category;
        this.favorite = favorite;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public String getCategory() {
        return category;
    }

    public boolean isFavorite() {
        return favorite;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setFavorite(boolean favorite) {
        this.favorite = favorite;
    }

    @Override
    public String toString() {
        return title + " [" + category + "]";
    }
}