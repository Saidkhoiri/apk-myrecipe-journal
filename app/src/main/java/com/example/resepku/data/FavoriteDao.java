package com.example.resepku.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface FavoriteDao {

    @Query("SELECT * FROM favorites ORDER BY uid DESC")
    LiveData<List<FavoriteMeal>> getAllLive();

    @Query("SELECT * FROM favorites ORDER BY uid DESC")
    List<FavoriteMeal> getAll();

    @Query("SELECT * FROM favorites ORDER BY uid DESC")
    List<FavoriteMeal> getAllNow();

    @Query("SELECT * FROM favorites WHERE idMeal = :id LIMIT 1")
    FavoriteMeal findById(String id);

    @Insert
    void insert(FavoriteMeal meal);

    @Delete
    void delete(FavoriteMeal meal);

    @Query("DELETE FROM favorites")
    void clearAll();

    @Query("SELECT COUNT(*) FROM favorites")
    LiveData<Integer> getFavoriteCount();

    // --- Ambil kategori favorit terbanyak ---
    @Query("SELECT category FROM favorites GROUP BY category ORDER BY COUNT(*) DESC LIMIT 1")
    LiveData<String> getMostFavoriteCategory();

    // versi sinkron (langsung return String, bukan LiveData)
    @Query("SELECT category FROM favorites GROUP BY category ORDER BY COUNT(*) DESC LIMIT 1")
    String getMostFavoriteCategoryNow();
}
