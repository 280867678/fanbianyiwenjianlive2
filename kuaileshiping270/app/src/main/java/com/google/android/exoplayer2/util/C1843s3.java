package com.google.android.exoplayer2.util;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_fulao2.R$id;
import com.cxw.hv_fulao2.R$layout;
import com.cxw.hv_fulao2.adapter.RecChannelAdapter;
import com.cxw.hv_fulao2.bean.Item4;

/* renamed from: com.google.android.exoplayer2.util.s3 */
/* loaded from: classes4.dex */
public final class C1843s3 extends ooooO000<Item4> {
    /* renamed from: OooOo0 */
    public void OooO0O0(BaseViewHolder baseViewHolder, Item4 item4) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(item4, "data");
        RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R$id.f298rv);
        recyclerView.setHasFixedSize(true);
        if (recyclerView.getLayoutManager() == null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        }
        if (recyclerView.getAdapter() == null) {
            RecChannelAdapter recChannelAdapter = new RecChannelAdapter(0, 1, null);
            recyclerView.setAdapter(recChannelAdapter);
            recChannelAdapter.OoooOoo(item4.getVideos());
        }
    }

    @Override // com.google.android.exoplayer2.util.ooooO000
    public int OooOo00() {
        return R$layout.fl2_binder_rec_channel_layout;
    }
}
