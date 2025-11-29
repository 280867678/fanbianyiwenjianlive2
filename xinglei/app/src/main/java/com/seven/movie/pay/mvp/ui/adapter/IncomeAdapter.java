package com.seven.movie.pay.mvp.ui.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.common.use.util.StringUtils;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.seven.movie.pay.R;
import com.seven.movie.pay.mvp.model.entity.rep.PromotionRecordp;

/* loaded from: classes2.dex */
public class IncomeAdapter extends BaseQuickAdapter<PromotionRecordp, BaseViewHolder> {
    public IncomeAdapter() {
        super(R.layout.item_income);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, PromotionRecordp promotionRecordp) {
        baseViewHolder.setText(R.id.tv_user, StringUtils.emptyString(promotionRecordp.getTelephone()));
        int i = R.id.tv_rank;
        baseViewHolder.setText(i, StringUtils.emptyString(promotionRecordp.getLevel() + ""));
        baseViewHolder.setText(R.id.tv_income, StringUtils.emptyString(MoneyUtils.getRealMoneyCent((long) promotionRecordp.getTotalSettlement())));
        baseViewHolder.setText(R.id.tv_time, StringUtils.emptyString(promotionRecordp.getDate()));
    }
}
