package com.example.fittrackpro.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.fittrackpro.R;
import com.example.fittrackpro.model.Exercise;

import java.util.List;

public class ExerciseAdapter extends RecyclerView.Adapter<ExerciseAdapter.ViewHolder> {

    public interface OnExerciseClickListener {
        void onExerciseClick(Exercise exercise);
    }

    private List<Exercise> exercises;
    private OnExerciseClickListener listener;

    public ExerciseAdapter(List<Exercise> exercises, OnExerciseClickListener listener) {
        this.exercises = exercises;
        this.listener = listener;
    }

    public void setData(List<Exercise> newData) {
        exercises = newData;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ExerciseAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_exercise, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ExerciseAdapter.ViewHolder holder, int position) {
        Exercise ex = exercises.get(position);
        holder.tvName.setText(ex.name);
        holder.tvBodyPart.setText("Muscle : " + ex.bodyPart);
        holder.tvEquipment.setText("Équipement : " + ex.equipment);

        holder.itemView.setOnClickListener(v -> listener.onExerciseClick(ex));
    }

    @Override
    public int getItemCount() {
        return exercises != null ? exercises.size() : 0;
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvBodyPart, tvEquipment;

        public ViewHolder(View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvExerciseName);
            tvBodyPart = itemView.findViewById(R.id.tvBodyPart);
            tvEquipment = itemView.findViewById(R.id.tvEquipment);
        }
    }
}
