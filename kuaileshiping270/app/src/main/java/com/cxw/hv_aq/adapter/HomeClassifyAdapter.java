package com.cxw.hv_aq.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_aq.R$id;
import com.cxw.hv_aq.R$layout;
import com.cxw.hv_aq.bean.ClassifyListEntity;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes3.dex */
public final class HomeClassifyAdapter extends BaseQuickAdapter<ClassifyListEntity.C0981T, BaseViewHolder> {
    public HomeClassifyAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ HomeClassifyAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.aq_item_home_classify_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, ClassifyListEntity.C0981T t) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(t, "item");
        baseViewHolder.setText(R$id.name, t.getName());
        Glide.with(OooOOo()).load(t.getIcon()).into((ImageView) baseViewHolder.getView(R$id.thumb));
    }

    public HomeClassifyAdapter(int i) {
        super(i, null, 2, null);
    }
}
