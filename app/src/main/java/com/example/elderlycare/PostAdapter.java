package com.example.elderlycare;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class PostAdapter extends BaseAdapter {
    private final Context context;
    private final ArrayList<PostsModel> posts;

    public PostAdapter(Context context, ArrayList<PostsModel> posts) {
        this.context = context;
        this.posts = posts;
    }

    @Override
    public int getCount() {
        return posts.size();
    }

    @Override
    public Object getItem(int position) {
        return posts.get(position);
    }

    @Override
    public long getItemId(int position) {
        return posts.get(position).getId();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.community_adapter, parent, false);
            return convertView;
        }

        PostsModel post = posts.get(position);

        TextView title = convertView.findViewById(R.id.postTitle);
        TextView content = convertView.findViewById(R.id.postContent);
        TextView date = convertView.findViewById(R.id.postDateTime);

        title.setText(post.getTitle());
        content.setText(post.getContent());
        date.setText(post.getDate());

        return convertView;
    }
}