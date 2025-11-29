package com.limit.cache.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.VideoTag;
import com.p481cw.p482x173d658.R;
import java.util.List;
import p421f.p435x.p437c.C7261l;

/* loaded from: classes.dex */
public final class FlowTagAdapter extends BaseQuickAdapter<VideoTag, BaseViewHolder> {

    /* renamed from: a */
    private boolean f22696a = true;

    public FlowTagAdapter(int i, List<VideoTag> list) {
        super(i, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, VideoTag videoTag) {
        C7261l.m1863e(baseViewHolder, "helper");
        C7261l.m1863e(videoTag, "item");
        baseViewHolder.setText(R.id.tvTag, videoTag.getTitle());
    }

    /* renamed from: b */
    public final void m7827b(boolean z) {
        this.f22696a = z;
        notifyDataSetChanged();
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter, androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    public int getItemCount() {
        if (!this.f22696a || super.getItemCount() < 12) {
            return super.getItemCount();
        }
        return 12;
    }
}
