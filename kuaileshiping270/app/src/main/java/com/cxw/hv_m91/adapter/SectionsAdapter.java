package com.cxw.hv_m91.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.chad.library.adapter.base.BaseSectionQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_m91.R$id;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1952v4;
import java.util.List;

/* loaded from: classes4.dex */
public final class SectionsAdapter extends BaseSectionQuickAdapter<C1952v4, BaseViewHolder> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SectionsAdapter(int i, int i2, List<C1952v4> list) {
        super(i, i2, list);
        C1907tw.OooO0o0(list, "data");
    }

    /* renamed from: o00Oo0 */
    public void OooOO0O(BaseViewHolder baseViewHolder, C1952v4 v4Var) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(v4Var, "item");
        baseViewHolder.setText(R$id.title, v4Var.OooO0o());
        RequestManager with = Glide.with(OooOOo());
        with.load("M91" + v4Var.OooO00o()).into((ImageView) baseViewHolder.getView(R$id.thumb));
    }

    /* renamed from: o00Ooo */
    public void o0OoOo0(BaseViewHolder baseViewHolder, C1952v4 v4Var) {
        C1907tw.OooO0o0(baseViewHolder, "helper");
        C1907tw.OooO0o0(v4Var, "item");
        baseViewHolder.setText(R$id.name, v4Var.OooO0Oo()).setVisible(R$id.more, v4Var.OooO0o0());
    }
}
