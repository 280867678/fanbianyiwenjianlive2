package com.cxw.hv_sgp.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseSectionQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_sgp.R$id;
import com.cxw.hv_sgp.R$layout;
import com.cxw.hv_sgp.bean.FindSection;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes5.dex */
public final class FindAdapter extends BaseSectionQuickAdapter<FindSection, BaseViewHolder> {
    public FindAdapter() {
        this(0, 0, null, 7, null);
    }

    public /* synthetic */ FindAdapter(int i, int i2, List list, int i3, C1728ow owVar) {
        this((i3 & 1) != 0 ? R$layout.sgp_section_item_find_title : i, (i3 & 2) != 0 ? R$layout.sgp_section_item_find_content : i2, (i3 & 4) != 0 ? null : list);
    }

    /* renamed from: o00Oo0 */
    public void OooOO0O(BaseViewHolder baseViewHolder, FindSection findSection) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(findSection, "item");
        baseViewHolder.setText(R$id.name, findSection.getName());
        Glide.with(OooOOo()).load(findSection.getThumb()).into((ImageView) baseViewHolder.getView(R$id.thumb));
    }

    /* renamed from: o00Ooo */
    public void o0OoOo0(BaseViewHolder baseViewHolder, FindSection findSection) {
        C1907tw.OooO0o0(baseViewHolder, "helper");
        C1907tw.OooO0o0(findSection, "item");
        baseViewHolder.setText(R$id.title, findSection.getTitle());
    }

    public FindAdapter(int i, int i2, List<FindSection> list) {
        super(i, i2, list);
    }
}
