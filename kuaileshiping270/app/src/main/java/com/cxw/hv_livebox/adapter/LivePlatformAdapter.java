package com.cxw.hv_livebox.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_livebox.R$id;
import com.cxw.hv_livebox.R$layout;
import com.cxw.hv_livebox.bean.LiveBoxEntity;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes4.dex */
public final class LivePlatformAdapter extends BaseQuickAdapter<LiveBoxEntity.Pingtai, BaseViewHolder> {
    public LivePlatformAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ LivePlatformAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.livebox_item_live_platform_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, LiveBoxEntity.Pingtai pingtai) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(pingtai, "item");
        baseViewHolder.setText(R$id.name, pingtai.getTitle()).setText(R$id.count, pingtai.getNumber());
        Glide.with(OooOOo()).load(pingtai.getXinimg()).into((ImageView) baseViewHolder.getView(R$id.thumb));
    }

    public LivePlatformAdapter(int i) {
        super(i, null, 2, null);
    }
}
