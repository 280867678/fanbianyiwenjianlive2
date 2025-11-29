package com.cxw.hv_mhsp.adapter;

import com.chad.library.adapter.base.BaseSectionQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_mhsp.R$id;
import com.cxw.hv_mhsp.bean.HomeNavT;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes7.dex */
public final class HomeNavSectionAdapter extends BaseSectionQuickAdapter<HomeNavT, BaseViewHolder> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeNavSectionAdapter(int i, int i2, List<HomeNavT> list) {
        super(i, i2, list);
        C1907tw.OooO0o0(list, "data");
    }

    /* renamed from: o00Oo0 */
    public void OooOO0O(BaseViewHolder baseViewHolder, HomeNavT homeNavT) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(homeNavT, "item");
        baseViewHolder.setText(R$id.name, homeNavT.getT().getNav_title());
    }

    /* renamed from: o00Ooo */
    public void o0OoOo0(BaseViewHolder baseViewHolder, HomeNavT homeNavT) {
        C1907tw.OooO0o0(baseViewHolder, "helper");
        C1907tw.OooO0o0(homeNavT, "item");
        baseViewHolder.setText(R$id.title, homeNavT.getTitle());
    }
}
