package com.cxw.hv_aq.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseSectionQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_aq.R$id;
import com.cxw.hv_aq.bean.HomeSectionT;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes3.dex */
public final class HomeSectionsAdapter extends BaseSectionQuickAdapter<HomeSectionT, BaseViewHolder> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeSectionsAdapter(int i, int i2, List<HomeSectionT> list) {
        super(i, i2, list);
        C1907tw.OooO0o0(list, "data");
    }

    /* renamed from: o00Oo0 */
    public void OooOO0O(BaseViewHolder baseViewHolder, HomeSectionT homeSectionT) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(homeSectionT, "item");
        baseViewHolder.setText(R$id.name, homeSectionT.getVideo_name());
        Glide.with(OooOOo()).load(homeSectionT.getVideo_thumb()).into((ImageView) baseViewHolder.getView(R$id.thumb));
    }

    /* renamed from: o00Ooo */
    public void o0OoOo0(BaseViewHolder baseViewHolder, HomeSectionT homeSectionT) {
        C1907tw.OooO0o0(baseViewHolder, "helper");
        C1907tw.OooO0o0(homeSectionT, "item");
        baseViewHolder.setText(R$id.title, homeSectionT.getTitle());
    }
}
