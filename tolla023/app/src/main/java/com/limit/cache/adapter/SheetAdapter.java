package com.limit.cache.adapter;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.SheetData;
import com.p490wr.p491xf0493707.R;
import p063c.p089d.p090a.p091j.C1457d;
import p063c.p089d.p090a.p093l.C1465a0;

/* loaded from: classes.dex */
public class SheetAdapter extends BaseQuickAdapter<SheetData.SheetBody.SheetList, BaseViewHolder> {
    public SheetAdapter() {
        super((int) R.layout.item_sheet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, SheetData.SheetBody.SheetList sheetList) {
        baseViewHolder.setText(R.id.tvNum, C1465a0.m21727d(sheetList.getRead_num()));
        C1457d.m21751c((ImageView) baseViewHolder.getView(R.id.iv_cover), sheetList.getCover());
        ((TextView) baseViewHolder.getView(R.id.tv_mv_title)).setText(sheetList.getTitle());
    }
}
