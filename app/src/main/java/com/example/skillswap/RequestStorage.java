package com.example.skillswap;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;

public class RequestStorage {

    private static final String PREF_NAME = "SkillSwapRequests";
    private static final String KEY_REQUESTS = "requests";

    public static void saveRequest(
            Context context,
            String studentName,
            String skillName) {

        SharedPreferences prefs = context.getSharedPreferences(
                PREF_NAME, Context.MODE_PRIVATE);

        String savedData = prefs.getString(KEY_REQUESTS, "[]");

        try {
            JSONArray requests = new JSONArray(savedData);

            JSONObject newRequest = new JSONObject();
            newRequest.put("studentName", studentName);
            newRequest.put("skillName", skillName);
            newRequest.put("status", "Pending");

            requests.put(newRequest);

            prefs.edit()
                    .putString(KEY_REQUESTS, requests.toString())
                    .apply();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static ArrayList<String> getRequests(Context context) {

        ArrayList<String> requestList = new ArrayList<>();

        SharedPreferences prefs = context.getSharedPreferences(
                PREF_NAME, Context.MODE_PRIVATE);

        String savedData = prefs.getString(KEY_REQUESTS, "[]");

        try {
            JSONArray requests = new JSONArray(savedData);

            for (int i = 0; i < requests.length(); i++) {

                JSONObject request = requests.getJSONObject(i);

                String name = request.getString("studentName");
                String skill = request.getString("skillName");
                String status = request.getString("status");

                requestList.add(
                        name + " - " + skill + " - " + status
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return requestList;
    }
}
