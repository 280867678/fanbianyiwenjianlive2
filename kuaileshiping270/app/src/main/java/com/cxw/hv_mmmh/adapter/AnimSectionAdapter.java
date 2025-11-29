package com.cxw.hv_mmmh.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseSectionQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_mmmh.R$id;
import com.cxw.hv_mmmh.bean.AnimSection;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes5.dex */
public final class AnimSectionAdapter extends BaseSectionQuickAdapter<AnimSection, BaseViewHolder> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimSectionAdapter(int i, int i2, List<AnimSection> list) {
        super(i, i2, list);
        C1907tw.OooO0o0(list, "data");
    }

    /* renamed from: o00Oo0 */
    public void OooOO0O(BaseViewHolder baseViewHolder, AnimSection animSection) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(animSection, "item");
        baseViewHolder.setText(R$id.title, animSection.getName()).setText(R$id.time, animSection.getDuration());
        Glide.with(OooOOo()).load(animSection.getThumb()).into((ImageView) baseViewHolder.getView(R$id.thumb));
    }

    /* renamed from: o00Ooo */
    public void o0OoOo0(BaseViewHolder baseViewHolder, AnimSection animSection) {
        C1907tw.OooO0o0(baseViewHolder, "helper");
        C1907tw.OooO0o0(animSection, "item");
        baseViewHolder.setText(R$id.name, animSection.getTitle());
    }
}
