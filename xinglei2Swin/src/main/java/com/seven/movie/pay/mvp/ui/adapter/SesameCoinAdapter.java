package com.seven.movie.pay.mvp.ui.adapter;

import android.content.Context;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.pay.R;
import com.seven.movie.pay.mvp.model.entity.rep.LiveConfigResponse.AmountListBean;

public class SesameCoinAdapter extends BaseQuickAdapter<AmountListBean, HLWBaseViewHolder> {
    private static final int NUM = 3;
    private int divideWidth = 6;

    public SesameCoinAdapter() {
        super(R.layout.item_sesame_coins_view);
    }

    public void onBindViewHolder(HLWBaseViewHolder hLWBaseViewHolder, int i) {
        super.onBindViewHolder(hLWBaseViewHolder, i);
    }

    protected void convert(HLWBaseViewHolder hLWBaseViewHolder, AmountListBean amountListBean) {
        int color;
        hLWBaseViewHolder.setBackgroundRes(R.id.rl_bg, amountListBean.isSelect() ? R.drawable.tv_sesame_coin_selected_bg : R.drawable.tv_sesame_coin_unselected_bg);
        int i = R.id.tv_seseam_coins;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(amountListBean.getCoin());
        stringBuilder.append("芝麻币");
        hLWBaseViewHolder.setText(i, stringBuilder.toString());
        i = R.id.tv_seseam_coins;
        if (amountListBean.isSelect()) {
            color = ContextCompat.getColor(this.mContext, R.color.text_title);
        } else {
            color = ContextCompat.getColor(this.mContext, R.color.text_66);
        }
        hLWBaseViewHolder.setTextColor(i, color);
        TextView textView = (TextView) hLWBaseViewHolder.getView(R.id.tv_money);
        i = R.id.iv_icon;
        boolean z = !amountListBean.isHasFirstPay() && amountListBean.getGiveAwayQuantity() > 0;
        hLWBaseViewHolder.setGone(i, z);
        Context context = this.mContext;
        hLWBaseViewHolder = new StringBuilder();
        hLWBaseViewHolder.append(amountListBean.getRealAmount());
        hLWBaseViewHolder.append("");
        TextStyleUtils.setSpecialPrice(context, textView, "¥", hLWBaseViewHolder.toString(), 12, 16);
    }
}
