package com.cxw.hv_hhlz.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_hhlz.R$id;
import com.cxw.hv_hhlz.R$layout;
import com.cxw.hv_hhlz.R$mipmap;
import com.cxw.hv_hhlz.bean.BaseMoreEntity;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes4.dex */
public final class BaseMoreAdapter extends BaseQuickAdapter<BaseMoreEntity.C0997I.C0998T, BaseViewHolder> {
    public BaseMoreAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ BaseMoreAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.hhlz_item_base_more_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, BaseMoreEntity.C0997I.C0998T t) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(t, "item");
        baseViewHolder.setText(R$id.title, t.getName()).setText(R$id.desc, t.getDescription()).setText(R$id.tag, t.getFinished());
        RequestManager with = Glide.with(OooOOo());
        with.load("HhLz" + t.getCover()).apply((BaseRequestOptions<?>) new RequestOptions().placeholder(R$mipmap.hhlz_book_def_v)).into((ImageView) baseViewHolder.getView(R$id.thumb));
    }

    public BaseMoreAdapter(int i) {
        super(i, null, 2, null);
    }
}
