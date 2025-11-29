package com.cxw.hv_lusir.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_lusir.R$id;
import com.cxw.hv_lusir.R$layout;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes4.dex */
public final class VideoSortTagAdapter extends BaseQuickAdapter<String, BaseViewHolder> {
    public VideoSortTagAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ VideoSortTagAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.lusir_item_video_sort_tag_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, String str) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(str, "item");
        baseViewHolder.setText(R$id.tag, str);
    }

    public VideoSortTagAdapter(int i) {
        super(i, null, 2, null);
    }
}
