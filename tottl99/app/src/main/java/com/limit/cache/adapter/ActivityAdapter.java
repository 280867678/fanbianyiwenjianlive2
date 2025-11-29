package com.limit.cache.adapter;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.AdDataItem;
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p339f.C5446d;
import com.p486fq.p000x2d5a7ca1.R;
import java.util.List;
import p063c.p089d.p090a.p091j.C1427c;
import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class ActivityAdapter extends BaseQuickAdapter<AdDataItem, BaseViewHolder> {
    public ActivityAdapter(int i, List<AdDataItem> list) {
        super(i, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final void m23375b(ImageView imageView, AdDataItem adDataItem, View view) {
        String str = null;
        C5446d.f20950a.mo21078a((Activity) imageView.getContext(), adDataItem == null ? null : adDataItem.getId());
        Context context = imageView.getContext();
        String url = adDataItem == null ? null : adDataItem.getUrl();
        if (adDataItem != null) {
            str = adDataItem.getTitle();
        }
        C5352i.m23834l(context, url, str, true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, final AdDataItem adDataItem) {
        C7234l.m30617e(baseViewHolder, "helper");
        final ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_head);
        String str = null;
        baseViewHolder.setText(R.id.tv_name, adDataItem == null ? null : adDataItem.getTitle());
        C1427c.C1428a c1428a = C1427c.f6839a;
        if (adDataItem != null) {
            str = adDataItem.getPic();
        }
        c1428a.mo6742f(imageView, str);
        baseViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.adapter.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ActivityAdapter.m23375b(imageView, adDataItem, view);
            }
        });
    }
}
