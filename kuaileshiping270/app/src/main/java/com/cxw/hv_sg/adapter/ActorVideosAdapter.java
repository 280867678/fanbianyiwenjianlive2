package com.cxw.hv_sg.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_sg.R$id;
import com.cxw.hv_sg.R$layout;
import com.cxw.hv_sg.bean.ActorVideosEntity;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes5.dex */
public final class ActorVideosAdapter extends BaseQuickAdapter<ActorVideosEntity.VideoList.Data, BaseViewHolder> {
    public ActorVideosAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ ActorVideosAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.sg_item_videos_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, ActorVideosEntity.VideoList.Data data) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(data, "item");
        RequestManager with = Glide.with(OooOOo());
        with.load("https://api.sgdd4.xyz/" + data.getCoverbase64().getUrl()).into((ImageView) baseViewHolder.getView(R$id.thumb));
        baseViewHolder.setText(R$id.title, data.getTitle());
    }

    public ActorVideosAdapter(int i) {
        super(i, null, 2, null);
    }
}
