package com.limit.cache.adapter;

import android.widget.ImageView;
import android.widget.TextView;
import com.basics.frame.bean.ClickNum;
import com.basics.frame.bean.ShortVideoBean;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.p481cw.p482x173d658.R;
import p063c.p089d.p090a.p091j.C1445c;
import p063c.p089d.p090a.p093l.C1462i;
import p421f.p435x.p437c.C7261l;

/* loaded from: classes.dex */
public final class MyLikeShortAdapter extends BaseQuickAdapter<ShortVideoBean, BaseViewHolder> {
    public MyLikeShortAdapter() {
        super((int) R.layout.item_my_like_short);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, ShortVideoBean shortVideoBean) {
        C7261l.m1863e(baseViewHolder, "helper");
        C7261l.m1863e(shortVideoBean, "item");
        C1462i.m20662k(shortVideoBean.getVideo_name(), (TextView) baseViewHolder.getView(R.id.tv_mv_title));
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_cover);
        ClickNum clickNum = shortVideoBean.getClickNum();
        baseViewHolder.setText(R.id.tv_like, String.valueOf(clickNum == null ? null : Integer.valueOf(clickNum.getLike())));
        baseViewHolder.setGone(R.id.tvNum, false);
        C1445c.f6845a.m20702f(imageView, shortVideoBean.getVideo_img());
    }
}
