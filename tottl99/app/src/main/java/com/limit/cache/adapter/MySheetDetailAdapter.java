package com.limit.cache.adapter;

import android.content.Context;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.SheetDetail;
import com.limit.cache.p337d.C5358m;
import com.p486fq.p000x2d5a7ca1.R;
import p063c.p089d.p090a.p091j.C1427c;
import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class MySheetDetailAdapter extends BaseQuickAdapter<SheetDetail.VideoSheet, BaseViewHolder> {

    /* renamed from: a */
    private boolean f20569a;

    public MySheetDetailAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, SheetDetail.VideoSheet videoSheet) {
        C7234l.m30617e(baseViewHolder, "helper");
        C7234l.m30617e(videoSheet, "item");
        baseViewHolder.setText(R.id.tv_name, videoSheet.getTitle());
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_cover);
        baseViewHolder.setGone(R.id.iv_check, this.f20569a);
        baseViewHolder.setBackgroundRes(R.id.iv_check, videoSheet.isCheck() ? R.drawable.icon_checked : R.drawable.icon_uncheck);
        C1427c.f6839a.mo6742f(imageView, videoSheet.getCover());
        Context context = this.mContext;
        C7234l.m30616d(context, "mContext");
        String price = videoSheet.getPrice();
        C7234l.m30616d(price, "item.price");
        C5358m.m23905m(baseViewHolder, context, price, videoSheet.getType(), videoSheet.getIs_buy());
    }

    /* renamed from: b */
    public final boolean mo19282b() {
        return this.f20569a;
    }

    /* renamed from: c */
    public final void mo19283c(boolean z) {
        this.f20569a = z;
        notifyDataSetChanged();
    }
}
