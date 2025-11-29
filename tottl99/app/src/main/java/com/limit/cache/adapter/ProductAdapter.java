package com.limit.cache.adapter;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.ProductData;
import com.p486fq.p000x2d5a7ca1.R;
import p006b.p007a.p008k.p009a.C0855a;
import p063c.p089d.p090a.p091j.C1427c;
import p063c.p089d.p090a.p093l.C1464y;
import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class ProductAdapter extends BaseQuickAdapter<ProductData, BaseViewHolder> {
    public ProductAdapter(int i) {
        super(i);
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
        baseViewHolder.setText(R.id.tv_name, C1464y.m7452e(productData.getTitle(), 14));
        baseViewHolder.setText(R.id.tv_hot, productData.getPlays());
        baseViewHolder.setText(R.id.tv_works, productData.getVideos());
        baseViewHolder.setText(R.id.tv_subscriber, productData.getSubscribs() + "");
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_follow);
        if (productData.getIs_subscrib() == 0) {
            textView.setCompoundDrawablesWithIntrinsicBounds(C0855a.m4860d(this.mContext, R.drawable.bg_subscribe_add), (Drawable) null, (Drawable) null, (Drawable) null);
            baseViewHolder.setBackgroundRes(R.id.tv_follow, R.drawable.normal_btn_selector);
            i = R.string.subscribe;
        } else {
            baseViewHolder.setBackgroundRes(R.id.tv_follow, R.drawable.normal_btn_gray);
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            i = R.string.has_subscribe;
        }
        baseViewHolder.setText(R.id.tv_follow, i);
        baseViewHolder.addOnClickListener(R.id.tv_follow);
    }
}
