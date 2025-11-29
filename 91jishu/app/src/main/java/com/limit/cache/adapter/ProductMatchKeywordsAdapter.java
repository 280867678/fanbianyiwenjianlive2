package com.limit.cache.adapter;

import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.ProductData;
import com.limit.cache.p340h.C5534k;
import com.p481cw.p482x173d658.R;
import p006b.p007a.p008k.p009a.C0873a;
import p063c.p089d.p090a.p091j.C1445c;
import p063c.p089d.p090a.p093l.C1462i;
import p421f.p435x.p437c.C7261l;

/* loaded from: classes.dex */
public final class ProductMatchKeywordsAdapter extends BaseQuickAdapter<ProductData, BaseViewHolder> {

    /* renamed from: a */
    private final String f22723a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductMatchKeywordsAdapter(String str, int i) {
        super(i);
        C7261l.m1863e(str, "keywords");
        this.f22723a = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, ProductData productData) {
        int i;
        C7261l.m1863e(baseViewHolder, "helper");
        C7261l.m1863e(productData, "item");
        C1445c.f6845a.m20702f((ImageView) baseViewHolder.getView(R.id.iv_cover), productData.getIcon());
        baseViewHolder.setText(R.id.tv_tag, productData.getNation());
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_name);
        SpannableString m20663j = C1462i.m20663j(C5534k.m6985f(textView.getContext(), R.color.colorPrimary), productData.getTitle(), this.f22723a);
        C7261l.m1864d(m20663j, "matcherSearchText(getColor(titleView.context, R.color.colorPrimary),\n                item.title, keywords)");
        textView.setText(m20663j);
        baseViewHolder.setText(R.id.tv_hot, productData.getPlays());
        baseViewHolder.setText(R.id.tv_works, productData.getVideos());
        baseViewHolder.setText(R.id.tv_subscriber, productData.getSubscribs() + "");
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_follow);
        if (productData.getIs_subscrib() == 0) {
            textView2.setCompoundDrawablesWithIntrinsicBounds(C0873a.m22740d(this.mContext, R.drawable.bg_subscribe_add), (Drawable) null, (Drawable) null, (Drawable) null);
            baseViewHolder.setBackgroundRes(R.id.tv_follow, R.drawable.normal_btn_selector);
            i = R.string.subscribe;
        } else {
            baseViewHolder.setBackgroundRes(R.id.tv_follow, R.drawable.normal_btn_gray);
            textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            i = R.string.has_subscribe;
        }
        baseViewHolder.setText(R.id.tv_follow, i);
        baseViewHolder.addOnClickListener(R.id.tv_follow);
    }
}
