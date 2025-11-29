package com.cxw.hv_khsp.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_khsp.R$id;
import com.cxw.hv_khsp.R$layout;
import com.cxw.hv_khsp.bean.PageEntity;
import com.google.android.exoplayer2.util.C1440gs;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes4.dex */
public final class ColumnAdapter extends BaseQuickAdapter<PageEntity.Record, BaseViewHolder> {
    public ColumnAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ ColumnAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.khsp_item_column_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, PageEntity.Record record) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(record, "item");
        Glide.with(OooOOo()).load(record.getProductlist().get(0).getProductCover()).apply((BaseRequestOptions<?>) RequestOptions.bitmapTransform(new C1440gs(20, 60))).into((ImageView) baseViewHolder.getView(R$id.f390bg));
        BaseViewHolder text = baseViewHolder.setText(R$id.title, record.getModuleName());
        int i = R$id.count;
        text.setText(i, (char) 20849 + record.getProductTotal() + "条内容");
        Glide.with(OooOOo()).load(record.getProductlist().get(0).getProductCover()).into((ImageView) baseViewHolder.getView(R$id.thumb1));
        Glide.with(OooOOo()).load(record.getProductlist().get(1).getProductCover()).into((ImageView) baseViewHolder.getView(R$id.thumb2));
        Glide.with(OooOOo()).load(record.getProductlist().get(2).getProductCover()).into((ImageView) baseViewHolder.getView(R$id.thumb3));
    }

    public ColumnAdapter(int i) {
        super(i, null, 2, null);
        OooO0OO(R$id.more, R$id.thumb1, R$id.thumb2, R$id.thumb3);
    }
}
