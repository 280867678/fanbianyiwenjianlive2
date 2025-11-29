package com.seven.movie.agent.mvp.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.common.use.util.StringUtils;
import com.seven.movie.agent.C3715R;
import com.seven.movie.agent.mvp.model.rep.PromotionRecordp;
import com.seven.movie.commonservice.utils.MoneyUtils;

/* loaded from: classes9.dex */
public class IncomeDetailAdapter extends BaseQuickAdapter<PromotionRecordp, BaseViewHolder> {
    public IncomeDetailAdapter() {
        super(C3715R.C3722layout.item_detail_income);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, PromotionRecordp promotionRecordp) {
        baseViewHolder.setText(C3715R.C3720id.tv_user, StringUtils.emptyString(promotionRecordp.getTelephone()));
        int i = C3715R.C3720id.tv_rank;
        baseViewHolder.setText(i, StringUtils.emptyString(promotionRecordp.getLevel() + ""));
        baseViewHolder.setText(C3715R.C3720id.tv_income, StringUtils.emptyString(MoneyUtils.getRealMoneyCent((long) promotionRecordp.getTotalSettlement())));
        baseViewHolder.setText(C3715R.C3720id.tv_time, StringUtils.emptyString(promotionRecordp.getDate()));
    }
}
