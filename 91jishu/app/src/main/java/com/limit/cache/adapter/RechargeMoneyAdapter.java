package com.limit.cache.adapter;

import android.widget.LinearLayout;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.RechargeMoney;
import com.p481cw.p482x173d658.R;
import p421f.p435x.p437c.C7261l;

/* loaded from: classes.dex */
public final class RechargeMoneyAdapter extends BaseQuickAdapter<RechargeMoney, BaseViewHolder> {
    public RechargeMoneyAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, RechargeMoney rechargeMoney) {
        String string;
        C7261l.m1863e(baseViewHolder, "helper");
        C7261l.m1863e(rechargeMoney, "item");
        ((LinearLayout) baseViewHolder.getView(R.id.lly_item_recharge_money)).setBackgroundResource(rechargeMoney.isChecked() ? R.drawable.bg_pay_money_checked : R.drawable.bg_pay_money_un_checked);
        baseViewHolder.setText(R.id.tv_money, rechargeMoney.getPrice());
        if (rechargeMoney.getPrice_give() != 0) {
            baseViewHolder.setGone(R.id.tv_benefit, true);
            string = this.mContext.getString(R.string.give_money, Integer.valueOf(rechargeMoney.getPrice_give()));
        } else if (C7261l.m1867a(rechargeMoney.getPrice_per(), "0")) {
            baseViewHolder.setGone(R.id.tv_benefit, false);
            return;
        } else {
            baseViewHolder.setGone(R.id.tv_benefit, true);
            string = (char) 36865 + rechargeMoney.getPrice_per() + '%';
        }
        baseViewHolder.setText(R.id.tv_benefit, string);
    }
}
