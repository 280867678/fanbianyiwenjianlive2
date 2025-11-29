package com.limit.cache.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.RechargeMoney;
import com.p490wr.p491xf0493707.R;

/* loaded from: classes.dex */
public class AgentRechargeMoneyAdapter extends BaseQuickAdapter<RechargeMoney, BaseViewHolder> {
    public AgentRechargeMoneyAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, RechargeMoney rechargeMoney) {
        baseViewHolder.setText(R.id.tv_name, rechargeMoney.getNick_name());
        baseViewHolder.addOnClickListener(R.id.tv_wx);
        baseViewHolder.addOnClickListener(R.id.tv_qq);
    }
}
