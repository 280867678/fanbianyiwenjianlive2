package com.cxw.hv_fulao2.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_fulao2.R$id;
import com.cxw.hv_fulao2.R$layout;
import com.cxw.hv_fulao2.bean.Video;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes4.dex */
public final class VideosAdapter extends BaseQuickAdapter<Video, BaseViewHolder> {
    public VideosAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ VideosAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.fl2_item_videos_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, Video video) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(video, "item");
        RequestManager with = Glide.with(OooOOo());
        with.load("FuLao2https://images.hb-wyww.com" + video.getCover()).into((ImageView) baseViewHolder.getView(R$id.thumb));
        baseViewHolder.setText(R$id.title, video.getVideo_title()).setText(R$id.author, video.getActor());
    }

    public final void Ooooooo(boolean z) {
    }

    public VideosAdapter(int i) {
        super(i, null, 2, null);
    }
}
