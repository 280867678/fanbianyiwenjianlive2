package com.cxw.hv_mmsh.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.chad.library.adapter.base.BaseSectionQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_mmsh.R$id;
import com.cxw.hv_mmsh.bean.AvRecSection;
import com.google.android.exoplayer2.util.C1450h1;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes5.dex */
public final class AvRecSectionAdapter extends BaseSectionQuickAdapter<AvRecSection, BaseViewHolder> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AvRecSectionAdapter(int i, int i2, List<AvRecSection> list) {
        super(i, i2, list);
        C1907tw.OooO0o0(list, "data");
    }

    /* renamed from: o00Oo0 */
    public void OooOO0O(BaseViewHolder baseViewHolder, AvRecSection avRecSection) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(avRecSection, "item");
        baseViewHolder.setText(R$id.title, avRecSection.getTitle());
        RequestManager with = Glide.with(OooOOo());
        with.load("Lsj" + C1450h1.OooO0Oo(C1450h1.OooO0O0, "MmSpImgUrl", null, 2, null) + avRecSection.getVideoCover()).into((ImageView) baseViewHolder.getView(R$id.thumb));
    }

    /* renamed from: o00Ooo */
    public void o0OoOo0(BaseViewHolder baseViewHolder, AvRecSection avRecSection) {
        C1907tw.OooO0o0(baseViewHolder, "helper");
        C1907tw.OooO0o0(avRecSection, "item");
        baseViewHolder.setText(R$id.name, avRecSection.getStationName());
    }
}
