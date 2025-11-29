package com.one.cucumber.adapter;

import android.support.annotation.AbstractC0208af;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.PayTypeBean;
import com.one.cucumber.p292ui.pay.core.PayChannel;
import com.one.cucumber.recycler.QuickListRecyclerAdapter;
import com.one.cucumber.recycler.RecyclerViewHolder;

/* loaded from: classes4.dex */
public class VipRechargeChannelAdapter extends QuickListRecyclerAdapter<PayTypeBean> {
    public VipRechargeChannelAdapter() {
        super(C8607R.C8611layout.item_vip_recharge_channel);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo38040a(@AbstractC0208af RecyclerViewHolder recyclerViewHolder, int i, PayTypeBean payTypeBean) {
        TextView textView = (TextView) recyclerViewHolder.m40604d(C8607R.C8610id.tv_channel_tips);
        ((ImageView) recyclerViewHolder.m40604d(C8607R.C8610id.iv_channel_icon)).setImageResource(PayChannel.parse(payTypeBean.getPayType()).getLogoResId());
        ((TextView) recyclerViewHolder.m40604d(C8607R.C8610id.tv_channel_name)).setText(payTypeBean.getShowName());
        int i2 = 0;
        if (TextUtils.isEmpty(payTypeBean.getWarning())) {
            textView.setVisibility(8);
        } else {
            textView.setText(payTypeBean.getWarning());
            textView.setVisibility(0);
        }
        View d = recyclerViewHolder.m40604d(C8607R.C8610id.view_divider);
        if (i == getItemCount() - 1) {
            i2 = 4;
        }
        d.setVisibility(i2);
    }
}
