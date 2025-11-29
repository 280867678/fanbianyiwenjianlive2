package com.seven.movie.pay.mvp.ui.adapter;

import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.common.use.util.StringUtils;
import com.seven.movie.pay.R;
import com.seven.movie.pay.mvp.model.entity.rep.GroupPaymentp;

public class PurchaseOrderAdapter extends BaseQuickAdapter<GroupPaymentp, BaseViewHolder> {
    private boolean liveAgentLock = true;
    private int payResult = 0;
    private boolean vipAgentLock = true;

    public PurchaseOrderAdapter() {
        super(R.layout.item_rechange_record);
    }

    public void setPayResult(int i) {
        this.payResult = i;
    }

    public void setVipAgentLock(boolean z) {
        if (z != this.vipAgentLock) {
            this.vipAgentLock = z;
            notifyDataSetChanged();
        }
    }

    public boolean isVipAgentLock() {
        return this.vipAgentLock;
    }

    public void setLiveAgentLock(boolean z) {
        if (z != this.liveAgentLock) {
            this.liveAgentLock = z;
            notifyDataSetChanged();
        }
    }

    public boolean isLiveAgentLock() {
        return this.liveAgentLock;
    }

    protected void convert(BaseViewHolder baseViewHolder, GroupPaymentp groupPaymentp) {
        baseViewHolder.setText(R.id.tv_name, groupPaymentp.getGoodsName());
        baseViewHolder.setText(R.id.tv_pay_way, groupPaymentp.getDepositTypeString());
        baseViewHolder.setVisible(R.id.tv_is_first, groupPaymentp.getIsFirst() == 1);
        Object obj = this.payResult == 1 ? 1 : null;
        int i = R.id.tv_amount;
        StringBuilder stringBuilder = new StringBuilder();
        String str = "¥";
        stringBuilder.append(str);
        stringBuilder.append(obj != null ? groupPaymentp.getOrderAmount() : groupPaymentp.getDepositAmount());
        baseViewHolder.setText(i, stringBuilder.toString());
        baseViewHolder.setText(R.id.tv_order_time, StringUtils.emptyString(groupPaymentp.getOrderTime()));
        baseViewHolder.setText(R.id.tv_order_code, String.format(this.mContext.getResources().getString(R.string.user_order_num), new Object[]{StringUtils.emptyString(groupPaymentp.getOrderId())}));
        baseViewHolder.setText(R.id.tv_order_service, StringUtils.emptyString(groupPaymentp.getAgentService()));
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_btn);
        textView.setText("续单");
        textView.setSelected(groupPaymentp.getBusinessType() == 1 ? this.liveAgentLock : this.vipAgentLock);
        baseViewHolder.addOnClickListener(new int[]{R.id.tv_btn}).addOnClickListener(new int[]{R.id.tv_upload_pic});
        baseViewHolder.setGone(R.id.ll_dex_amount, false);
        try {
            if (groupPaymentp.getBusinessType() != 1) {
                float parseFloat = Float.parseFloat(groupPaymentp.getDepositAmount());
                float parseFloat2 = Float.parseFloat(groupPaymentp.getOrderAmount());
                if (!(this.payResult == 1 || ((this.payResult == 2 && parseFloat == 0.0f) || parseFloat == parseFloat2))) {
                    baseViewHolder.setGone(R.id.ll_dex_amount, true);
                    if (parseFloat > parseFloat2) {
                        baseViewHolder.setText(R.id.tv_dex_desc, "溢出金额已转为钱包余额");
                    } else if (parseFloat - parseFloat2 <= 1.0f) {
                        baseViewHolder.setGone(R.id.tv_dex_desc, false);
                    } else {
                        baseViewHolder.setText(R.id.tv_dex_desc, "充值金额已转为钱包余额");
                    }
                    int i2 = R.id.mtv_amount;
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(str);
                    stringBuilder2.append(groupPaymentp.getOrderAmount());
                    baseViewHolder.setText(i2, stringBuilder2.toString());
                }
            }
        } catch (BaseViewHolder baseViewHolder2) {
            baseViewHolder2.printStackTrace();
        }
    }
}
