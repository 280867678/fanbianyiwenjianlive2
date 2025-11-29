package com.limit.cache.adapter;

import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.RechargeListData;
import com.p490wr.p491xf0493707.R;
import p063c.p089d.p090a.p091j.C1457d;

/* loaded from: classes.dex */
public class RechargePayAdapter extends BaseQuickAdapter<RechargeListData, BaseViewHolder> {
    public RechargePayAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, RechargeListData rechargeListData) {
        baseViewHolder.setText(R.id.tv_item_recharge_pay, rechargeListData.getShow_name());
        C1457d.m21753a(rechargeListData.getLogo(), (ImageView) baseViewHolder.getView(R.id.iv_item_recharge_pay), R.drawable.ic_head_l);
        baseViewHolder.setBackgroundRes(R.id.iv_check, rechargeListData.isChecked() ? R.drawable.icon_checked : R.drawable.icon_uncheck);
    }
}
