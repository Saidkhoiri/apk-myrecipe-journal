package com.example.resepku.network;

import com.example.resepku.network.model.MealsResponse;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface ApiService {
    @GET("search.php")
    Call<MealsResponse> searchMeals(@Query("s") String query);
    @GET("lookup.php")
    Call<MealsResponse> lookupMeal(@Query("i") String id);

}
