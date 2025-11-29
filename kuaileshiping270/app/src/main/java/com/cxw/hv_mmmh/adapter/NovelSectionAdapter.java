package com.cxw.hv_mmmh.adapter;

import com.chad.library.adapter.base.BaseSectionQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_mmmh.R$id;
import com.cxw.hv_mmmh.bean.NovelSection;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes5.dex */
public final class NovelSectionAdapter extends BaseSectionQuickAdapter<NovelSection, BaseViewHolder> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NovelSectionAdapter(int i, int i2, List<NovelSection> list) {
        super(i, i2, list);
        C1907tw.OooO0o0(list, "data");
    }

    /* renamed from: o00Oo0 */
    public void OooOO0O(BaseViewHolder baseViewHolder, NovelSection novelSection) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(novelSection, "item");
        baseViewHolder.setText(R$id.title, novelSection.getTitle()).setText(R$id.desc, novelSection.getDesc());
    }

    /* renamed from: o00Ooo */
    public void o0OoOo0(BaseViewHolder baseViewHolder, NovelSection novelSection) {
        C1907tw.OooO0o0(baseViewHolder, "helper");
        C1907tw.OooO0o0(novelSection, "item");
        baseViewHolder.setText(R$id.name, novelSection.getName());
    }
}
