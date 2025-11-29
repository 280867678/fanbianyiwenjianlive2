package com.one.cucumber.entity;

import java.util.List;

/* loaded from: classes4.dex */
public class UserCoinRecordBean {
    private String amountTotal;
    private List<ConsumeDetailBean> consumeDetail;
    private String createTime;
    private String descs;
    private String orderNo;

    public String getDescs() {
        return this.descs;
    }

    public void setDescs(String str) {
        this.descs = str;
    }

    public String getOrderNo() {
        return this.orderNo;
    }

    public void setOrderNo(String str) {
        this.orderNo = str;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public void setCreateTime(String str) {
        this.createTime = str;
    }

    public String getAmountTotal() {
        return this.amountTotal;
    }

    public void setAmountTotal(String str) {
        this.amountTotal = str;
    }

    public List<ConsumeDetailBean> getConsumeDetail() {
        return this.consumeDetail;
    }

    public void setConsumeDetail(List<ConsumeDetailBean> list) {
        this.consumeDetail = list;
    }

    /* loaded from: classes4.dex */
    public static class ConsumeDetailBean {
        private String accountName;
        private String amount;

        public String getAmount() {
            return this.amount;
        }

        public void setAmount(String str) {
            this.amount = str;
        }

        public String getAccountName() {
            return this.accountName;
        }

        public void setAccountName(String str) {
            this.accountName = str;
        }
    }
}
