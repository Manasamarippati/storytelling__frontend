package com.simats.storytelling;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.ArrayList;

public class CommunityStoryAdapter extends RecyclerView.Adapter<CommunityStoryAdapter.ViewHolder> {

    private final Context context;
    private final ArrayList<CommunityStory> storyList;

    public CommunityStoryAdapter(Context context, ArrayList<CommunityStory> storyList) {
        this.context = context;
        this.storyList = storyList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.list_item_community_story, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        CommunityStory currentStory = storyList.get(position);

        holder.tvStoryTitle.setText(currentStory.getTitle());
        holder.tvAuthorName.setText(currentStory.getAuthor());
        holder.tvLikesCount.setText(String.valueOf(currentStory.getLikes()));
        holder.tvCommentsCount.setText(String.valueOf(currentStory.getComments()));

        Glide.with(context)
                .load(currentStory.getThumbnail())
                .into(holder.ivStoryThumbnail);
    }

    @Override
    public int getItemCount() {
        return storyList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivStoryThumbnail;
        TextView tvStoryTitle;
        TextView tvAuthorName;
        TextView tvLikesCount;
        TextView tvCommentsCount;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivStoryThumbnail = itemView.findViewById(R.id.ivStoryThumbnail);
            tvStoryTitle = itemView.findViewById(R.id.tvStoryTitle);
            tvAuthorName = itemView.findViewById(R.id.tvAuthorName);
            tvLikesCount = itemView.findViewById(R.id.tvLikesCount);
            tvCommentsCount = itemView.findViewById(R.id.tvCommentsCount);
        }
    }
}
