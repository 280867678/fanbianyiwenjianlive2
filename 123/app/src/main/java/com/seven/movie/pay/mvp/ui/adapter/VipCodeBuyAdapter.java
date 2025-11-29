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

/* loaded from: classes2.dex */
public class VipCodeBuyAdapter extends BaseQuickAdapter<ExchangeCodep, HLWBaseViewHolder> {
    public Map<Integer, Integer> map;

    public VipCodeBuyAdapter() {
        super(R.layout.item_vip_code_view);
        initResId();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(HLWBaseViewHolder hLWBaseViewHolder, ExchangeCodep exchangeCodep) {
        hLWBaseViewHolder.setBackgroundRes(R.id.rl_bg, exchangeCodep.isSelect() ? R.drawable.tv_sesame_coin_selected_bg : R.drawable.tv_sesame_coin_unselected_bg);
        int i = R.id.tv_code_num;
        hLWBaseViewHolder.setText(i, StringUtils.emptyString("兑换码x" + exchangeCodep.getAgentNumber()));
        int i2 = R.id.tv_old_price;
        hLWBaseViewHolder.setText(i2, "原价:" + (exchangeCodep.getBuyPrice() * exchangeCodep.getAgentNumber()));
        if (exchangeCodep.isHasFirstPay() || exchangeCodep.getGiveAwayQuantity() <= 0) {
            int i3 = R.id.tv_decrease_price;
            hLWBaseViewHolder.setText(i3, "立赚¥" + ((exchangeCodep.getBuyPrice() - exchangeCodep.getDiscountPrice()) * exchangeCodep.getAgentNumber()));
            hLWBaseViewHolder.setGone(R.id.iv_first_charge, false);
            hLWBaseViewHolder.setGone(R.id.ll_decrease_price, true);
        } else {
            hLWBaseViewHolder.setGone(R.id.iv_first_charge, true);
            hLWBaseViewHolder.setGone(R.id.ll_decrease_price, false);
        }
        TextView textView = (TextView) hLWBaseViewHolder.getView(R.id.tv_special_price);
        Context context = this.mContext;
        TextStyleUtils.setSpecialPrice(context, textView, "特价:¥", (exchangeCodep.getDiscountPrice() * exchangeCodep.getAgentNumber()) + "", 14, 22);
        ((MiddleLineTextView) hLWBaseViewHolder.getView(R.id.tv_old_price)).setColor(ContextCompat.getColor(this.mContext, R.color.text_9f));
    }

    public void initResId() {
        this.map = new HashMap();
    }
}
