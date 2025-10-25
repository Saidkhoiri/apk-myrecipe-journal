package com.example.resepku.data;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "favorites")
public class FavoriteMeal {

    @PrimaryKey(autoGenerate = true)
    public int uid;

    @ColumnInfo(name = "idMeal")
    private String idMeal;

    @ColumnInfo(name = "title")
    private String title;

    @ColumnInfo(name = "thumbUrl")
    private String thumbUrl;

    @ColumnInfo(name = "category")
    private String category;

    @ColumnInfo(name = "rating")
    private float rating; // ⭐ rating (0–5)

    public FavoriteMeal(String idMeal, String title, String thumbUrl, String category) {
        this.idMeal = idMeal;
        this.title = title;
        this.thumbUrl = thumbUrl;
        this.category = category;
        this.rating = 0f;
    }

    // Getters
    public int getUid() {
        return uid;
    }

    public String getIdMeal() {
        return idMeal;
    }

    public String getTitle() {
        return title;
    }

    public String getThumbUrl() {
        return thumbUrl;
    }

    public String getCategory() {
        return category;
    }

    public float getRating() {
        return rating;
    }

    // Setters
    public void setUid(int uid) {
        this.uid = uid;
    }

    public void setIdMeal(String idMeal) {
        this.idMeal = idMeal;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setThumbUrl(String thumbUrl) {
        this.thumbUrl = thumbUrl;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setRating(float rating) {
        this.rating = rating;
    }
}
