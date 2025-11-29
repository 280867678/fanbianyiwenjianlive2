package com.one.cucumber.p292ui.pay.core;

import android.support.annotation.Keep;
import com.one.cucumber.entity.PayTypeBean;
import com.one.cucumber.entity.VipMembershipPackageBean;
import com.one.cucumber.entity.VipPackageBean;
import com.one.cucumber.p292ui.pay.core.C10001a;

@Keep
/* renamed from: com.one.cucumber.ui.pay.core.PaymentInfo */
/* loaded from: classes4.dex */
public class PaymentInfo {
    private boolean isFixPayChannel;
    private String jcSkuId;
    private String orderId;
    private String packageId;
    private int packageType;
    private PayChannel payChannel;
    private String payChannelId;
    private int payChannelJumpType;
    private String payChannelName;

    public PaymentInfo(@C10001a.AbstractC10015d int i, PayTypeBean payTypeBean, VipPackageBean vipPackageBean) {
        this.packageType = i;
        this.payChannel = PayChannel.parse(payTypeBean.getPayType());
        this.payChannelName = payTypeBean.getShowName();
        this.payChannelJumpType = payTypeBean.getSkipType();
        this.isFixPayChannel = payTypeBean.getFixed();
        this.payChannelId = String.valueOf(payTypeBean.getId());
        this.packageId = String.valueOf(vipPackageBean.getId());
        this.jcSkuId = vipPackageBean.getSkuId();
    }

    public PaymentInfo(PayTypeBean payTypeBean, VipMembershipPackageBean vipMembershipPackageBean) {
        this.packageType = 1;
        this.payChannel = PayChannel.parse(payTypeBean.getPayType());
        this.payChannelName = payTypeBean.getShowName();
        this.payChannelJumpType = payTypeBean.getSkipType();
        this.isFixPayChannel = payTypeBean.getFixed();
        this.payChannelId = String.valueOf(payTypeBean.getId());
        this.packageId = String.valueOf(vipMembershipPackageBean.getId());
        this.jcSkuId = vipMembershipPackageBean.getSkuId();
    }

    public PayChannel getPayChannel() {
        return this.payChannel;
    }

    public String getPayChannelName() {
        return this.payChannelName;
    }

    public int getPayChannelJumpType() {
        return this.payChannelJumpType;
    }

    public boolean isFixPayChannel() {
        return this.isFixPayChannel;
    }

    public String getPayChannelId() {
        return this.payChannelId;
    }

    public int getPackageType() {
        return this.packageType;
    }

    public String getPackageId() {
        return this.packageId;
    }

    public String getJcSkuId() {
        return this.jcSkuId;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public void setOrderId(String str) {
        this.orderId = str;
    }
}
