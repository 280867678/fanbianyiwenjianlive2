package com.seven.movie.user.mvp.adapter;

import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.user.R;
import com.seven.movie.user.mvp.model.entity.rep.RedemptionMyCodep;

/* loaded from: classes6.dex */
public class RedemptionMyCodeAdapter extends HLWBaseAdapter<RedemptionMyCodep, HLWBaseViewHolder> {
    public String getState(int i) {
        return i == 2 ? "兑换失败" : "已兑换";
    }

    public RedemptionMyCodeAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(HLWBaseViewHolder hLWBaseViewHolder, RedemptionMyCodep redemptionMyCodep) {
        hLWBaseViewHolder.setGone(R.id.ll_not_exchange, false);
        hLWBaseViewHolder.setGone(R.id.ll_exchange, false);
        if (redemptionMyCodep.getExchange() == 0) {
            hLWBaseViewHolder.setGone(R.id.ll_not_exchange, true);
            int i = R.id.tv_code_1;
            hLWBaseViewHolder.setText(i, redemptionMyCodep.getCode() + "");
            hLWBaseViewHolder.addOnClickListener(R.id.tv_copy);
        } else if (redemptionMyCodep.getExchange() >= 1) {
            hLWBaseViewHolder.setGone(R.id.ll_exchange, true);
            hLWBaseViewHolder.setText(R.id.tv_state, getState(redemptionMyCodep.getExchange()));
            int i2 = R.id.tv_code_2;
            hLWBaseViewHolder.setText(i2, redemptionMyCodep.getCode() + "");
            int i3 = R.id.tv_exchange_user;
            hLWBaseViewHolder.setText(i3, redemptionMyCodep.getUserId() + "");
            hLWBaseViewHolder.setText(R.id.tv_exchange_time, redemptionMyCodep.getModifyTime());
        }
    }
}
