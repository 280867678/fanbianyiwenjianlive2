package com.limit.cache.adapter;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.SubscriptionStart;
import com.p490wr.p491xf0493707.R;
import java.util.List;
import p063c.p089d.p090a.p091j.C1457d;

/* loaded from: classes.dex */
public class SubscriptionStartAdapter extends BaseQuickAdapter<SubscriptionStart, BaseViewHolder> {
    public SubscriptionStartAdapter(int i, List<SubscriptionStart> list) {
        super(i, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    @SuppressLint({"ResourceAsColor"})
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, SubscriptionStart subscriptionStart) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_head);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_add);
        if (TextUtils.isEmpty(subscriptionStart.getStar_id())) {
            textView.setVisibility(0);
            imageView.setVisibility(8);
            baseViewHolder.setText(R.id.tv_name, baseViewHolder.getLayoutPosition() == 0 ? "" : "关注更多");
            return;
        }
        imageView.setVisibility(0);
        textView.setVisibility(8);
        baseViewHolder.setText(R.id.tv_name, subscriptionStart.getUname());
        C1457d.m21753a(subscriptionStart.getAvatar(), imageView, R.drawable.girl_default);
    }
}
