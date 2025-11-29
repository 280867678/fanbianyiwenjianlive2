package com.cxw.hv_lusir.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_lusir.R$id;
import com.cxw.hv_lusir.R$layout;
import com.cxw.hv_lusir.bean.AuthorEntity;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes4.dex */
public final class AuthorAdapter extends BaseQuickAdapter<AuthorEntity.Data, BaseViewHolder> {
    public AuthorAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ AuthorAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.lusir_item_author_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, AuthorEntity.Data data) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(data, "item");
        baseViewHolder.setText(R$id.name, data.getName());
        RequestManager with = Glide.with(OooOOo());
        with.load("LuSir" + data.getCover()).into((ImageView) baseViewHolder.getView(R$id.civ));
    }

    public AuthorAdapter(int i) {
        super(i, null, 2, null);
    }
}
