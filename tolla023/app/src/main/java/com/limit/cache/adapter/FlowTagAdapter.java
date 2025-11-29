package com.limit.cache.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.VideoTag;
import com.p490wr.p491xf0493707.R;
import java.util.List;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class FlowTagAdapter extends BaseQuickAdapter<VideoTag, BaseViewHolder> {

    /* renamed from: a */
    private boolean f22893a = true;

    public FlowTagAdapter(int i, List<VideoTag> list) {
        super(i, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, VideoTag videoTag) {
        C7603l.m1980e(baseViewHolder, "helper");
        C7603l.m1980e(videoTag, "item");
        baseViewHolder.setText(R.id.tvTag, videoTag.getTitle());
    }

    /* renamed from: b */
    public final void m8726b(boolean z) {
        this.f22893a = z;
        notifyDataSetChanged();
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter, androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    public int getItemCount() {
        if (!this.f22893a || super.getItemCount() < 12) {
            return super.getItemCount();
        }
        return 12;
    }
}
