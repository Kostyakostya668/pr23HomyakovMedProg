package com.example.pr23homyakov;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class OnboardAdapter extends RecyclerView.Adapter<OnboardAdapter.OnboardViewHolder> {

    private final String[] titles = {"Анализы", "Уведомления", "Мониторинг"};
    private final String[] descriptions = {
            "Экспресс сбор и получение проб",
            "Вы быстро узнаете о результатах",
            "Наши врачи всегда наблюдают\nза вашими показателями здоровья"
    };

    private final int[] images = {
            R.drawable.onboard_1,
            R.drawable.onboard_2,
            R.drawable.onboard_3
    };

    private final OnSkipClickListener listener;

    public OnboardAdapter(OnSkipClickListener listener) {
        this.listener = listener;

    }

    @NonNull
    @Override
    public OnboardViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.onboard_page, parent, false);
        return new OnboardViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull OnboardViewHolder holder, int position) {
        holder.titleText.setText(titles[position]);
        holder.descriptionText.setText(descriptions[position]);
        holder.onboardImage.setImageResource(images[position]);

        if (position == 2) {
            holder.skipText.setText("Завершить");
        } else {
            holder.skipText.setText("Пропустить");
        }

        holder.dot1.setBackgroundResource(position == 0 ? R.drawable.dot_active : R.drawable.dot_inactive);
        holder.dot2.setBackgroundResource(position == 1 ? R.drawable.dot_active : R.drawable.dot_inactive);
        holder.dot3.setBackgroundResource(position == 2 ? R.drawable.dot_active : R.drawable.dot_inactive);

        holder.skipText.setOnClickListener(v -> listener.onSkipClick());
    }

    @Override
    public int getItemCount() {
        return titles.length;
    }

    static class OnboardViewHolder extends RecyclerView.ViewHolder {

        TextView skipText, titleText, descriptionText, dot1, dot2, dot3;
        ImageView onboardImage;

        public OnboardViewHolder(@NonNull View itemView) {
            super(itemView);
            skipText = itemView.findViewById(R.id.skipText);
            titleText = itemView.findViewById(R.id.titleText);
            descriptionText = itemView.findViewById(R.id.descriptionText);
            dot1 = itemView.findViewById(R.id.dot1);
            dot2 = itemView.findViewById(R.id.dot2);
            dot3 = itemView.findViewById(R.id.dot3);
            onboardImage = itemView.findViewById(R.id.onboardImage);
        }
    }

    public interface OnSkipClickListener {
        void onSkipClick();
    }
}
