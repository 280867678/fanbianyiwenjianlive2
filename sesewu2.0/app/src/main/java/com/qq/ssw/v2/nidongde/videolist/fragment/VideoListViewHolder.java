package com.qq.ssw.v2.nidongde.videolist.fragment;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw6.R;
import tencent.p077bq.ImageLoaderHelper;
import tencent.p523q3.Video;

/* renamed from: com.qq.ssw.v2.nidongde.videolist.fragment.VideoListViewHolder */
/* loaded from: classes.dex */
public class VideoListViewHolder extends BaseViewHolder {
    public TextView titleUI;
    public ImageView videoCoverUI;

    public VideoListViewHolder(View view) {
        super(view);
        this.videoCoverUI = (ImageView) view.findViewById(R.id.video_img);
        this.titleUI = (TextView) view.findViewById(R.id.video_title);
    }

    public void onBind(ImageLoaderHelper bVar, Context context, Video bVar2) {
        this.titleUI.setText(bVar2.f17652b);
        bVar.mo3488a(this.videoCoverUI, bVar2.f17653c);
    }
}
