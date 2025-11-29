package com.limit.cache.adapter;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.AdDataItem;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p343f.C5584d;
import com.p490wr.p491xf0493707.R;
import java.util.List;
import p063c.p089d.p090a.p091j.C1457d;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class ActivityAdapter extends BaseQuickAdapter<AdDataItem, BaseViewHolder> {
    public ActivityAdapter(int i, List<AdDataItem> list) {
        super(i, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final void m8767b(ImageView imageView, AdDataItem adDataItem, View view) {
        String str = null;
        C5584d.f23406a.m7850a((Activity) imageView.getContext(), adDataItem == null ? null : adDataItem.getId());
        Context context = imageView.getContext();
        String url = adDataItem == null ? null : adDataItem.getUrl();
        if (adDataItem != null) {
            str = adDataItem.getTitle();
        }
        C5477j.m8297p(context, url, str, true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, final AdDataItem adDataItem) {
        C7603l.m1980e(baseViewHolder, "helper");
        final ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_head);
        String str = null;
        baseViewHolder.setText(R.id.tv_name, adDataItem == null ? null : adDataItem.getTitle());
        C1457d.C1458a c1458a = C1457d.f6844a;
        if (adDataItem != null) {
            str = adDataItem.getPic();
        }
        c1458a.m21745f(imageView, str);
        baseViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.adapter.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ActivityAdapter.m8767b(imageView, adDataItem, view);
            }
        });
    }
}
