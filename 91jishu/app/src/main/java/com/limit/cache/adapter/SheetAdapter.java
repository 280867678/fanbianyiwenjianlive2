package com.limit.cache.adapter;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.SheetData;
import com.p481cw.p482x173d658.R;
import p063c.p089d.p090a.p091j.C1445c;
import p063c.p089d.p090a.p093l.C1482y;

/* loaded from: classes.dex */
public class SheetAdapter extends BaseQuickAdapter<SheetData.SheetBody.SheetList, BaseViewHolder> {
    public SheetAdapter() {
        super((int) R.layout.item_sheet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, SheetData.SheetBody.SheetList sheetList) {
        baseViewHolder.setText(R.id.tvNum, C1482y.m20594d(sheetList.getRead_num()));
        C1445c.m20708c((ImageView) baseViewHolder.getView(R.id.iv_cover), sheetList.getCover());
        ((TextView) baseViewHolder.getView(R.id.tv_mv_title)).setText(sheetList.getTitle());
    }
}
