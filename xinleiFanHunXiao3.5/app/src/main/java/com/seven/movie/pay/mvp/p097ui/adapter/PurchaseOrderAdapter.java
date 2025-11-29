package com.seven.movie.pay.mvp.p097ui.adapter;

import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.common.use.util.StringUtils;
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.model.entity.rep.GroupPaymentp;

/* renamed from: com.seven.movie.pay.mvp.ui.adapter.PurchaseOrderAdapter */
/* loaded from: classes2.dex */
public class PurchaseOrderAdapter extends BaseQuickAdapter<GroupPaymentp, BaseViewHolder> {
    private boolean vipAgentLock = true;
    private boolean liveAgentLock = true;
    private int payResult = 0;

    public PurchaseOrderAdapter() {
        super(C5080R.C5087layout.item_rechange_record);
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

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, GroupPaymentp groupPaymentp) {
        baseViewHolder.setText(C5080R.C5085id.tv_name, groupPaymentp.getGoodsName());
        baseViewHolder.setText(C5080R.C5085id.tv_pay_way, groupPaymentp.getDepositTypeString());
        baseViewHolder.setVisible(C5080R.C5085id.tv_is_first, groupPaymentp.getIsFirst() == 1);
        boolean z = this.payResult == 1;
        int i = C5080R.C5085id.tv_amount;
        StringBuilder sb = new StringBuilder();
        sb.append("¥");
        sb.append(z ? groupPaymentp.getOrderAmount() : groupPaymentp.getDepositAmount());
        baseViewHolder.setText(i, sb.toString());
        baseViewHolder.setText(C5080R.C5085id.tv_order_time, StringUtils.emptyString(groupPaymentp.getOrderTime()));
        baseViewHolder.setText(C5080R.C5085id.tv_order_code, String.format(this.mContext.getResources().getString(C5080R.string.user_order_num), StringUtils.emptyString(groupPaymentp.getOrderId())));
        baseViewHolder.setText(C5080R.C5085id.tv_order_service, StringUtils.emptyString(groupPaymentp.getAgentService()));
        TextView textView = (TextView) baseViewHolder.getView(C5080R.C5085id.tv_btn);
        textView.setText("续单");
        textView.setSelected(groupPaymentp.getBusinessType() == 1 ? this.liveAgentLock : this.vipAgentLock);
        baseViewHolder.addOnClickListener(C5080R.C5085id.tv_btn).addOnClickListener(C5080R.C5085id.tv_upload_pic);
        baseViewHolder.setGone(C5080R.C5085id.ll_dex_amount, false);
        try {
            if (groupPaymentp.getBusinessType() != 1) {
                float parseFloat = Float.parseFloat(groupPaymentp.getDepositAmount());
                float parseFloat2 = Float.parseFloat(groupPaymentp.getOrderAmount());
                if (this.payResult == 1) {
                    return;
                }
                if ((this.payResult != 2 || parseFloat != 0.0f) && parseFloat != parseFloat2) {
                    baseViewHolder.setGone(C5080R.C5085id.ll_dex_amount, true);
                    if (parseFloat > parseFloat2) {
                        baseViewHolder.setText(C5080R.C5085id.tv_dex_desc, "溢出金额已转为钱包余额");
                    } else if (parseFloat - parseFloat2 <= 1.0f) {
                        baseViewHolder.setGone(C5080R.C5085id.tv_dex_desc, false);
                    } else {
                        baseViewHolder.setText(C5080R.C5085id.tv_dex_desc, "充值金额已转为钱包余额");
                    }
                    int i2 = C5080R.C5085id.mtv_amount;
                    baseViewHolder.setText(i2, "¥" + groupPaymentp.getOrderAmount());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
