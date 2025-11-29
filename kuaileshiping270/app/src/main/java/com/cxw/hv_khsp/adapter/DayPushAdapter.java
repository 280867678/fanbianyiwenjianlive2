package com.cxw.hv_khsp.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_khsp.R$id;
import com.cxw.hv_khsp.R$layout;
import com.cxw.hv_khsp.bean.PageEntity;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes4.dex */
public final class DayPushAdapter extends BaseQuickAdapter<PageEntity.Record, BaseViewHolder> {
    public DayPushAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ DayPushAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.khsp_item_day_push_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, PageEntity.Record record) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(record, "item");
        baseViewHolder.setText(R$id.title, record.getTitle());
        Glide.with(OooOOo()).load(record.getCover()).into((ImageView) baseViewHolder.getView(R$id.thumb));
    }

    public DayPushAdapter(int i) {
        super(i, null, 2, null);
    }
}
