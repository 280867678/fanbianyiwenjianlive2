package com.cxw.hv_lsj.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_lsj.R$id;
import com.cxw.hv_lsj.R$layout;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes4.dex */
public final class HomeVideoLabelAdapter extends BaseQuickAdapter<String, BaseViewHolder> {
    public HomeVideoLabelAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ HomeVideoLabelAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.lsj_item_home_recommend_flex_box_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, String str) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(str, "item");
        baseViewHolder.setText(R$id.tag, str);
    }

    public HomeVideoLabelAdapter(int i) {
        super(i, null, 2, null);
    }
}
