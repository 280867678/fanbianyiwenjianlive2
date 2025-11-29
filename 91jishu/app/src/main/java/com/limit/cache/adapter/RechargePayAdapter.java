package com.limit.cache.adapter;

import android.widget.ImageView;
import android.widget.LinearLayout;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.RechargeListData;
import com.p481cw.p482x173d658.R;
import p063c.p089d.p090a.p091j.C1445c;

/* loaded from: classes.dex */
public class RechargePayAdapter extends BaseQuickAdapter<RechargeListData, BaseViewHolder> {
    public RechargePayAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, RechargeListData rechargeListData) {
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(R.id.lly_item_recharge_pay);
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_item_recharge_pay);
        baseViewHolder.setText(R.id.tv_item_recharge_pay, rechargeListData.getShow_name());
        linearLayout.setBackgroundResource(rechargeListData.isChecked() ? R.drawable.bg_pay_money_checked : R.drawable.bg_pay_money_un_checked);
        C1445c.m20710a(rechargeListData.getLogo(), imageView, R.drawable.ic_head_l);
    }
}
