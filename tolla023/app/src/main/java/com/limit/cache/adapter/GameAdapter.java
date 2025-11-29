package com.limit.cache.adapter;

import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.ObGameData;
import com.p490wr.p491xf0493707.R;
import p063c.p089d.p090a.p091j.C1457d;

/* loaded from: classes.dex */
public class GameAdapter extends BaseQuickAdapter<ObGameData, BaseViewHolder> {
    public GameAdapter() {
        super((int) R.layout.item_game);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, ObGameData obGameData) {
        baseViewHolder.setText(R.id.tv_title, obGameData.getName());
        C1457d.m21751c((ImageView) baseViewHolder.getView(R.id.iv_game), obGameData.getImg_index());
    }
}
