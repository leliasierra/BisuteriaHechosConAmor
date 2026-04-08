package com.evidencia.bisuteriahechosconamor.data.local;

import android.content.Context;
import android.content.SharedPreferences;

import com.evidencia.bisuteriahechosconamor.data.model.Product;
import com.evidencia.bisuteriahechosconamor.data.model.Sale;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class PrefsManager {
    private static final String PREF_NAME = "BisuteriaPrefs";
    private static final String KEY_IS_LOGGED_IN = "isLoggedIn";
    private static final String KEY_USERNAME = "username";
    private static final String KEY_PRODUCTS = "products";
    private static final String KEY_SALES = "sales";
    
    private SharedPreferences sharedPreferences;
    private SharedPreferences.Editor editor;
    private Gson gson;

    public PrefsManager(Context context) {
        sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        editor = sharedPreferences.edit();
        gson = new Gson();
    }

    public void setLoggedIn(boolean isLoggedIn, String username) {
        editor.putBoolean(KEY_IS_LOGGED_IN, isLoggedIn);
        editor.putString(KEY_USERNAME, username);
        editor.apply();
    }

    public boolean isLoggedIn() {
        return sharedPreferences.getBoolean(KEY_IS_LOGGED_IN, false);
    }

    public String getUsername() {
        return sharedPreferences.getString(KEY_USERNAME, "");
    }

    public void logout() {
        editor.remove(KEY_IS_LOGGED_IN);
        editor.remove(KEY_USERNAME);
        editor.apply();
    }

    public void saveProducts(List<Product> products) {
        String json = gson.toJson(products);
        editor.putString(KEY_PRODUCTS, json);
        editor.apply();
    }

    public List<Product> getProducts() {
        String json = sharedPreferences.getString(KEY_PRODUCTS, null);
        if (json == null) return new ArrayList<>();
        Type type = new TypeToken<List<Product>>() {}.getType();
        return gson.fromJson(json, type);
    }

    public void saveSales(List<Sale> sales) {
        String json = gson.toJson(sales);
        editor.putString(KEY_SALES, json);
        editor.apply();
    }

    public List<Sale> getSales() {
        String json = sharedPreferences.getString(KEY_SALES, null);
        if (json == null) return new ArrayList<>();
        Type type = new TypeToken<List<Sale>>() {}.getType();
        return gson.fromJson(json, type);
    }
}
