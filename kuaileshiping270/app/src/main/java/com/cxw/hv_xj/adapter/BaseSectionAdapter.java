package com.cxw.hv_xj.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseSectionQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_xj.R$id;
import com.cxw.hv_xj.bean.BaseSection;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes5.dex */
public final class BaseSectionAdapter extends BaseSectionQuickAdapter<BaseSection, BaseViewHolder> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseSectionAdapter(int i, int i2, List<BaseSection> list) {
        super(i, i2, list);
        C1907tw.OooO0o0(list, "data");
    }

    /* renamed from: o00Oo0 */
    public void OooOO0O(BaseViewHolder baseViewHolder, BaseSection baseSection) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(baseSection, "item");
        Glide.with(OooOOo()).load(baseSection.getCover()).into((ImageView) baseViewHolder.getView(R$id.thumb));
        baseViewHolder.setText(R$id.title, baseSection.getTitle());
    }

    /* renamed from: o00Ooo */
    public void o0OoOo0(BaseViewHolder baseViewHolder, BaseSection baseSection) {
        C1907tw.OooO0o0(baseViewHolder, "helper");
        C1907tw.OooO0o0(baseSection, "item");
        baseViewHolder.setText(R$id.name, baseSection.getName());
    }
}
