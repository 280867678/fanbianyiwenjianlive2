package com.limit.cache.adapter;

import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.DzData;
import com.p490wr.p491xf0493707.R;
import p063c.p089d.p090a.p091j.C1457d;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class GameListAdapter extends BaseQuickAdapter<DzData, BaseViewHolder> {
    public GameListAdapter() {
        super((int) R.layout.item_game_list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, DzData dzData) {
        C7603l.m1980e(baseViewHolder, "helper");
        C7603l.m1980e(dzData, "item");
        C1457d.f6844a.m21745f((ImageView) baseViewHolder.getView(R.id.iv_game), dzData.getMobileUrl());
        baseViewHolder.setText(R.id.tv_name, dzData.getZhGname());
    }
}
