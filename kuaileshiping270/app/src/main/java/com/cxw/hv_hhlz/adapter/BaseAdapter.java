package com.cxw.hv_hhlz.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.chad.library.adapter.base.BaseSectionQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_hhlz.R$id;
import com.cxw.hv_hhlz.R$mipmap;
import com.cxw.hv_hhlz.bean.C1001T;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes4.dex */
public final class BaseAdapter extends BaseSectionQuickAdapter<C1001T, BaseViewHolder> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseAdapter(int i, int i2, List<C1001T> list) {
        super(i, i2, list);
        C1907tw.OooO0o0(list, "data");
    }

    /* renamed from: o00Oo0 */
    public void OooOO0O(BaseViewHolder baseViewHolder, C1001T t) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(t, "item");
        RequestManager with = Glide.with(OooOOo());
        with.load("HhLz" + t.getCover()).apply((BaseRequestOptions<?>) new RequestOptions().placeholder(R$mipmap.hhlz_book_def_v)).into((ImageView) baseViewHolder.getView(R$id.cover));
        baseViewHolder.setText(R$id.name, t.getName()).setText(R$id.label, t.getTag());
    }

    /* renamed from: o00Ooo */
    public void o0OoOo0(BaseViewHolder baseViewHolder, C1001T t) {
        C1907tw.OooO0o0(baseViewHolder, "helper");
        C1907tw.OooO0o0(t, "item");
        baseViewHolder.setText(R$id.title, t.getTitle());
    }
}
