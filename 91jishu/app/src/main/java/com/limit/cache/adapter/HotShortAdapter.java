package com.limit.cache.adapter;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.shortvideo.p347dc.HotShortVideoItem;
import com.p481cw.p482x173d658.R;
import p063c.p089d.p090a.p091j.C1445c;
import p063c.p089d.p090a.p093l.C1462i;
import p421f.p435x.p437c.C7261l;

/* loaded from: classes.dex */
public final class HotShortAdapter extends BaseQuickAdapter<HotShortVideoItem, BaseViewHolder> {
    public HotShortAdapter() {
        super((int) R.layout.item_my_like_short);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, HotShortVideoItem hotShortVideoItem) {
        C7261l.m1863e(baseViewHolder, "helper");
        C7261l.m1863e(hotShortVideoItem, "item");
        C1462i.m20662k(hotShortVideoItem.getVideo_name(), (TextView) baseViewHolder.getView(R.id.tv_mv_title));
        baseViewHolder.setText(R.id.tv_like, String.valueOf(hotShortVideoItem.getLike()));
        baseViewHolder.setGone(R.id.tvNum, false);
        C1445c.f6845a.m20702f((ImageView) baseViewHolder.getView(R.id.iv_cover), hotShortVideoItem.getVideo_img());
    }
}
