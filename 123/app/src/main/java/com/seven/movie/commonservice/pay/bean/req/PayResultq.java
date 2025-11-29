package com.seven.movie.commonservice.pay.bean.req;

import android.content.Intent;
import android.net.Uri;
import com.jess.arms.integration.AppManager;

/* loaded from: classes10.dex */
public class PayResultq {
    private Integer fixedAmount;
    private int goodsId;
    private int payWay;
    private String sdkType;
    private int thirdAmount;
    private String thirdCode;
    private String thirdOrderId;

    public int getThirdAmount() {
        return this.thirdAmount;
    }

    public void setThirdAmount(int i) {
        this.thirdAmount = i;
    }

    public String getThirdCode() {
        return this.thirdCode;
    }

    public void setThirdCode(String str) {
        this.thirdCode = str;
    }

    public String getThirdOrderId() {
        return this.thirdOrderId;
    }

    public void setThirdOrderId(String str) {
        this.thirdOrderId = str;
    }

    public Integer getFixedAmount() {
        return this.fixedAmount;
    }

    public void setFixedAmount(Integer num) {
        this.fixedAmount = num;
    }

    public PayResultq() {
        if (checkAliPayInstalled()) {
            this.sdkType = "alipay";
        } else {
            this.sdkType = "";
        }
    }

    public String getSdk() {
        return this.sdkType;
    }

    public void setSdk(String str) {
        this.sdkType = str;
    }

    public int getGoodsId() {
        return this.goodsId;
    }

    public void setGoodsId(int i) {
        this.goodsId = i;
    }

    public int getPayWay() {
        return this.payWay;
    }

    public void setPayWay(int i) {
        this.payWay = i;
    }

    public boolean checkAliPayInstalled() {
        return new Intent("android.intent.action.VIEW", Uri.parse("alipays://platformapi/startApp")).resolveActivity(AppManager.getAppManager().getTopActivity().getPackageManager()) != null;
    }
}
