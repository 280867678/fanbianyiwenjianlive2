package com.one.cucumber.adapter;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.PayTypeBean;
import com.one.cucumber.p292ui.pay.core.PayChannel;
import com.one.cucumber.recycler.QuickListRecyclerAdapter;
import com.one.cucumber.recycler.RecyclerViewHolder;
import java.util.Collection;
import java.util.List;

/* loaded from: classes4.dex */
public class RechargeChannelAdapter extends QuickListRecyclerAdapter<PayTypeBean> {

    /* renamed from: a */
    private static final String f28231a = "selection_change";

    /* renamed from: b */
    private int f28232b = -1;

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public /* synthetic */ void onBindViewHolder(@AbstractC0208af RecyclerView.ViewHolder viewHolder, int i, @AbstractC0208af List list) {
        m41813a((RecyclerViewHolder) viewHolder, i, (List<Object>) list);
    }

    public RechargeChannelAdapter() {
        super(C8607R.C8611layout.item_wallet_recharge_channel);
    }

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

    @Override // com.one.cucumber.recycler.ListRecyclerAdapter
    /* renamed from: a */
    public void mo40618a(@AbstractC0209ag Collection<PayTypeBean> collection) {
        this.f28232b = 0;
        super.mo40618a((Collection) collection);
    }

    /* renamed from: a */
    public void m41813a(@AbstractC0208af RecyclerViewHolder recyclerViewHolder, int i, @AbstractC0208af List<Object> list) {
        ((CheckBox) recyclerViewHolder.m40604d(C8607R.C8610id.cb_selected)).setChecked(this.f28232b == i);
        if (list.isEmpty()) {
            super.onBindViewHolder(recyclerViewHolder, i, list);
        }
    }

    /* renamed from: a */
    public void m41815a(int i) {
        int i2 = this.f28232b;
        if (i2 != i) {
            this.f28232b = i;
            notifyItemChanged(i2, f28231a);
            notifyItemChanged(i, f28231a);
        }
    }

    /* renamed from: a */
    public PayTypeBean m41816a() {
        return mo40616b(this.f28232b);
    }
}
