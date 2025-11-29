package com.limit.cache.adapter;

import androidx.core.content.C0453b;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.shortvideo.p348dc.MarqueeDataItem;
import com.p486fq.p000x2d5a7ca1.R;
import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class AdScrollAdapter extends BaseQuickAdapter<MarqueeDataItem, BaseViewHolder> {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, MarqueeDataItem marqueeDataItem) {
        C7234l.m30617e(baseViewHolder, "helper");
        baseViewHolder.setText(R.id.simple_text, marqueeDataItem == null ? null : marqueeDataItem.getMsg());
        baseViewHolder.setTextColor(R.id.simple_text, C0453b.m2466b(this.mContext, R.color.colorBlackText));
    }
}
