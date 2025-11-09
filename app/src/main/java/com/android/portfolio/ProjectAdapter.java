package com.android.portfolio;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class ProjectAdapter extends RecyclerView.Adapter<ProjectAdapter.ViewHolder> {

    private List<ProjectItem> projectList;
    private List<ProjectItem> fullList; // copy for filtering
    private Context context;

    public ProjectAdapter(List<ProjectItem> projectList, Context context) {
        this.projectList = new ArrayList<>(projectList);
        this.fullList = new ArrayList<>(projectList);
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_project, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ProjectItem item = projectList.get(position);

        holder.tvTitle.setText(item.getTitle());
        holder.tvLanguage.setText(item.getLanguage());
        holder.tvAuthor.setText(item.getAuthor());
        holder.tvGrade.setText(item.getGrade());
        holder.ivProjectImage.setImageResource(item.getImageRes());
    }

    @Override
    public int getItemCount() {
        return projectList.size();
    }

    public void filter(String text) {
        projectList.clear();

        if (text.isEmpty()) {
            projectList.addAll(fullList);
        } else {
            String query = text.toLowerCase();
            for (ProjectItem item : fullList) {
                if (item.getTitle().toLowerCase().contains(query)) {
                    projectList.add(item);
                }
            }
        }
        notifyDataSetChanged();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvLanguage, tvAuthor, tvGrade;
        ImageView ivProjectImage;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tv_title);
            tvLanguage = itemView.findViewById(R.id.tv_language);
            tvAuthor = itemView.findViewById(R.id.tv_author);
            tvGrade = itemView.findViewById(R.id.tv_grade);
            ivProjectImage = itemView.findViewById(R.id.iv_project_image);
        }
    }
}
