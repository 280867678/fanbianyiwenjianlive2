package com.limit.cache.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.RechargeDiamondBean;
import com.p490wr.p491xf0493707.R;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class RechargeHistoryAdapter2 extends BaseQuickAdapter<RechargeDiamondBean, BaseViewHolder> {
    public RechargeHistoryAdapter2() {
        super((int) R.layout.item_coin_recharge_history);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, RechargeDiamondBean rechargeDiamondBean) {
        String m1974k;
        C7603l.m1980e(baseViewHolder, "helper");
        baseViewHolder.setImageResource(R.id.ivIcon, R.drawable.icon_wallet_diamond);
        baseViewHolder.setText(R.id.tv_item_recharge_history_title, "钻石充值");
        String str = null;
        baseViewHolder.setText(R.id.tv_item_recharge_history_money, rechargeDiamondBean == null ? null : rechargeDiamondBean.getMoney());
        if (C7603l.m1984a(rechargeDiamondBean == null ? null : rechargeDiamondBean.getCoin_give(), "0")) {
            m1974k = "成功";
        } else {
            m1974k = C7603l.m1974k("成功  赠送钻石：", rechargeDiamondBean == null ? null : rechargeDiamondBean.getCoin_give());
        }
        baseViewHolder.setText(R.id.tv_item_recharge_history_status, m1974k);
        if (rechargeDiamondBean != null) {
            str = rechargeDiamondBean.getDate();
        }
        baseViewHolder.setText(R.id.tv_item_recharge_history_time, str);
    }
}
