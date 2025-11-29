package com.limit.cache.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.ProductData;
import com.limit.cache.p346h.C5677p;
import com.p490wr.p491xf0493707.R;
import p006b.p007a.p008k.p009a.C0881a;
import p063c.p089d.p090a.p091j.C1457d;
import p063c.p089d.p090a.p093l.C1478j;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class ProductMatchKeywordsAdapter extends BaseQuickAdapter<ProductData, BaseViewHolder> {

    /* renamed from: a */
    private final String f22929a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductMatchKeywordsAdapter(String str, int i) {
        super(i);
        C7603l.m1980e(str, "keywords");
        this.f22929a = str;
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
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_name);
        SpannableString m21680n = C1478j.m21680n(C5677p.m7640f(textView.getContext(), R.color.colorPrimary), productData.getTitle(), this.f22929a);
        C7603l.m1981d(m21680n, "matcherSearchText(getColor(titleView.context, R.color.colorPrimary),\n                item.title, keywords)");
        textView.setText(m21680n);
        baseViewHolder.setText(R.id.tv_hot, productData.getPlays());
        baseViewHolder.setText(R.id.tv_works, productData.getVideos());
        baseViewHolder.setText(R.id.tv_subscriber, productData.getSubscribs() + "");
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_follow);
        if (productData.getIs_subscrib() == 0) {
            textView2.setCompoundDrawablesWithIntrinsicBounds(C0881a.m23785d(this.mContext, R.drawable.bg_subscribe_add), (Drawable) null, (Drawable) null, (Drawable) null);
            baseViewHolder.setBackgroundRes(R.id.tv_follow, R.drawable.shape_pink_r15);
            baseViewHolder.setText(R.id.tv_follow, R.string.subscribe);
            context = this.mContext;
            i = R.color.white;
        } else {
            baseViewHolder.setBackgroundRes(R.id.tv_follow, R.drawable.shape_gay_f5f5f5_r15);
            textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            baseViewHolder.setText(R.id.tv_follow, R.string.has_subscribe);
            context = this.mContext;
            i = R.color.color_999999;
        }
        baseViewHolder.setTextColor(R.id.tv_follow, C5677p.m7640f(context, i));
        baseViewHolder.addOnClickListener(R.id.tv_follow);
    }
}
