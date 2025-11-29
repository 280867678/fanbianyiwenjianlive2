package com.limit.cache.adapter;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.shortvideo.p348dc.HotShortVideoItem;
import com.p486fq.p000x2d5a7ca1.R;
import p063c.p089d.p090a.p091j.C1427c;
import p063c.p089d.p090a.p093l.C1444i;
import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class HotShortAdapter extends BaseQuickAdapter<HotShortVideoItem, BaseViewHolder> {
    public HotShortAdapter() {
        super((int) R.layout.item_my_like_short);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, HotShortVideoItem hotShortVideoItem) {
        C7234l.m30617e(baseViewHolder, "helper");
        C7234l.m30617e(hotShortVideoItem, "item");
        C1444i.m7378k(hotShortVideoItem.getVideo_name(), (TextView) baseViewHolder.getView(R.id.tv_mv_title));
        baseViewHolder.setText(R.id.tv_like, String.valueOf(hotShortVideoItem.getLike()));
        baseViewHolder.setGone(R.id.tvNum, false);
        C1427c.f6839a.mo6742f((ImageView) baseViewHolder.getView(R.id.iv_cover), hotShortVideoItem.getVideo_img());
    }
}
