package com.seven.movie.pay.mvp.ui.adapter;

import android.content.Context;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.pay.R;
import com.seven.movie.pay.mvp.model.entity.rep.LiveConfigResponse;

/* loaded from: classes2.dex */
public class SesameCoinAdapter extends BaseQuickAdapter<LiveConfigResponse.AmountListBean, HLWBaseViewHolder> {
    private static final int NUM = 3;
    private int divideWidth = 6;

    public SesameCoinAdapter() {
        super(R.layout.item_sesame_coins_view);
    }

    public void onBindViewHolder(HLWBaseViewHolder hLWBaseViewHolder, int i) {
        super.onBindViewHolder((SesameCoinAdapter) hLWBaseViewHolder, i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(HLWBaseViewHolder hLWBaseViewHolder, LiveConfigResponse.AmountListBean amountListBean) {
        hLWBaseViewHolder.setBackgroundRes(R.id.rl_bg, amountListBean.isSelect() ? R.drawable.tv_sesame_coin_selected_bg : R.drawable.tv_sesame_coin_unselected_bg);
        int i = R.id.tv_seseam_coins;
        hLWBaseViewHolder.setText(i, amountListBean.getCoin() + "芝麻币");
        hLWBaseViewHolder.setTextColor(R.id.tv_seseam_coins, amountListBean.isSelect() ? ContextCompat.getColor(this.mContext, R.color.text_title) : ContextCompat.getColor(this.mContext, R.color.text_66));
        TextView textView = (TextView) hLWBaseViewHolder.getView(R.id.tv_money);
        hLWBaseViewHolder.setGone(R.id.iv_icon, !amountListBean.isHasFirstPay() && amountListBean.getGiveAwayQuantity() > 0);
        Context context = this.mContext;
        TextStyleUtils.setSpecialPrice(context, textView, "¥", amountListBean.getRealAmount() + "", 12, 16);
    }
}
