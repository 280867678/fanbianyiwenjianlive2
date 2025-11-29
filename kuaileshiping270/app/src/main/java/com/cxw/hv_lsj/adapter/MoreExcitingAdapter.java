package com.cxw.hv_lsj.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_lsj.R$id;
import com.cxw.hv_lsj.R$layout;
import com.cxw.hv_lsj.R$mipmap;
import com.cxw.hv_lsj.bean.ChoiceEntity;
import com.google.android.exoplayer2.util.C1450h1;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes4.dex */
public final class MoreExcitingAdapter extends BaseQuickAdapter<ChoiceEntity.Data, BaseViewHolder> {
    public MoreExcitingAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ MoreExcitingAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.lsj_item_more_exciting_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, ChoiceEntity.Data data) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(data, "item");
        RequestManager with = Glide.with(OooOOo());
        with.load("Lsj" + C1450h1.OooO0Oo(C1450h1.OooO0O0, "LsjImgUrl", null, 2, null) + data.getCoverImg()).apply((BaseRequestOptions<?>) new RequestOptions().placeholder(R$mipmap.lsj_ic_default_cover_h)).into((ImageView) baseViewHolder.getView(R$id.thumb));
        int i = R$id.label;
        baseViewHolder.setText(i, '#' + data.getChoiceTitle());
    }

    public MoreExcitingAdapter(int i) {
        super(i, null, 2, null);
    }
}
