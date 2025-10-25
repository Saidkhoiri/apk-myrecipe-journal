package com.example.resepku.data;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(
        entities = {User.class, FavoriteMeal.class, History.class},
        version = 3,
        exportSchema = false
)
public abstract class AppDatabase extends RoomDatabase {
    public abstract UserDao userDao();
    public abstract FavoriteDao favoriteDao();
    public abstract HistoryDao historyDao();

    private static AppDatabase INSTANCE;

    public static synchronized AppDatabase get(Context ctx){
        if (INSTANCE == null){
            INSTANCE = Room.databaseBuilder(ctx.getApplicationContext(),
                            AppDatabase.class, "resepku.db")
                    .allowMainThreadQueries()
                    .fallbackToDestructiveMigration() // biar ga error kalo upgrade versi
                    .build();
        }
        return INSTANCE;
    }
}
