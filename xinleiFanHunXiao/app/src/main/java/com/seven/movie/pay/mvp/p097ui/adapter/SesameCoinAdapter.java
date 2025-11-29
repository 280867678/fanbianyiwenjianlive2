package com.seven.movie.pay.mvp.p097ui.adapter;

import android.content.Context;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.model.entity.rep.LiveConfigResponse;

/* renamed from: com.seven.movie.pay.mvp.ui.adapter.SesameCoinAdapter */
/* loaded from: classes2.dex */
public class SesameCoinAdapter extends BaseQuickAdapter<LiveConfigResponse.AmountListBean, HLWBaseViewHolder> {
    private static final int NUM = 3;
    private int divideWidth = 6;

    public SesameCoinAdapter() {
        super(C5080R.C5087layout.item_sesame_coins_view);
    }

    public void onBindViewHolder(HLWBaseViewHolder hLWBaseViewHolder, int i) {
        super.onBindViewHolder((SesameCoinAdapter) hLWBaseViewHolder, i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(HLWBaseViewHolder hLWBaseViewHolder, LiveConfigResponse.AmountListBean amountListBean) {
        hLWBaseViewHolder.setBackgroundRes(C5080R.C5085id.rl_bg, amountListBean.isSelect() ? C5080R.C5084drawable.tv_sesame_coin_selected_bg : C5080R.C5084drawable.tv_sesame_coin_unselected_bg);
        int i = C5080R.C5085id.tv_seseam_coins;
        hLWBaseViewHolder.setText(i, amountListBean.getCoin() + "芝麻币");
        hLWBaseViewHolder.setTextColor(C5080R.C5085id.tv_seseam_coins, amountListBean.isSelect() ? ContextCompat.getColor(this.mContext, C5080R.C5083color.text_title) : ContextCompat.getColor(this.mContext, C5080R.C5083color.text_66));
        TextView textView = (TextView) hLWBaseViewHolder.getView(C5080R.C5085id.tv_money);
        hLWBaseViewHolder.setGone(C5080R.C5085id.iv_icon, !amountListBean.isHasFirstPay() && amountListBean.getGiveAwayQuantity() > 0);
        Context context = this.mContext;
        TextStyleUtils.setSpecialPrice(context, textView, "¥", amountListBean.getRealAmount() + "", 12, 16);
    }
}
