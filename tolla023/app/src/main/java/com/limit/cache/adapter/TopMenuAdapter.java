package com.limit.cache.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.MineBean;
import com.p490wr.p491xf0493707.R;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class TopMenuAdapter extends BaseQuickAdapter<MineBean, BaseViewHolder> {

    /* renamed from: a */
    private boolean f22942a;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, MineBean mineBean) {
        C7603l.m1980e(baseViewHolder, "helper");
        C7603l.m1980e(mineBean, "item");
        baseViewHolder.setImageResource(R.id.ivMenu, mineBean.getDrawableRes());
        baseViewHolder.setText(R.id.tvMenu, mineBean.getName());
        baseViewHolder.setGone(R.id.viewDotMsg, mineBean.getType() == 20 && this.f22942a);
    }
}
