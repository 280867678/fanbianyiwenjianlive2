package com.limit.cache.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.ProductData;
import com.limit.cache.p346h.C5677p;
import com.p490wr.p491xf0493707.R;
import p006b.p007a.p008k.p009a.C0881a;
import p063c.p089d.p090a.p091j.C1457d;
import p063c.p089d.p090a.p093l.C1465a0;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class ProductAdapter extends BaseQuickAdapter<ProductData, BaseViewHolder> {
    public ProductAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, ProductData productData) {
        Context context;
        int i;
        C7603l.m1980e(baseViewHolder, "helper");
        C7603l.m1980e(productData, "item");
        C1457d.f6844a.m21744g((ImageView) baseViewHolder.getView(R.id.iv_cover), productData.getIcon(), 10);
        baseViewHolder.setText(R.id.tv_tag, productData.getNation());
        baseViewHolder.setText(R.id.tv_name, C1465a0.m21725f(productData.getTitle(), 14));
        baseViewHolder.setText(R.id.tv_hot, productData.getPlays());
        baseViewHolder.setText(R.id.tv_works, productData.getVideos());
        baseViewHolder.setText(R.id.tv_subscriber, productData.getSubscribs() + "");
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_follow);
        if (productData.getIs_subscrib() == 0) {
            textView.setCompoundDrawablesWithIntrinsicBounds(C0881a.m23785d(this.mContext, R.drawable.bg_subscribe_add), (Drawable) null, (Drawable) null, (Drawable) null);
            baseViewHolder.setBackgroundRes(R.id.tv_follow, R.drawable.shape_pink_r15);
            baseViewHolder.setText(R.id.tv_follow, R.string.subscribe);
            context = this.mContext;
            i = R.color.white;
        } else {
            baseViewHolder.setBackgroundRes(R.id.tv_follow, R.drawable.shape_gay_f5f5f5_r15);
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            baseViewHolder.setText(R.id.tv_follow, R.string.has_subscribe);
            context = this.mContext;
            i = R.color.color_999999;
        }
        baseViewHolder.setTextColor(R.id.tv_follow, C5677p.m7640f(context, i));
        baseViewHolder.addOnClickListener(R.id.tv_follow);
    }
}
