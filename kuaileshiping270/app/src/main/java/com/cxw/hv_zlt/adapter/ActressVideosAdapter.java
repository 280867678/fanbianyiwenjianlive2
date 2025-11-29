package com.cxw.hv_zlt.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_zlt.R$id;
import com.cxw.hv_zlt.R$layout;
import com.cxw.hv_zlt.bean.ActressEntity;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes6.dex */
public final class ActressVideosAdapter extends BaseQuickAdapter<ActressEntity.C1035T, BaseViewHolder> {
    public ActressVideosAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ ActressVideosAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.zlt_item_actress_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, ActressEntity.C1035T t) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(t, "item");
        RequestManager with = Glide.with(OooOOo());
        with.load("Zlt" + t.getAuthor_img()).into((ImageView) baseViewHolder.getView(R$id.head_img));
        RequestManager with2 = Glide.with(OooOOo());
        with2.load("Zlt" + t.getVideo().get(0).getImg().get(0).getImg()).into((ImageView) baseViewHolder.getView(R$id.left_thumb));
        RequestManager with3 = Glide.with(OooOOo());
        with3.load("Zlt" + t.getVideo().get(1).getImg().get(0).getImg()).into((ImageView) baseViewHolder.getView(R$id.right_thumb));
        int i = R$id.author_name;
        BaseViewHolder text = baseViewHolder.setText(i, '#' + t.getAuthor_name());
        int i2 = R$id.vod_count;
        text.setText(i2, "作品" + t.getLong_video_num() + (char) 37096);
    }

    public ActressVideosAdapter(int i) {
        super(i, null, 2, null);
        OooO0OO(R$id.head_img, R$id.left_thumb, R$id.right_thumb);
    }
}
