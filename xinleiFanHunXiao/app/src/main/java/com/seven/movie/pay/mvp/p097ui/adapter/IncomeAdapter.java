package com.seven.movie.pay.mvp.p097ui.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.common.use.util.StringUtils;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.model.entity.rep.PromotionRecordp;

/* renamed from: com.seven.movie.pay.mvp.ui.adapter.IncomeAdapter */
/* loaded from: classes2.dex */
public class IncomeAdapter extends BaseQuickAdapter<PromotionRecordp, BaseViewHolder> {
    public IncomeAdapter() {
        super(C5080R.C5087layout.item_income);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, PromotionRecordp promotionRecordp) {
        baseViewHolder.setText(C5080R.C5085id.tv_user, StringUtils.emptyString(promotionRecordp.getTelephone()));
        int i = C5080R.C5085id.tv_rank;
        baseViewHolder.setText(i, StringUtils.emptyString(promotionRecordp.getLevel() + ""));
        baseViewHolder.setText(C5080R.C5085id.tv_income, StringUtils.emptyString(MoneyUtils.getRealMoneyCent((long) promotionRecordp.getTotalSettlement())));
        baseViewHolder.setText(C5080R.C5085id.tv_time, StringUtils.emptyString(promotionRecordp.getDate()));
    }
}
