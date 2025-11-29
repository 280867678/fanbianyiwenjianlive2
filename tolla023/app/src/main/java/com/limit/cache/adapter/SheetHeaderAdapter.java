package com.limit.cache.adapter;

import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.SheetData;
import com.p490wr.p491xf0493707.R;
import p063c.p089d.p090a.p091j.C1457d;
import p063c.p089d.p090a.p093l.C1465a0;

/* loaded from: classes.dex */
public class SheetHeaderAdapter extends BaseQuickAdapter<SheetData.SheetHeader, BaseViewHolder> {
    public SheetHeaderAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, SheetData.SheetHeader sheetHeader) {
        baseViewHolder.setText(R.id.tvNum, C1465a0.m21727d(sheetHeader.getRead_num()));
        baseViewHolder.setText(R.id.tvName, sheetHeader.getTitle());
        C1457d.m21751c((ImageView) baseViewHolder.getView(R.id.iv_ads), sheetHeader.getCover());
    }
}
