package com.seven.movie.commonservice.pay.bean.rep;

import com.seven.movie.commonservice.utils.MoneyUtils;

/* loaded from: classes10.dex */
public class AccountRecordDetailp {
    public static final int TYPE_ACCOUNT_INCOME = 1;
    public static final int TYPE_ACCOUNT_OUT = 2;
    private String content;
    private String gmtCreate;
    private String incomeFrom;
    private byte incomeType;
    private String orderId;
    private boolean showLine = true;
    private int tradeAmount;

    public String getContent() {
        return this.content;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public boolean isShowLine() {
        return this.showLine;
    }

    public void setShowLine(boolean z) {
        this.showLine = z;
    }

    public String getGmtCreate() {
        return this.gmtCreate;
    }

    public void setGmtCreate(String str) {
        this.gmtCreate = str;
    }

    public int getTradeAmount() {
        return this.tradeAmount;
    }

    public String getRealTradeAmount() {
        return MoneyUtils.getRealMoneyCent(this.tradeAmount);
    }

    public void setTradeAmount(int i) {
        this.tradeAmount = i;
    }

    public byte getIncomeType() {
        return this.incomeType;
    }

    public void setIncomeType(byte b) {
        this.incomeType = b;
    }

    public String getIncomeFrom() {
        return this.incomeFrom;
    }

    public void setIncomeFrom(String str) {
        this.incomeFrom = str;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public void setOrderId(String str) {
        this.orderId = str;
    }
}
