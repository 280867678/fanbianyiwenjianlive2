package com.limit.cache.adapter;

import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.SheetData;
import com.p481cw.p482x173d658.R;
import p063c.p089d.p090a.p091j.C1445c;
import p063c.p089d.p090a.p093l.C1482y;

/* loaded from: classes.dex */
public class SheetHeaderAdapter extends BaseQuickAdapter<SheetData.SheetHeader, BaseViewHolder> {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, SheetData.SheetHeader sheetHeader) {
        baseViewHolder.setText(R.id.tvNum, C1482y.m20594d(sheetHeader.getRead_num()));
        baseViewHolder.setText(R.id.tvName, sheetHeader.getTitle());
        C1445c.m20708c((ImageView) baseViewHolder.getView(R.id.iv_ads), sheetHeader.getCover());
    }
}
