package com.cxw.hv_aq.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_aq.R$id;
import com.cxw.hv_aq.R$layout;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1766py;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes3.dex */
public final class ReadPictureAdapter extends BaseQuickAdapter<String, BaseViewHolder> {
    public ReadPictureAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ ReadPictureAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.aq_item_read_picture_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, String str) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(str, "item");
        Glide.with(OooOOo()).load(C1766py.OooOOOO(str, "\n", "", false, 4, null)).into((ImageView) baseViewHolder.getView(R$id.thumb));
    }

    public ReadPictureAdapter(int i) {
        super(i, null, 2, null);
    }
}
