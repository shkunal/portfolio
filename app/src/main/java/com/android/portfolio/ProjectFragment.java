package com.android.portfolio;


import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import java.util.ArrayList;
import java.util.List;

public class ProjectFragment extends Fragment {

    private RecyclerView rv;
    private ProjectAdapter adapter;
    private EditText etSearch;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_projectfragment, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        rv = view.findViewById(R.id.rv_projects);
        etSearch = view.findViewById(R.id.et_search);

        rv.setLayoutManager(new LinearLayoutManager(getContext()));
        List<ProjectItem> projects = getStaticProjects();
        adapter = new ProjectAdapter(projects, getContext());
        rv.setAdapter(adapter);

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                adapter.filter(s.toString());
            }
            @Override public void afterTextChanged(Editable s) {}
        });

    }

    private List<ProjectItem> getStaticProjects() {
        List<ProjectItem> list = new ArrayList<>();

        list.add(new ProjectItem("Kemampuan Merangkum Tulisan", "BAHASA SUNDA", "Oleh Al-Baiqi Samaan", "A", R.drawable.project_img1));
        list.add(new ProjectItem("Basic Android Calculator", "JAVA", "Oleh Kunal Sharma", "A+", R.drawable.project_img2));
        list.add(new ProjectItem("Weather Forecast App", "KOTLIN", "Oleh Riya Patel", "A", R.drawable.project_img3));
        list.add(new ProjectItem("E-Commerce App", "JAVA", "Oleh Arjun Mehta", "A", R.drawable.project_img4));
        list.add(new ProjectItem("Student Attendance System", "JAVA", "Oleh Neha Verma", "A+", R.drawable.project_img5));
        list.add(new ProjectItem("Quiz Master", "KOTLIN", "Oleh Sanya Kapoor", "B+", R.drawable.project_img1));
        list.add(new ProjectItem("Notes Keeper", "JAVA", "Oleh Rohan Singh", "A", R.drawable.project_img2));
        list.add(new ProjectItem("Food Delivery App", "JAVA", "Oleh Priya Nair", "A", R.drawable.project_img3));
        list.add(new ProjectItem("Expense Tracker", "KOTLIN", "Oleh Rahul Jain", "A", R.drawable.project_img4));
        list.add(new ProjectItem("Fitness Tracker", "JAVA", "Oleh Kavya Das", "A+", R.drawable.project_img5));

        return list;
    }

}
