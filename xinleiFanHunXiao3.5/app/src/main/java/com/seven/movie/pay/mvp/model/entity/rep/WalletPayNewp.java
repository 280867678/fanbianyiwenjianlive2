package com.seven.movie.pay.mvp.model.entity.rep;

/* loaded from: classes2.dex */
public class WalletPayNewp {
    private int firstMinLimit;
    private int giftCounts;
    private int giftType;
    private int goodsId;
    private String goodsName;
    private boolean hasFirstPay;
    private boolean isQuota;
    private boolean isSelect;
    private Integer prices;
    private int status;
    private int vipGiveAwayDays;

    public int getVipGiveAwayDays() {
        return this.vipGiveAwayDays;
    }

    public void setVipGiveAwayDays(int i) {
        this.vipGiveAwayDays = i;
    }

    public int getFirstMinLimit() {
        return this.firstMinLimit;
    }

    public void setFirstMinLimit(int i) {
        this.firstMinLimit = i;
    }

    public boolean isHasFirstPay() {
        return this.hasFirstPay;
    }

    public void setHasFirstPay(boolean z) {
        this.hasFirstPay = z;
    }

    public int getGiftCounts() {
        return this.giftCounts;
    }

    public void setGiftCounts(int i) {
        this.giftCounts = i;
    }

    public int getGiftType() {
        return this.giftType;
    }

    public void setGiftType(int i) {
        this.giftType = i;
    }

    public int getGoodsId() {
        return this.goodsId;
    }

    public void setGoodsId(int i) {
        this.goodsId = i;
    }

    public boolean isMoney() {
        return getGiftType() == 2;
    }

    public String getGoodsName() {
        return this.goodsName;
    }

    public void setGoodsName(String str) {
        this.goodsName = str;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public Integer getPrices() {
        return this.prices;
    }

    public void setPrices(Integer num) {
        this.prices = num;
    }

    public boolean isQuota() {
        return this.isQuota;
    }

    public void setQuota(boolean z) {
        this.isQuota = z;
    }

    public boolean isSelect() {
        return this.isSelect;
    }

    public void setSelect(boolean z) {
        this.isSelect = z;
    }
}
