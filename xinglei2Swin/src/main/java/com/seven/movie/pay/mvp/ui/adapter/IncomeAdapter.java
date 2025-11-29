package com.seven.movie.pay.mvp.ui.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.common.use.util.StringUtils;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.seven.movie.pay.R;
import com.seven.movie.pay.mvp.model.entity.rep.PromotionRecordp;

public class IncomeAdapter extends BaseQuickAdapter<PromotionRecordp, BaseViewHolder> {
    public IncomeAdapter() {
        super(R.layout.item_income);
    }

    protected void convert(BaseViewHolder baseViewHolder, PromotionRecordp promotionRecordp) {
        baseViewHolder.setText(R.id.tv_user, StringUtils.emptyString(promotionRecordp.getTelephone()));
        int i = R.id.tv_rank;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(promotionRecordp.getLevel());
        stringBuilder.append("");
        baseViewHolder.setText(i, StringUtils.emptyString(stringBuilder.toString()));
        baseViewHolder.setText(R.id.tv_income, StringUtils.emptyString(MoneyUtils.getRealMoneyCent((long) promotionRecordp.getTotalSettlement())));
        baseViewHolder.setText(R.id.tv_time, StringUtils.emptyString(promotionRecordp.getDate()));
    }
}
