package com.one.tomato.adapter;

import android.content.Context;
import android.support.constraint.ConstraintLayout;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.entity.RechargeTypeAndMoney;
import com.one.tomato.mvp.base.BaseApplication;
import com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.FormatUtil;
import com.totfq.liverr.R;

/* loaded from: classes3.dex */
public class RechargeMoneyAdapter extends BaseRecyclerViewAdapter<RechargeTypeAndMoney.RechargeMoney> {
    private int selectPosition = 0;

    public RechargeMoneyAdapter(Context context, RecyclerView recyclerView) {
        super(context, R.layout.item_recharge_money, recyclerView);
    }

    public void convert(BaseViewHolder baseViewHolder, RechargeTypeAndMoney.RechargeMoney rechargeMoney) {
        int i;
        ConstraintLayout constraintLayout = (ConstraintLayout) baseViewHolder.getView(R.id.cl_bg);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_money_arrive);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_money_recharge);
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_recharge_selection);
        if (this.selectPosition == this.mData.indexOf(rechargeMoney)) {
            constraintLayout.setBackgroundResource(R.drawable.shape_recharge_money_bg_s);
            textView2.setTextColor(this.mContext.getResources().getColor(R.color.colorAccent));
            textView.setTextColor(this.mContext.getResources().getColor(R.color.colorAccent));
            imageView.setVisibility(0);
        } else {
            constraintLayout.setBackgroundResource(R.drawable.shape_recharge_money_bg_n);
            textView2.setTextColor(this.mContext.getResources().getColor(R.color.text_dark));
            textView.setTextColor(this.mContext.getResources().getColor(R.color.text_middle));
            imageView.setVisibility(8);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(rechargeMoney.amount);
        String str = "";
        sb.append(str);
        textView2.setText(sb.toString());
        String string = AppUtil.getString(R.string.recharge_exchange_balance, FormatUtil.formatTomato2RMB(rechargeMoney.tomatoCurrency));
        int i2 = rechargeMoney.type;
        if (i2 > 0 && (i = rechargeMoney.num) > 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    str = AppUtil.getString(R.string.recharge_send_gift_purse, FormatUtil.formatTwo(rechargeMoney.num + str));
                } else if (i2 == 3) {
                    str = AppUtil.getString(R.string.recharge_send_gift_live, Integer.valueOf(i), rechargeMoney.carName);
                }
            } else if (!BaseApplication.getApplication().getApkChannelId().equals("018")) {
                str = AppUtil.getString(R.string.recharge_send_gift_vip, Integer.valueOf(rechargeMoney.num));
            }
        }
        textView.setText(string + str);
    }

    @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter
    public void onRecyclerItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        super.onRecyclerItemClick(baseQuickAdapter, view, i);
        if (this.selectPosition != i) {
            this.selectPosition = i;
            notifyDataSetChanged();
        }
    }

    public RechargeTypeAndMoney.RechargeMoney getSelectItem() {
        return (RechargeTypeAndMoney.RechargeMoney) this.mData.get(this.selectPosition);
    }

    public void setSelectPosition(int i) {
        this.selectPosition = i;
    }
}
