package com.cxw.hv_hhlz.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_hhlz.R$id;
import com.cxw.hv_hhlz.R$layout;
import com.cxw.hv_hhlz.bean.BaseSearchEntity;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.oOOo0000;

/* loaded from: classes4.dex */
public final class HotSearchRankAdapter extends BaseQuickAdapter<BaseSearchEntity.C0999T, BaseViewHolder> implements oOOo0000 {
    public HotSearchRankAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ HotSearchRankAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.hhlz_item_base_content_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, BaseSearchEntity.C0999T t) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(t, "item");
        baseViewHolder.setText(R$id.name, t.getName()).setText(R$id.label, t.getFlag());
        RequestManager with = Glide.with(OooOOo());
        with.load(t.getCover() + t.getCover()).into((ImageView) baseViewHolder.getView(R$id.cover));
    }

    public HotSearchRankAdapter(int i) {
        super(i, null, 2, null);
    }
}
