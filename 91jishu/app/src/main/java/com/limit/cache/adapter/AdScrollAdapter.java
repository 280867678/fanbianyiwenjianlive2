package com.limit.cache.adapter;

import androidx.core.content.C0464b;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.shortvideo.p347dc.MarqueeDataItem;
import com.p481cw.p482x173d658.R;
import p421f.p435x.p437c.C7261l;

/* loaded from: classes.dex */
public final class AdScrollAdapter extends BaseQuickAdapter<MarqueeDataItem, BaseViewHolder> {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, MarqueeDataItem marqueeDataItem) {
        C7261l.m1863e(baseViewHolder, "helper");
        baseViewHolder.setText(R.id.simple_text, marqueeDataItem == null ? null : marqueeDataItem.getMsg());
        baseViewHolder.setTextColor(R.id.simple_text, C0464b.m24647b(this.mContext, R.color.colorBlackText));
    }
}
