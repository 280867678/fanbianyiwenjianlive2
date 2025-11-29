package com.cxw.hv_fulao2.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_fulao2.R$id;
import com.cxw.hv_fulao2.R$layout;
import com.cxw.hv_fulao2.bean.VideoCategoryEntity;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes4.dex */
public final class VideoCategoryAdapter extends BaseQuickAdapter<VideoCategoryEntity.Category, BaseViewHolder> {
    public VideoCategoryAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ VideoCategoryAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.fl2_item_video_category_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, VideoCategoryEntity.Category category) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(category, "item");
        Glide.with(OooOOo()).load(category.getCategory_image()).into((ImageView) baseViewHolder.getView(R$id.thumb));
        baseViewHolder.setText(R$id.title, category.getCategory_name());
    }

    public VideoCategoryAdapter(int i) {
        super(i, null, 2, null);
    }
}
