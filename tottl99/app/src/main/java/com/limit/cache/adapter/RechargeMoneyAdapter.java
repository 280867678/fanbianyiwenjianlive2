package com.limit.cache.adapter;

import android.widget.LinearLayout;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.RechargeMoney;
import com.p486fq.p000x2d5a7ca1.R;
import p423f.p437x.p439c.C7234l;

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
        C7234l.m30617e(baseViewHolder, "helper");
        C7234l.m30617e(rechargeMoney, "item");
        ((LinearLayout) baseViewHolder.getView(R.id.lly_item_recharge_money)).setBackgroundResource(rechargeMoney.isChecked() ? R.drawable.bg_pay_money_checked : R.drawable.bg_pay_money_un_checked);
        baseViewHolder.setText(R.id.tv_money, rechargeMoney.getPrice());
        if (rechargeMoney.getPrice_give() != 0) {
            baseViewHolder.setGone(R.id.tv_benefit, true);
            string = this.mContext.getString(R.string.give_money, Integer.valueOf(rechargeMoney.getPrice_give()));
        } else if (C7234l.m30613a(rechargeMoney.getPrice_per(), "0")) {
            baseViewHolder.setGone(R.id.tv_benefit, false);
            return;
        } else {
            baseViewHolder.setGone(R.id.tv_benefit, true);
            string = (char) 36865 + rechargeMoney.getPrice_per() + '%';
        }
        baseViewHolder.setText(R.id.tv_benefit, string);
    }
}
