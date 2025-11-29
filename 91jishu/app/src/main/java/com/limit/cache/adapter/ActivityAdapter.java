package com.limit.cache.adapter;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.AdDataItem;
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p338f.C5472d;
import com.p481cw.p482x173d658.R;
import java.util.List;
import p063c.p089d.p090a.p091j.C1445c;
import p421f.p435x.p437c.C7261l;

/* loaded from: classes.dex */
public final class ActivityAdapter extends BaseQuickAdapter<AdDataItem, BaseViewHolder> {
    public ActivityAdapter(int i, List<AdDataItem> list) {
        super(i, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final void m7857b(ImageView imageView, AdDataItem adDataItem, View view) {
        String str = null;
        C5472d.f23102a.m7112a((Activity) imageView.getContext(), adDataItem == null ? null : adDataItem.getId());
        Context context = imageView.getContext();
        String url = adDataItem == null ? null : adDataItem.getUrl();
        if (adDataItem != null) {
            str = adDataItem.getTitle();
        }
        C5377i.m7502l(context, url, str, true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, final AdDataItem adDataItem) {
        C7261l.m1863e(baseViewHolder, "helper");
        final ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_head);
        String str = null;
        baseViewHolder.setText(R.id.tv_name, adDataItem == null ? null : adDataItem.getTitle());
        C1445c.C1446a c1446a = C1445c.f6845a;
        if (adDataItem != null) {
            str = adDataItem.getPic();
        }
        c1446a.m20702f(imageView, str);
        baseViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.adapter.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ActivityAdapter.m7857b(imageView, adDataItem, view);
            }
        });
    }
}
