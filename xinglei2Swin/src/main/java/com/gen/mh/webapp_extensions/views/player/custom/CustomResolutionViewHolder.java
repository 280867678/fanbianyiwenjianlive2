package com.gen.mh.webapp_extensions.views.player.custom;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.gen.mh.webapp_extensions.R;

public class CustomResolutionViewHolder extends ViewHolder {
    ImageView imageView;
    TextView textView;

    public CustomResolutionViewHolder(@NonNull View view) {
        super(view);
        this.textView = (TextView) view.findViewById(R.id.tv_player_resolution);
        this.imageView = (ImageView) view.findViewById(R.id.img_tag);
    }
}
