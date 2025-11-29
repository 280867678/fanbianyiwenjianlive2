package com.cxw.hv_ng;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.comment.video.JZMediaAly;
import com.cxw.comment.video.TikTokPlayer;
import com.google.android.exoplayer2.util.C1450h1;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes5.dex */
public final class GirlVideoAdapter extends BaseQuickAdapter<String, BaseViewHolder> {
    public GirlVideoAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ GirlVideoAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.gv_item_video_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, String str) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(str, "item");
        ((TikTokPlayer) baseViewHolder.getView(R$id.player)).setUp(C1450h1.OooO0Oo(C1450h1.OooO0O0, "Line", null, 2, null), "", 0, JZMediaAly.class);
    }

    /* renamed from: Ooooooo */
    public String getItem(int i) {
        return OooOOoo().get(i % OooOOoo().size());
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return Integer.MAX_VALUE;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        int size = OooOOoo().size();
        if (size <= 0) {
            size = 1;
        }
        return super.getItemViewType(i % size);
    }

    public GirlVideoAdapter(int i) {
        super(i, null, 2, null);
    }
}
