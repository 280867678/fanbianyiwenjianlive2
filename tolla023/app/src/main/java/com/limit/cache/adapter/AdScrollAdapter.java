package com.limit.cache.adapter;

import androidx.core.content.C0464b;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.shortvideo.p352dc.MarqueeDataItem;
import com.p490wr.p491xf0493707.R;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class AdScrollAdapter extends BaseQuickAdapter<MarqueeDataItem, BaseViewHolder> {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, MarqueeDataItem marqueeDataItem) {
        C7603l.m1980e(baseViewHolder, "helper");
        baseViewHolder.setText(R.id.simple_text, marqueeDataItem == null ? null : marqueeDataItem.getMsg());
        baseViewHolder.setTextColor(R.id.simple_text, C0464b.m25682b(this.mContext, R.color.colorBlackText));
    }
}
