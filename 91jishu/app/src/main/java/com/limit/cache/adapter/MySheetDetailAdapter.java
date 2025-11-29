package com.limit.cache.adapter;

import android.content.Context;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.SheetDetail;
import com.limit.cache.p336d.C5383m;
import com.p481cw.p482x173d658.R;
import p063c.p089d.p090a.p091j.C1445c;
import p421f.p435x.p437c.C7261l;

/* loaded from: classes.dex */
public final class MySheetDetailAdapter extends BaseQuickAdapter<SheetDetail.VideoSheet, BaseViewHolder> {

    /* renamed from: a */
    private boolean f22722a;

    public MySheetDetailAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, SheetDetail.VideoSheet videoSheet) {
        C7261l.m1863e(baseViewHolder, "helper");
        C7261l.m1863e(videoSheet, "item");
        baseViewHolder.setText(R.id.tv_name, videoSheet.getTitle());
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_cover);
        baseViewHolder.setGone(R.id.iv_check, this.f22722a);
        baseViewHolder.setBackgroundRes(R.id.iv_check, videoSheet.isCheck() ? R.drawable.icon_checked : R.drawable.icon_uncheck);
        C1445c.f6845a.m20702f(imageView, videoSheet.getCover());
        Context context = this.mContext;
        C7261l.m1864d(context, "mContext");
        String price = videoSheet.getPrice();
        C7261l.m1864d(price, "item.price");
        C5383m.m7430m(baseViewHolder, context, price, videoSheet.getType(), videoSheet.getIs_buy());
    }

    /* renamed from: b */
    public final boolean m7763b() {
        return this.f22722a;
    }

    /* renamed from: c */
    public final void m7762c(boolean z) {
        this.f22722a = z;
        notifyDataSetChanged();
    }
}
