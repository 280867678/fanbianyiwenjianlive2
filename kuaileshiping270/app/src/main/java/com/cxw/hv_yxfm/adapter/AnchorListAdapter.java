package com.cxw.hv_yxfm.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_yxfm.R$id;
import com.cxw.hv_yxfm.R$layout;
import com.cxw.hv_yxfm.bean.AnchorListEntity;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes7.dex */
public final class AnchorListAdapter extends BaseQuickAdapter<AnchorListEntity.C1032T, BaseViewHolder> {
    public AnchorListAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ AnchorListAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.yxfm_item_anchor_list_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, AnchorListEntity.C1032T t) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(t, "item");
        baseViewHolder.setText(R$id.desc, t.getDesc()).setText(R$id.author_name, t.getName());
        Glide.with(OooOOo()).load(t.getImg()).into((ImageView) baseViewHolder.getView(R$id.civ));
    }

    public AnchorListAdapter(int i) {
        super(i, null, 2, null);
    }
}
