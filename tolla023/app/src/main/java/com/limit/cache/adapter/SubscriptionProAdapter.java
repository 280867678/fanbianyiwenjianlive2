package com.limit.cache.adapter;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.SubscriptionProduct;
import com.p490wr.p491xf0493707.R;
import java.util.List;
import p063c.p089d.p090a.p091j.C1457d;

/* loaded from: classes.dex */
public class SubscriptionProAdapter extends BaseQuickAdapter<SubscriptionProduct, BaseViewHolder> {
    public SubscriptionProAdapter(int i, List<SubscriptionProduct> list) {
        super(i, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    @SuppressLint({"ResourceAsColor"})
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, SubscriptionProduct subscriptionProduct) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_head);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_add);
        if (subscriptionProduct.getProduct_id() != 0 || !TextUtils.isEmpty(subscriptionProduct.getTitle())) {
            imageView.setVisibility(0);
            textView.setVisibility(8);
            C1457d.m21751c(imageView, TextUtils.isEmpty(subscriptionProduct.getImage()) ? subscriptionProduct.getIcon() : subscriptionProduct.getImage());
            return;
        }
        textView.setVisibility(0);
        imageView.setVisibility(8);
        textView.setText(baseViewHolder.getLayoutPosition() == 0 ? "+" : "+\n订阅更多");
    }
}
