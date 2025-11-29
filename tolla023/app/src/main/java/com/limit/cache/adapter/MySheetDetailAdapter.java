package com.limit.cache.adapter;

import android.content.Context;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.SheetDetail;
import com.limit.cache.p341d.C5484n;
import com.p490wr.p491xf0493707.R;
import p063c.p089d.p090a.p091j.C1457d;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class MySheetDetailAdapter extends BaseQuickAdapter<SheetDetail.VideoSheet, BaseViewHolder> {

    /* renamed from: a */
    private boolean f22927a;

    public MySheetDetailAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, SheetDetail.VideoSheet videoSheet) {
        C7603l.m1980e(baseViewHolder, "helper");
        C7603l.m1980e(videoSheet, "item");
        baseViewHolder.setText(R.id.tv_name, videoSheet.getTitle());
        baseViewHolder.setText(R.id.tv_num, videoSheet.getDuration());
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_cover);
        baseViewHolder.setGone(R.id.iv_check, this.f22927a);
        baseViewHolder.setBackgroundRes(R.id.iv_check, videoSheet.isCheck() ? R.drawable.icon_checked : R.drawable.icon_uncheck);
        C1457d.f6844a.m21745f(imageView, videoSheet.getCover());
        Context context = this.mContext;
        C7603l.m1981d(context, "mContext");
        String price = videoSheet.getPrice();
        C7603l.m1981d(price, "item.price");
        C5484n.m8222m(baseViewHolder, context, price, videoSheet.getType(), videoSheet.getIs_buy());
    }

    /* renamed from: b */
    public final boolean m8646b() {
        return this.f22927a;
    }

    /* renamed from: c */
    public final void m8645c(boolean z) {
        this.f22927a = z;
        notifyDataSetChanged();
    }
}
