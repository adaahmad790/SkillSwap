package com.example.skillswap;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class StudentAdapter
        extends RecyclerView.Adapter<StudentAdapter.StudentViewHolder> {

    private ArrayList<Student> studentList;

    public StudentAdapter(ArrayList<Student> studentList) {
        this.studentList = studentList;
    }

    @NonNull
    @Override
    public StudentViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_student, parent, false);

        return new StudentViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull StudentViewHolder holder, int position) {

        Student student = studentList.get(position);

        holder.tvStudentName.setText(student.getName());
        holder.tvStudentEmail.setText(student.getEmail());
        holder.tvTeachesSkill.setText(
                "Teaches: " + student.getTeachesSkill());
        holder.tvWantsSkill.setText(
                "Wants: " + student.getWantsSkill());

        // Normal click: Open student profile
        holder.itemView.setOnClickListener(v -> {
            int currentPosition = holder.getAdapterPosition();

            if (currentPosition != RecyclerView.NO_POSITION) {
                openStudentProfile(
                        holder.itemView,
                        studentList.get(currentPosition));
            }
        });

        // Actual Android Context Menu on long press
        holder.itemView.setTag(position);

        ((Activity) holder.itemView.getContext())
                .registerForContextMenu(holder.itemView);

        holder.itemView.setOnLongClickListener(v -> {
            int currentPosition = holder.getAdapterPosition();

            if (currentPosition != RecyclerView.NO_POSITION) {
                v.setTag(currentPosition);
                ((Activity) v.getContext()).openContextMenu(v);
            }

            return true;
        });

        // Three-dot Popup Menu
        holder.btnStudentMore.setOnClickListener(v -> {
            int currentPosition = holder.getAdapterPosition();

            if (currentPosition != RecyclerView.NO_POSITION) {
                showPopupMenu(v, currentPosition);
            }
        });
    }

    private void openStudentProfile(View view, Student student) {

        android.content.Intent intent =
                new android.content.Intent(
                        view.getContext(),
                        StudentProfileActivity.class);

        intent.putExtra("name", student.getName());
        intent.putExtra("email", student.getEmail());
        intent.putExtra("teachSkills", student.getTeachesSkill());
        intent.putExtra("learnSkills", student.getWantsSkill());

        view.getContext().startActivity(intent);
    }

    private void showPopupMenu(View view, int position) {

        PopupMenu popupMenu = new PopupMenu(
                view.getContext(), view);

        MenuInflater inflater = popupMenu.getMenuInflater();

        inflater.inflate(
                R.menu.menu_student_popup,
                popupMenu.getMenu());

        popupMenu.setOnMenuItemClickListener(item -> {

            if (item.getItemId() == R.id.popupViewProfile) {

                openStudentProfile(
                        view,
                        studentList.get(position));

                return true;
            }

            else if (item.getItemId() == R.id.popupSendRequest) {

                Student student = studentList.get(position);

                RequestStorage.saveRequest(
                        view.getContext(),
                        student.getName(),
                        student.getTeachesSkill());

                Toast.makeText(
                        view.getContext(),
                        "Request sent!",
                        Toast.LENGTH_SHORT).show();

                return true;
            }

            else if (item.getItemId() == R.id.popupRemoveStudent) {

                studentList.remove(position);
                notifyItemRemoved(position);
                notifyItemRangeChanged(
                        position, studentList.size());

                Toast.makeText(
                        view.getContext(),
                        "Student removed!",
                        Toast.LENGTH_SHORT).show();

                return true;
            }

            return false;
        });

        popupMenu.show();
    }

    @Override
    public int getItemCount() {
        return studentList.size();
    }

    public static class StudentViewHolder
            extends RecyclerView.ViewHolder {

        TextView tvStudentName;
        TextView tvStudentEmail;
        TextView tvTeachesSkill;
        TextView tvWantsSkill;
        ImageButton btnStudentMore;

        public StudentViewHolder(@NonNull View itemView) {
            super(itemView);

            tvStudentName =
                    itemView.findViewById(R.id.tvStudentName);

            tvStudentEmail =
                    itemView.findViewById(R.id.tvStudentEmail);

            tvTeachesSkill =
                    itemView.findViewById(R.id.tvTeachesSkill);

            tvWantsSkill =
                    itemView.findViewById(R.id.tvWantsSkill);

            btnStudentMore =
                    itemView.findViewById(R.id.btnStudentMore);
        }
    }
}
