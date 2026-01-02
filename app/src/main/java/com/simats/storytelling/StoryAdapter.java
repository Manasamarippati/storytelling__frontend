package com.simats.storytelling;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.bumptech.glide.Glide;

import java.util.ArrayList;

public class StoryAdapter extends ArrayAdapter<Story> {

    public StoryAdapter(Context context, ArrayList<Story> storyList) {
        super(context, 0, storyList);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        ViewHolder holder;

        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.list_item_story, parent, false);
            holder = new ViewHolder();
            holder.ivStoryThumbnail = convertView.findViewById(R.id.ivStoryThumbnail);
            holder.tvDuration = convertView.findViewById(R.id.tvDuration);
            holder.tvStoryTitle = convertView.findViewById(R.id.tvStoryTitle);
            holder.tvStoryDate = convertView.findViewById(R.id.tvStoryDate);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        Story currentStory = getItem(position);

        if (currentStory != null) {
            Glide.with(getContext()).load(currentStory.getThumbnail()).into(holder.ivStoryThumbnail);
            holder.tvDuration.setText(currentStory.getDuration());
            holder.tvStoryTitle.setText(currentStory.getTitle());
            holder.tvStoryDate.setText(currentStory.getDate());
        }

        return convertView;
    }

    private static class ViewHolder {
        ImageView ivStoryThumbnail;
        TextView tvDuration;
        TextView tvStoryTitle;
        TextView tvStoryDate;
    }
}
