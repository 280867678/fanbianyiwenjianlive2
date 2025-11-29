package com.seven.movie.pay.mvp.p097ui.adapter;

import android.content.Context;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.StringUtils;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonres.widget.MiddleLineTextView;
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.model.entity.rep.ExchangeCodep;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.seven.movie.pay.mvp.ui.adapter.VipCodeBuyAdapter */
/* loaded from: classes2.dex */
public class VipCodeBuyAdapter extends BaseQuickAdapter<ExchangeCodep, HLWBaseViewHolder> {
    public Map<Integer, Integer> map;

    public VipCodeBuyAdapter() {
        super(C5080R.C5087layout.item_vip_code_view);
        initResId();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(HLWBaseViewHolder hLWBaseViewHolder, ExchangeCodep exchangeCodep) {
        hLWBaseViewHolder.setBackgroundRes(C5080R.C5085id.rl_bg, exchangeCodep.isSelect() ? C5080R.C5084drawable.tv_sesame_coin_selected_bg : C5080R.C5084drawable.tv_sesame_coin_unselected_bg);
        int i = C5080R.C5085id.tv_code_num;
        hLWBaseViewHolder.setText(i, StringUtils.emptyString("兑换码x" + exchangeCodep.getAgentNumber()));
        int i2 = C5080R.C5085id.tv_old_price;
        hLWBaseViewHolder.setText(i2, "原价:" + (exchangeCodep.getBuyPrice() * exchangeCodep.getAgentNumber()));
        if (exchangeCodep.isHasFirstPay() || exchangeCodep.getGiveAwayQuantity() <= 0) {
            int i3 = C5080R.C5085id.tv_decrease_price;
            hLWBaseViewHolder.setText(i3, "立赚¥" + ((exchangeCodep.getBuyPrice() - exchangeCodep.getDiscountPrice()) * exchangeCodep.getAgentNumber()));
            hLWBaseViewHolder.setGone(C5080R.C5085id.iv_first_charge, false);
            hLWBaseViewHolder.setGone(C5080R.C5085id.ll_decrease_price, true);
        } else {
            hLWBaseViewHolder.setGone(C5080R.C5085id.iv_first_charge, true);
            hLWBaseViewHolder.setGone(C5080R.C5085id.ll_decrease_price, false);
        }
        TextView textView = (TextView) hLWBaseViewHolder.getView(C5080R.C5085id.tv_special_price);
        Context context = this.mContext;
        TextStyleUtils.setSpecialPrice(context, textView, "特价:¥", (exchangeCodep.getDiscountPrice() * exchangeCodep.getAgentNumber()) + "", 14, 22);
        ((MiddleLineTextView) hLWBaseViewHolder.getView(C5080R.C5085id.tv_old_price)).setColor(ContextCompat.getColor(this.mContext, C5080R.C5083color.text_9f));
    }

    public void initResId() {
        this.map = new HashMap();
    }
}
