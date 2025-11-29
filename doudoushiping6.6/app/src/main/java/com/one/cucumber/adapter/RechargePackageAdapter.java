package com.one.cucumber.adapter;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.content.ContextCompat;
import android.widget.CheckBox;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.VipPackageBean;
import com.one.cucumber.recycler.QuickListRecyclerAdapter;
import com.one.cucumber.recycler.RecyclerViewHolder;
import com.one.cucumber.utils.C10724x;
import java.util.Collection;

/* loaded from: classes4.dex */
public class RechargePackageAdapter extends QuickListRecyclerAdapter<VipPackageBean> {

    /* renamed from: a */
    private int f28243a = -1;

    public RechargePackageAdapter() {
        super(C8607R.C8611layout.item_wallet_recharge_package);
    }

    /* renamed from: a */
    public void mo38040a(@AbstractC0208af RecyclerViewHolder recyclerViewHolder, int i, VipPackageBean vipPackageBean) {
        TextView textView = (TextView) recyclerViewHolder.m40604d(C8607R.C8610id.tv_price);
        TextView textView2 = (TextView) recyclerViewHolder.m40604d(C8607R.C8610id.tv_buy_price);
        CheckBox checkBox = (CheckBox) recyclerViewHolder.m40604d(C8607R.C8610id.cb_selected);
        boolean z = true;
        textView.setText(String.format("¥%s", C10724x.m35988d(vipPackageBean.getOrignalPrice())));
        textView2.setText(String.format("售价%s元", C10724x.m35988d(vipPackageBean.getCoins())));
        if (this.f28243a != i) {
            z = false;
        }
        checkBox.setChecked(z);
        if (z) {
            textView.setTextColor(ContextCompat.getColor(recyclerViewHolder.m40605b(), C8607R.color.dd_theme));
            textView2.setTextColor(ContextCompat.getColor(recyclerViewHolder.m40605b(), C8607R.color.dd_theme));
            return;
        }
        textView.setTextColor(ContextCompat.getColor(recyclerViewHolder.m40605b(), C8607R.color.dd_desc));
        textView2.setTextColor(ContextCompat.getColor(recyclerViewHolder.m40605b(), C8607R.color.dd_desc));
    }

    @Override // com.one.cucumber.recycler.ListRecyclerAdapter
    /* renamed from: a */
    public void mo40618a(@AbstractC0209ag Collection<VipPackageBean> collection) {
        this.f28243a = 0;
        super.mo40618a((Collection) collection);
    }

    /* renamed from: a */
    public void m41802a(int i) {
        int i2 = this.f28243a;
        if (i2 != i) {
            this.f28243a = i;
            notifyItemChanged(i2);
            notifyItemChanged(i);
        }
    }

    /* renamed from: a */
    public VipPackageBean m41803a() {
        return mo40616b(this.f28243a);
    }
}
