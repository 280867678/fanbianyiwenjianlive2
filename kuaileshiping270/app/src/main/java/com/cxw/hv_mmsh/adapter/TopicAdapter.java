package com.cxw.hv_mmsh.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_mmsh.R$id;
import com.cxw.hv_mmsh.R$layout;
import com.cxw.hv_mmsh.bean.TopicEntity;
import com.google.android.exoplayer2.util.C1450h1;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes5.dex */
public final class TopicAdapter extends BaseQuickAdapter<TopicEntity.Data, BaseViewHolder> {
    public TopicAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ TopicAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.mmsp_item_topic_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, TopicEntity.Data data) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(data, "item");
        int i = R$id.name;
        baseViewHolder.setText(i, '#' + data.getChoiceTitle());
        RequestManager with = Glide.with(OooOOo());
        with.load("Lsj" + C1450h1.OooO0Oo(C1450h1.OooO0O0, "MmSpImgUrl", null, 2, null) + data.getCoverImg()).into((ImageView) baseViewHolder.getView(R$id.thumb));
    }

    public TopicAdapter(int i) {
        super(i, null, 2, null);
    }
}
