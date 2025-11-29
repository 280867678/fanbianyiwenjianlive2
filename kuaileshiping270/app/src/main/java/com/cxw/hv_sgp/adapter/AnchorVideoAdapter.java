package com.cxw.hv_sgp.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_sgp.R$id;
import com.cxw.hv_sgp.R$layout;
import com.cxw.hv_sgp.bean.AnchorVideoEntity;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes5.dex */
public final class AnchorVideoAdapter extends BaseQuickAdapter<AnchorVideoEntity.C1025T, BaseViewHolder> {
    public AnchorVideoAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ AnchorVideoAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.sgp_item_author_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, AnchorVideoEntity.C1025T t) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(t, "item");
        Glide.with(OooOOo()).load(t.getAnchors_img()).into((ImageView) baseViewHolder.getView(R$id.f897ci));
        baseViewHolder.setText(R$id.name, t.getAnchors_name()).setText(R$id.des, t.getDescription());
    }

    public AnchorVideoAdapter(int i) {
        super(i, null, 2, null);
    }
}
