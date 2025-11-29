package com.seven.movie.pay.mvp.model.entity.rep;

import java.util.List;

/* loaded from: classes2.dex */
public class LiveConfigResponse {
    private List<AmountListBean> amountList;
    private String cellphone;
    private String currencyName;
    private String customerServiceLink;
    private String defaultDepositWay;
    private int depositBalance;
    private boolean hasFirstPay;

    public boolean isHasFirstPay() {
        return this.hasFirstPay;
    }

    public void setHasFirstPay(boolean z) {
        this.hasFirstPay = z;
    }

    public String getCellphone() {
        return this.cellphone;
    }

    public void setCellphone(String str) {
        this.cellphone = str;
    }

    public String getCurrencyName() {
        return this.currencyName;
    }

    public void setCurrencyName(String str) {
        this.currencyName = str;
    }

    public String getCustomerServiceLink() {
        return this.customerServiceLink;
    }

    public void setCustomerServiceLink(String str) {
        this.customerServiceLink = str;
    }

    public String getDefaultDepositWay() {
        return this.defaultDepositWay;
    }

    public void setDefaultDepositWay(String str) {
        this.defaultDepositWay = str;
    }

    public int getDepositBalance() {
        return this.depositBalance;
    }

    public void setDepositBalance(int i) {
        this.depositBalance = i;
    }

    public List<AmountListBean> getAmountList() {
        return this.amountList;
    }

    public void setAmountList(List<AmountListBean> list) {
        this.amountList = list;
    }

    /* loaded from: classes2.dex */
    public static class AmountListBean {
        private int amount;
        private int coin;
        private int giveAwayQuantity;
        private int giveAwayType;
        private boolean hasFirstPay;

        /* renamed from: id */
        private int f2571id;
        private boolean isSelect;

        public boolean isHasFirstPay() {
            return this.hasFirstPay;
        }

        public void setHasFirstPay(boolean z) {
            this.hasFirstPay = z;
        }

        public int getGiveAwayType() {
            return this.giveAwayType;
        }

        public void setGiveAwayType(int i) {
            this.giveAwayType = i;
        }

        public int getGiveAwayQuantity() {
            return this.giveAwayQuantity;
        }

        public void setGiveAwayQuantity(int i) {
            this.giveAwayQuantity = i;
        }

        public boolean isMoney() {
            return this.giveAwayType == 2;
        }

        public boolean isSelect() {
            return this.isSelect;
        }

        public void setSelect(boolean z) {
            this.isSelect = z;
        }

        public int getAmount() {
            return this.amount;
        }

        public int getRealAmount() {
            return this.amount / 100;
        }

        public void setAmount(int i) {
            this.amount = i;
        }

        public int getCoin() {
            return this.coin;
        }

        public void setCoin(int i) {
            this.coin = i;
        }

        public int getId() {
            return this.f2571id;
        }

        public void setId(int i) {
            this.f2571id = i;
        }
    }
}
