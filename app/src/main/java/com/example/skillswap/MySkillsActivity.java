package com.example.skillswap;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Arrays;

public class MySkillsActivity extends AppCompatActivity {

    CheckBox teachProgramming, teachDesign;
    CheckBox teachPhotography, teachLanguages;

    CheckBox learnProgramming, learnDesign;
    CheckBox learnPhotography, learnLanguages;

    Button btnSaveSkills;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_skills);

        teachProgramming = findViewById(R.id.teachProgramming);
        teachDesign = findViewById(R.id.teachDesign);
        teachPhotography = findViewById(R.id.teachPhotography);
        teachLanguages = findViewById(R.id.teachLanguages);

        learnProgramming = findViewById(R.id.learnProgramming);
        learnDesign = findViewById(R.id.learnDesign);
        learnPhotography = findViewById(R.id.learnPhotography);
        learnLanguages = findViewById(R.id.learnLanguages);

        btnSaveSkills = findViewById(R.id.btnSaveSkills);

        // Load previously saved selections
        loadSavedSkills();

        btnSaveSkills.setOnClickListener(v -> saveSkills());
    }

    private void loadSavedSkills() {

        String teach = UserStorage.getTeachSkills(this);
        String learn = UserStorage.getLearnSkills(this);

        ArrayList<String> teachList = new ArrayList<>(
                Arrays.asList(teach.split("\\n"))
        );

        ArrayList<String> learnList = new ArrayList<>(
                Arrays.asList(learn.split("\\n"))
        );

        teachProgramming.setChecked(
                teachList.contains("Programming"));

        teachDesign.setChecked(
                teachList.contains("Graphic Design"));

        teachPhotography.setChecked(
                teachList.contains("Photography"));

        teachLanguages.setChecked(
                teachList.contains("Languages"));

        learnProgramming.setChecked(
                learnList.contains("Programming"));

        learnDesign.setChecked(
                learnList.contains("Graphic Design"));

        learnPhotography.setChecked(
                learnList.contains("Photography"));

        learnLanguages.setChecked(
                learnList.contains("Languages"));
    }

    private void saveSkills() {

        ArrayList<String> teachList = new ArrayList<>();
        ArrayList<String> learnList = new ArrayList<>();

        if (teachProgramming.isChecked())
            teachList.add("Programming");

        if (teachDesign.isChecked())
            teachList.add("Graphic Design");

        if (teachPhotography.isChecked())
            teachList.add("Photography");

        if (teachLanguages.isChecked())
            teachList.add("Languages");

        if (learnProgramming.isChecked())
            learnList.add("Programming");

        if (learnDesign.isChecked())
            learnList.add("Graphic Design");

        if (learnPhotography.isChecked())
            learnList.add("Photography");

        if (learnLanguages.isChecked())
            learnList.add("Languages");

        String teach = String.join("\n", teachList);
        String learn = String.join("\n", learnList);

        UserStorage.saveSkills(this, teach, learn);

        Toast.makeText(this,
                "Your skills have been saved!",
                Toast.LENGTH_SHORT).show();
    }
}
