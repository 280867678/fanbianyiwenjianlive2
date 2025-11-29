package com.limit.cache.adapter;

import android.widget.LinearLayout;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.RechargeMoney;
import com.p490wr.p491xf0493707.R;
import p426f.p440x.p442c.C7603l;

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
        C7603l.m1980e(baseViewHolder, "helper");
        C7603l.m1980e(rechargeMoney, "item");
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(R.id.lly_item_recharge_money);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_unit);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_money);
        linearLayout.setBackgroundResource(rechargeMoney.isChecked() ? R.drawable.bg_pay_money_checked : R.drawable.bg_pay_money_un_checked);
        textView2.setSelected(rechargeMoney.isChecked());
        textView.setSelected(rechargeMoney.isChecked());
        baseViewHolder.setText(R.id.tv_money, rechargeMoney.getPrice());
        if (rechargeMoney.getPrice_give() != 0) {
            baseViewHolder.setGone(R.id.tv_benefit, true);
            string = this.mContext.getString(R.string.give_money, Integer.valueOf(rechargeMoney.getPrice_give()));
        } else if (C7603l.m1984a(rechargeMoney.getPrice_per(), "0")) {
            baseViewHolder.setGone(R.id.tv_benefit, false);
            return;
        } else {
            baseViewHolder.setGone(R.id.tv_benefit, true);
            string = (char) 36865 + rechargeMoney.getPrice_per() + '%';
        }
        baseViewHolder.setText(R.id.tv_benefit, string);
    }
}
