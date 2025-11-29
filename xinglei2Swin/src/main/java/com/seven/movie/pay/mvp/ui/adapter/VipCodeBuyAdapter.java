package com.seven.movie.pay.mvp.ui.adapter;

import android.content.Context;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.StringUtils;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonres.widget.MiddleLineTextView;
import com.seven.movie.pay.R;
import com.seven.movie.pay.mvp.model.entity.rep.ExchangeCodep;
import java.util.HashMap;
import java.util.Map;

public class VipCodeBuyAdapter extends BaseQuickAdapter<ExchangeCodep, HLWBaseViewHolder> {
    public Map<Integer, Integer> map;

    public VipCodeBuyAdapter() {
        super(R.layout.item_vip_code_view);
        initResId();
    }

    protected void convert(HLWBaseViewHolder hLWBaseViewHolder, ExchangeCodep exchangeCodep) {
        hLWBaseViewHolder.setBackgroundRes(R.id.rl_bg, exchangeCodep.isSelect() ? R.drawable.tv_sesame_coin_selected_bg : R.drawable.tv_sesame_coin_unselected_bg);
        int i = R.id.tv_code_num;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("兑换码x");
        stringBuilder.append(exchangeCodep.getAgentNumber());
        hLWBaseViewHolder.setText(i, StringUtils.emptyString(stringBuilder.toString()));
        i = R.id.tv_old_price;
        stringBuilder = new StringBuilder();
        stringBuilder.append("原价:");
        stringBuilder.append(exchangeCodep.getBuyPrice() * exchangeCodep.getAgentNumber());
        hLWBaseViewHolder.setText(i, stringBuilder.toString());
        if (exchangeCodep.isHasFirstPay() || exchangeCodep.getGiveAwayQuantity() <= 0) {
            i = R.id.tv_decrease_price;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("立赚¥");
            stringBuilder2.append((exchangeCodep.getBuyPrice() - exchangeCodep.getDiscountPrice()) * exchangeCodep.getAgentNumber());
            hLWBaseViewHolder.setText(i, stringBuilder2.toString());
            hLWBaseViewHolder.setGone(R.id.iv_first_charge, false);
            hLWBaseViewHolder.setGone(R.id.ll_decrease_price, true);
        } else {
            hLWBaseViewHolder.setGone(R.id.iv_first_charge, true);
            hLWBaseViewHolder.setGone(R.id.ll_decrease_price, false);
        }
        TextView textView = (TextView) hLWBaseViewHolder.getView(R.id.tv_special_price);
        Context context = this.mContext;
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(exchangeCodep.getDiscountPrice() * exchangeCodep.getAgentNumber());
        stringBuilder3.append("");
        TextStyleUtils.setSpecialPrice(context, textView, "特价:¥", stringBuilder3.toString(), 14, 22);
        ((MiddleLineTextView) hLWBaseViewHolder.getView(R.id.tv_old_price)).setColor(ContextCompat.getColor(this.mContext, R.color.text_9f));
    }

    public void initResId() {
        this.map = new HashMap();
    }
}
