package com.cxw.hv_aq.adapter;

import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.comment.video.JZMediaExo;
import com.cxw.hv_aq.R$id;
import com.cxw.hv_aq.R$layout;
import com.cxw.hv_aq.bean.FindListEntity;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.o000O00O;

/* loaded from: classes3.dex */
public final class FindAdapter extends BaseQuickAdapter<FindListEntity.C0982T, BaseViewHolder> {
    public FindAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ FindAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.aq_item_find_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, FindListEntity.C0982T t) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(t, "item");
        baseViewHolder.setText(R$id.name, t.getName());
        o000O00O o000o00o = (o000O00O) baseViewHolder.getView(R$id.video);
        o000o00o.setUp(t.getVideo_url(), "", 0, JZMediaExo.class);
        Glide.with(OooOOo()).load(t.getCover()).into(o000o00o.posterImageView);
    }

    public FindAdapter(int i) {
        super(i, null, 2, null);
    }
}
