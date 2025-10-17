package com.example.fittrackpro.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.fittrackpro.R;
import com.example.fittrackpro.database.TrainingSession;

import java.util.List;

public class TrainingAdapter extends RecyclerView.Adapter<TrainingAdapter.ViewHolder> {

    private List<TrainingSession> sessionList;

    public TrainingAdapter(List<TrainingSession> sessionList) {
        this.sessionList = sessionList;
    }

    public void updateData(List<TrainingSession> newList) {
        sessionList = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public TrainingAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_training, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TrainingAdapter.ViewHolder holder, int position) {
        TrainingSession session = sessionList.get(position);
        holder.tvDate.setText("Date : " + session.date);
        holder.tvType.setText("Type : " + session.type);
        holder.tvDetails.setText("Durée : " + session.duration + " km | Pas : " + session.steps);
        holder.tvDetails.setText("Durée : " + session.duration + " min | Exercice : " + session.exerciseName);

    }

    @Override
    public int getItemCount() {
        return sessionList != null ? sessionList.size() : 0;
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvDate, tvType, tvDetails;

        ViewHolder(View itemView) {
            super(itemView);
            tvDate = itemView.findViewById(R.id.tvDate);
            tvType = itemView.findViewById(R.id.tvType);
            tvDetails = itemView.findViewById(R.id.tvDetails);
        }
    }
}
