package com.example.skillswap;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class FindPartnersActivity extends AppCompatActivity {

    Button btnAliRequest, btnSaraRequest;
    RecyclerView rvStudents;

    ArrayList<Student> studentList;
    StudentAdapter studentAdapter;

    int selectedPosition = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_find_partners);

        btnAliRequest = findViewById(R.id.btnAliRequest);
        btnSaraRequest = findViewById(R.id.btnSaraRequest);

        btnAliRequest.setOnClickListener(v -> {
            RequestStorage.saveRequest(
                    this, "Ali Ahmed", "Programming");

            Toast.makeText(this,
                    "Request sent to Ali Ahmed!",
                    Toast.LENGTH_SHORT).show();
        });

        btnSaraRequest.setOnClickListener(v -> {
            RequestStorage.saveRequest(
                    this, "Sara Khan", "Photography");

            Toast.makeText(this,
                    "Request sent to Sara Khan!",
                    Toast.LENGTH_SHORT).show();
        });

        rvStudents = findViewById(R.id.rvStudents);

        studentList = new ArrayList<>();

        studentList.add(new Student(
                "Ali Ahmed", "ali@gmail.com",
                "Programming", "Graphic Design"));

        studentList.add(new Student(
                "Sara Khan", "sara@gmail.com",
                "Photography", "Languages"));

        studentList.add(new Student(
                "Ahmed Raza", "ahmed@gmail.com",
                "Graphic Design", "Programming"));

        studentList.add(new Student(
                "Ayesha Malik", "ayesha@gmail.com",
                "Languages", "Photography"));

        studentAdapter = new StudentAdapter(studentList);

        rvStudents.setLayoutManager(
                new LinearLayoutManager(this));

        rvStudents.setAdapter(studentAdapter);

    }

    // Create Actual Context Menu
    @Override
    public void onCreateContextMenu(
            ContextMenu menu,
            View view,
            ContextMenu.ContextMenuInfo menuInfo) {

        super.onCreateContextMenu(menu, view, menuInfo);

        selectedPosition = (int) view.getTag();

        menu.setHeaderTitle("Student Options");

        menu.add(0, 1, 0, "View Profile");
        menu.add(0, 2, 1, "Send Request");
        menu.add(0, 3, 2, "Remove Student");
    }

    // Handle Context Menu Clicks
    @Override
    public boolean onContextItemSelected(MenuItem item) {

        if (selectedPosition < 0 ||
                selectedPosition >= studentList.size()) {
            return super.onContextItemSelected(item);
        }

        Student student = studentList.get(selectedPosition);

        if (item.getItemId() == 1) {

            android.content.Intent intent =
                    new android.content.Intent(
                            this,
                            StudentProfileActivity.class);

            intent.putExtra("name", student.getName());
            intent.putExtra("email", student.getEmail());
            intent.putExtra("teachSkills",
                    student.getTeachesSkill());
            intent.putExtra("learnSkills",
                    student.getWantsSkill());

            startActivity(intent);
            return true;
        }

        else if (item.getItemId() == 2) {

            RequestStorage.saveRequest(
                    this,
                    student.getName(),
                    student.getTeachesSkill());

            Toast.makeText(this,
                    "Request sent!",
                    Toast.LENGTH_SHORT).show();

            return true;
        }

        else if (item.getItemId() == 3) {

            studentList.remove(selectedPosition);
            studentAdapter.notifyItemRemoved(selectedPosition);

            Toast.makeText(this,
                    "Student removed!",
                    Toast.LENGTH_SHORT).show();

            return true;
        }

        return super.onContextItemSelected(item);
    }
}
