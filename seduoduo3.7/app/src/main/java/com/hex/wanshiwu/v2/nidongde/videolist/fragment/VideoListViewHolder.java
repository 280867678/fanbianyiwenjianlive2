package com.hex.wanshiwu.v2.nidongde.videolist.fragment;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.fanchen.imovie.entity.Video;
import com.hex.wanshiwu.v2.util.ImageLoaderHelper;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.hex.wanshiwu.v2.nidongde.videolist.fragment.VideoListViewHolder */
/* loaded from: classes2.dex */
public class VideoListViewHolder extends BaseViewHolder {
    public TextView titleUI;
    public ImageView videoCoverUI;

    public VideoListViewHolder(@NotNull View view) {
        super(view);
        this.videoCoverUI = (ImageView) view.findViewById(R.id.video_img);
        this.titleUI = (TextView) view.findViewById(R.id.video_title);
    }

    public void onBind(ImageLoaderHelper imageLoaderHelper, Context context, Video video) {
        this.titleUI.setText(video.getTitle());
        imageLoaderHelper.mo8925a(this.videoCoverUI, video.mo31558j());
    }
}
