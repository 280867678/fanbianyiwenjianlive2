package com.limit.cache.adapter;

import android.text.TextUtils;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.Recommend;
import com.p490wr.p491xf0493707.R;
import p063c.p089d.p090a.p091j.C1457d;

/* loaded from: classes.dex */
public class HomeProductAdapter extends BaseQuickAdapter<Recommend.Product, BaseViewHolder> {
    public HomeProductAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, Recommend.Product product) {
        C1457d.m21751c((ImageView) baseViewHolder.getView(R.id.iv_cover), TextUtils.isEmpty(product.getImage()) ? product.getIcon() : product.getImage());
    }
}
