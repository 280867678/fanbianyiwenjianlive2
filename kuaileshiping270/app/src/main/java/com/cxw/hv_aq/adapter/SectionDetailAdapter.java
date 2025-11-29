package com.cxw.hv_aq.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_aq.R$id;
import com.cxw.hv_aq.R$layout;
import com.cxw.hv_aq.bean.SectionDetailEntity;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes3.dex */
public final class SectionDetailAdapter extends BaseQuickAdapter<SectionDetailEntity.Movy, BaseViewHolder> {
    public SectionDetailAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ SectionDetailAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.aq_item_section_detail_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, SectionDetailEntity.Movy movy) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(movy, "item");
        Glide.with(OooOOo()).load(movy.getCover()).into((ImageView) baseViewHolder.getView(R$id.thumb));
        baseViewHolder.setText(R$id.name, movy.getName());
    }

    public SectionDetailAdapter(int i) {
        super(i, null, 2, null);
    }
}
