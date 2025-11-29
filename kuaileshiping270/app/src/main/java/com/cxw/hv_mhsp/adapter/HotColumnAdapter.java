package com.cxw.hv_mhsp.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_mhsp.R$id;
import com.cxw.hv_mhsp.R$layout;
import com.cxw.hv_mhsp.bean.ColumnBean;
import com.google.android.exoplayer2.util.C1450h1;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes7.dex */
public final class HotColumnAdapter extends BaseQuickAdapter<ColumnBean.Column, BaseViewHolder> {
    public HotColumnAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ HotColumnAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.mhsp_item_hot_column_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, ColumnBean.Column column) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(column, "item");
        baseViewHolder.setText(R$id.title, column.getSpecial_name());
        RequestManager with = Glide.with(OooOOo());
        with.load("MhSp" + C1450h1.OooO0Oo(C1450h1.OooO0O0, "MhSpImageUrl", null, 2, null) + column.getSpecial_logo()).into((ImageView) baseViewHolder.getView(R$id.thumb));
    }

    public HotColumnAdapter(int i) {
        super(i, null, 2, null);
    }
}
