package com.limit.cache.adapter;

import android.widget.ImageView;
import android.widget.TextView;
import com.basics.frame.bean.ClickNum;
import com.basics.frame.bean.ShortVideoBean;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.p486fq.p000x2d5a7ca1.R;
import p063c.p089d.p090a.p091j.C1427c;
import p063c.p089d.p090a.p093l.C1444i;
import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class MyLikeShortAdapter extends BaseQuickAdapter<ShortVideoBean, BaseViewHolder> {
    public MyLikeShortAdapter() {
        super((int) R.layout.item_my_like_short);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, ShortVideoBean shortVideoBean) {
        C7234l.m30617e(baseViewHolder, "helper");
        C7234l.m30617e(shortVideoBean, "item");
        C1444i.m7378k(shortVideoBean.getVideo_name(), (TextView) baseViewHolder.getView(R.id.tv_mv_title));
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_cover);
        ClickNum clickNum = shortVideoBean.getClickNum();
        baseViewHolder.setText(R.id.tv_like, String.valueOf(clickNum == null ? null : Integer.valueOf(clickNum.getLike())));
        baseViewHolder.setGone(R.id.tvNum, false);
        C1427c.f6839a.mo6742f(imageView, shortVideoBean.getVideo_img());
    }
}
