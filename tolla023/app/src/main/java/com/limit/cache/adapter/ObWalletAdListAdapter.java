package com.limit.cache.adapter;

import android.annotation.SuppressLint;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.R$id;
import com.limit.cache.bean.Banner;
import com.p490wr.p491xf0493707.R;
import p063c.p089d.p090a.p091j.C1457d;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class ObWalletAdListAdapter extends BaseQuickAdapter<Banner, BaseViewHolder> {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    @SuppressLint({"SetTextI18n"})
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, Banner banner) {
        C7603l.m1980e(baseViewHolder, "helper");
        C7603l.m1980e(banner, "item");
        View view = baseViewHolder.itemView;
        ((TextView) view.findViewById(R$id.tv_item_ob_ad_list)).setText(banner.getTitle());
        C1457d.f6844a.m21745f((ImageView) view.findViewById(R$id.iv_item_ob_ad_list), banner.getPic());
        baseViewHolder.addOnClickListener(R.id.tv_item_ob_ad_list);
        baseViewHolder.addOnClickListener(R.id.iv_item_ob_ad_list);
    }
}
