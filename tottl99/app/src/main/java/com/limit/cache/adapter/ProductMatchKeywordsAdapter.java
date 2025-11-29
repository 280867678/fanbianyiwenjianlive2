package com.limit.cache.adapter;

import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.ProductData;
import com.limit.cache.p341h.C5508k;
import com.p486fq.p000x2d5a7ca1.R;
import p006b.p007a.p008k.p009a.C0855a;
import p063c.p089d.p090a.p091j.C1427c;
import p063c.p089d.p090a.p093l.C1444i;
import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class ProductMatchKeywordsAdapter extends BaseQuickAdapter<ProductData, BaseViewHolder> {

    /* renamed from: a */
    private final String f20570a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductMatchKeywordsAdapter(String str, int i) {
        super(i);
        C7234l.m30617e(str, "keywords");
        this.f20570a = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, ProductData productData) {
        int i;
        C7234l.m30617e(baseViewHolder, "helper");
        C7234l.m30617e(productData, "item");
        C1427c.f6839a.mo6742f((ImageView) baseViewHolder.getView(R.id.iv_cover), productData.getIcon());
        baseViewHolder.setText(R.id.tv_tag, productData.getNation());
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_name);
        SpannableString m7377j = C1444i.m7377j(C5508k.m24456f(textView.getContext(), R.color.colorPrimary), productData.getTitle(), this.f20570a);
        C7234l.m30616d(m7377j, "matcherSearchText(getColor(titleView.context, R.color.colorPrimary),\n                item.title, keywords)");
        textView.setText(m7377j);
        baseViewHolder.setText(R.id.tv_hot, productData.getPlays());
        baseViewHolder.setText(R.id.tv_works, productData.getVideos());
        baseViewHolder.setText(R.id.tv_subscriber, productData.getSubscribs() + "");
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_follow);
        if (productData.getIs_subscrib() == 0) {
            textView2.setCompoundDrawablesWithIntrinsicBounds(C0855a.m4860d(this.mContext, R.drawable.bg_subscribe_add), (Drawable) null, (Drawable) null, (Drawable) null);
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
