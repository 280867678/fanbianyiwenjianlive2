package com.cxw.hv_mmmh.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_mmmh.R$id;
import com.cxw.hv_mmmh.R$layout;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes5.dex */
public final class ReadComicAdapter extends BaseQuickAdapter<String, BaseViewHolder> {
    public ReadComicAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ ReadComicAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.mmmh_item_read_comic_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, String str) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(str, "item");
        RequestManager with = Glide.with(OooOOo());
        with.load("https://d.aisxdz.cn" + str).into((ImageView) baseViewHolder.getView(R$id.thumb));
    }

    public ReadComicAdapter(int i) {
        super(i, null, 2, null);
    }
}
