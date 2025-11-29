package com.cxw.hv_mmmh.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_mmmh.R$id;
import com.cxw.hv_mmmh.R$layout;
import com.cxw.hv_mmmh.bean.Anim;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes5.dex */
public final class AnimPageAdapter extends BaseQuickAdapter<Anim, BaseViewHolder> {
    public AnimPageAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ AnimPageAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.mmmh_item_anim_section_content_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, Anim anim) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(anim, "item");
        baseViewHolder.setText(R$id.title, anim.getName()).setText(R$id.time, anim.getDuration());
        RequestManager with = Glide.with(OooOOo());
        with.load("https://b.aisxdz.cn" + anim.getThumbpath()).into((ImageView) baseViewHolder.getView(R$id.thumb));
    }

    public AnimPageAdapter(int i) {
        super(i, null, 2, null);
    }
}
