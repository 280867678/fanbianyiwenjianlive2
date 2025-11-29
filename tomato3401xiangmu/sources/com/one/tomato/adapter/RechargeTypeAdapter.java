package com.one.tomato.adapter;

import android.content.Context;
import android.support.constraint.ConstraintLayout;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.broccoli.bh.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.entity.RechargeTypeAndMoney;
import com.one.tomato.mvp.base.BaseApplication;
import com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter;

/* loaded from: classes3.dex */
public class RechargeTypeAdapter extends BaseRecyclerViewAdapter<RechargeTypeAndMoney> {
    public RechargeTypeListener listener;
    private int selectPosition = 0;

    /* loaded from: classes3.dex */
    public interface RechargeTypeListener {
        void onItemClick(RechargeTypeAndMoney rechargeTypeAndMoney);
    }

    public RechargeTypeAdapter(Context context, RecyclerView recyclerView) {
        super(context, R.layout.item_recharge_type, recyclerView);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void convert(BaseViewHolder baseViewHolder, RechargeTypeAndMoney rechargeTypeAndMoney) {
        char c;
        int i;
        ConstraintLayout constraintLayout = (ConstraintLayout) baseViewHolder.getView(R.id.cl_bg);
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_recharge);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_recharge);
        int indexOf = this.mData.indexOf(rechargeTypeAndMoney);
        String str = rechargeTypeAndMoney.payMethod;
        int i2 = 0;
        switch (str.hashCode()) {
            case -1414960566:
                if (str.equals(RechargeTypeAndMoney.RECHARGE_ALIPAY)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -296504455:
                if (str.equals(RechargeTypeAndMoney.RECHARGE_UNION)) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case -67677203:
                if (str.equals(RechargeTypeAndMoney.RECHARGE_CLOUD_FLASG_PAY)) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 3809:
                if (str.equals(RechargeTypeAndMoney.RECHARGE_WX)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 77448196:
                if (str.equals(RechargeTypeAndMoney.RECHARGE_PTPAY)) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 316018012:
                if (str.equals(RechargeTypeAndMoney.RECHARGE_AGENT)) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 1984153269:
                if (str.equals("service")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                i2 = R.drawable.recharge_select_agent;
                i = R.string.vip_recharge_type_agent;
                break;
            case 1:
                i2 = R.drawable.recharge_select_alipay;
                if (rechargeTypeAndMoney.isFix != 1) {
                    i = R.string.recharge_type_alipay;
                    break;
                } else {
                    i = R.string.recharge_type_alipay_quota;
                    break;
                }
            case 2:
                i2 = R.drawable.recharge_select_wechat;
                if (rechargeTypeAndMoney.isFix != 1) {
                    i = R.string.recharge_type_wechat;
                    break;
                } else {
                    i = R.string.recharge_type_wechat_quota;
                    break;
                }
            case 3:
                i2 = R.drawable.recharge_select_union;
                if (rechargeTypeAndMoney.isFix != 1) {
                    i = R.string.recharge_type_union;
                    break;
                } else {
                    i = R.string.recharge_type_union_quota;
                    break;
                }
            case 4:
                i2 = R.drawable.recharge_select_cloud_pay;
                if (rechargeTypeAndMoney.isFix != 1) {
                    i = R.string.recharge_type_cloud_pay;
                    break;
                } else {
                    i = R.string.recharge_type_cloud_pay_quota;
                    break;
                }
            case 5:
                i2 = R.drawable.recharge_select_pt;
                i = R.string.recharge_type_pt;
                break;
            case 6:
                i2 = R.drawable.recharge_select_service;
                i = R.string.recharge_vip_service;
                break;
            default:
                i = 0;
                break;
        }
        if (!(i2 == 0 || i == 0)) {
            imageView.setImageResource(i2);
            textView.setText(i);
        }
        if (this.selectPosition == indexOf) {
            if (BaseApplication.getApplication().isChess()) {
                constraintLayout.setBackgroundColor(this.mContext.getResources().getColor(R.color.chess_bg));
                textView.setTextColor(this.mContext.getResources().getColor(R.color.white));
                return;
            }
            constraintLayout.setBackgroundColor(this.mContext.getResources().getColor(R.color.white));
            textView.setTextColor(this.mContext.getResources().getColor(R.color.text_dark));
        } else if (BaseApplication.getApplication().isChess()) {
            constraintLayout.setBackgroundColor(this.mContext.getResources().getColor(R.color.chess_light_bg));
            textView.setTextColor(this.mContext.getResources().getColor(R.color.color_6E6E96));
        } else {
            constraintLayout.setBackgroundColor(this.mContext.getResources().getColor(R.color.app_bg_grey));
            textView.setTextColor(this.mContext.getResources().getColor(R.color.text_dark));
        }
    }

    @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter
    public void onRecyclerItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        super.onRecyclerItemClick(baseQuickAdapter, view, i);
        if (this.selectPosition != i) {
            this.selectPosition = i;
            notifyDataSetChanged();
            this.listener.onItemClick((RechargeTypeAndMoney) this.mData.get(i));
        }
    }

    public void setRechargeTypeListener(RechargeTypeListener rechargeTypeListener) {
        this.listener = rechargeTypeListener;
    }

    public RechargeTypeAndMoney getSelectItem() {
        return (RechargeTypeAndMoney) this.mData.get(this.selectPosition);
    }
}
