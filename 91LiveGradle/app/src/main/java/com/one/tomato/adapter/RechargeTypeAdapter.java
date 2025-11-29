package com.one.tomato.adapter;

import android.content.Context;
import android.support.constraint.ConstraintLayout;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.entity.RechargeTypeAndMoney;
import com.one.tomato.mvp.base.BaseApplication;
import com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter;
import com.totfq.liverr.R;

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
        int i2;
        ConstraintLayout constraintLayout = (ConstraintLayout) baseViewHolder.getView(R.id.cl_bg);
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_recharge);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_recharge);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_present);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_recharge_selection);
        int indexOf = this.mData.indexOf(rechargeTypeAndMoney);
        String str = rechargeTypeAndMoney.payMethod;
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
            default:
                c = 65535;
                break;
        }
        if (c == 0) {
            i2 = R.drawable.recharge_select_agent;
            i = R.string.vip_recharge_type_agent;
        } else if (c == 1) {
            i2 = R.drawable.recharge_select_alipay;
            i = R.string.recharge_type_alipay;
            if (rechargeTypeAndMoney.isFix == 1) {
                i = R.string.recharge_type_alipay_quota;
            }
        } else if (c == 2) {
            i2 = R.drawable.recharge_select_wechat;
            i = R.string.recharge_type_wechat;
            if (rechargeTypeAndMoney.isFix == 1) {
                i = R.string.recharge_type_wechat_quota;
            }
        } else if (c == 3) {
            i2 = R.drawable.recharge_select_union;
            i = R.string.recharge_type_union;
            if (rechargeTypeAndMoney.isFix == 1) {
                i = R.string.recharge_type_union_quota;
            }
        } else if (c == 4) {
            i2 = R.drawable.recharge_select_cloud_pay;
            i = R.string.recharge_type_cloud_pay;
            if (rechargeTypeAndMoney.isFix == 1) {
                i = R.string.recharge_type_cloud_pay_quota;
            }
        } else if (c != 5) {
            i2 = 0;
            i = 0;
        } else {
            i2 = R.drawable.recharge_select_pt;
            i = R.string.recharge_type_pt;
        }
        if (!(i2 == 0 || i == 0)) {
            imageView.setImageResource(i2);
            textView.setText(i);
        }
        if (TextUtils.isEmpty(rechargeTypeAndMoney.sendTitle)) {
            textView2.setText(R.string.recharge_safe);
        } else {
            textView2.setText(rechargeTypeAndMoney.sendTitle);
        }
        String str2 = rechargeTypeAndMoney.sendTitle;
        if (BaseApplication.getApplication().getApkChannelId().equals("018") && str2.toLowerCase().contains("vip")) {
            textView2.setText(R.string.recharge_safe);
        }
        if (this.selectPosition == indexOf) {
            constraintLayout.setBackgroundResource(R.drawable.shape_recharge_money_bg_s);
            imageView2.setVisibility(0);
            return;
        }
        constraintLayout.setBackgroundResource(R.drawable.shape_recharge_type_bg_n);
        imageView2.setVisibility(8);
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
