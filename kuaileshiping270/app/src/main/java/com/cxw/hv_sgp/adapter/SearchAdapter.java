package com.cxw.hv_sgp.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_sgp.R$id;
import com.cxw.hv_sgp.R$layout;
import com.cxw.hv_sgp.bean.SearchEntity;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes5.dex */
public final class SearchAdapter extends BaseQuickAdapter<SearchEntity.SearchEntityItem, BaseViewHolder> {
    public SearchAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ SearchAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.sgp_item_search_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, SearchEntity.SearchEntityItem searchEntityItem) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(searchEntityItem, "item");
        Glide.with(OooOOo()).load(searchEntityItem.getImg_url()).into((ImageView) baseViewHolder.getView(R$id.thumb));
        baseViewHolder.setText(R$id.title, searchEntityItem.getTitle());
    }

    public SearchAdapter(int i) {
        super(i, null, 2, null);
    }
}
