package com.limit.cache.adapter;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.shortvideo.p352dc.HotShortVideoItem;
import com.p490wr.p491xf0493707.R;
import p063c.p089d.p090a.p091j.C1457d;
import p063c.p089d.p090a.p093l.C1478j;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class HotShortAdapter extends BaseQuickAdapter<HotShortVideoItem, BaseViewHolder> {
    public HotShortAdapter() {
        super((int) R.layout.item_my_like_short);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, HotShortVideoItem hotShortVideoItem) {
        C7603l.m1980e(baseViewHolder, "helper");
        C7603l.m1980e(hotShortVideoItem, "item");
        C1478j.m21679o(hotShortVideoItem.getVideo_name(), (TextView) baseViewHolder.getView(R.id.tv_mv_title));
        baseViewHolder.setText(R.id.tv_like, String.valueOf(hotShortVideoItem.getLike()));
        baseViewHolder.setGone(R.id.tvNum, false);
        C1457d.f6844a.m21745f((ImageView) baseViewHolder.getView(R.id.iv_cover), hotShortVideoItem.getVideo_img());
    }
}
