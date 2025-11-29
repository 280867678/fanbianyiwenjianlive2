package com.limit.cache.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.VideoTag;
import com.p486fq.p000x2d5a7ca1.R;
import java.util.List;
import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class FlowTagAdapter extends BaseQuickAdapter<VideoTag, BaseViewHolder> {

    /* renamed from: a */
    private boolean f20543a = true;

    public FlowTagAdapter(int i, List<VideoTag> list) {
        super(i, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, VideoTag videoTag) {
        C7234l.m30617e(baseViewHolder, "helper");
        C7234l.m30617e(videoTag, "item");
        baseViewHolder.setText(R.id.tvTag, videoTag.getTitle());
    }

    /* renamed from: b */
    public final void mo19244b(boolean z) {
        this.f20543a = z;
        notifyDataSetChanged();
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter, androidx.recyclerview.widget.RecyclerView.AbstractC0662h
    public int getItemCount() {
        if (!this.f20543a || super.getItemCount() < 12) {
            return super.getItemCount();
        }
        return 12;
    }
}
