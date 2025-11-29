package com.cxw.hv_mt.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_mt.R$id;
import com.cxw.hv_mt.R$layout;
import com.cxw.hv_mt.R$mipmap;
import com.cxw.hv_mt.bean.PopularActressEntity;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.C1450h1;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes5.dex */
public final class ActressAdapter extends BaseQuickAdapter<PopularActressEntity.AllContent, BaseViewHolder> {
    public ActressAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ ActressAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.mt_item_popular_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, PopularActressEntity.AllContent allContent) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(allContent, "item");
        baseViewHolder.setText(R$id.name, allContent.getContentName());
        RequestManager with = Glide.with(OooOOo());
        with.load("Mt" + C1450h1.OooO0Oo(C1450h1.OooO0O0, "MtImgUrl", null, 2, null) + WebvttCueParser.CHAR_SLASH + allContent.getCoverImg()).apply((BaseRequestOptions<?>) new RequestOptions().placeholder(R$mipmap.mt_ic_default_cover)).into((ImageView) baseViewHolder.getView(R$id.f793ci));
    }

    public ActressAdapter(int i) {
        super(i, null, 2, null);
    }
}
