package com.seven.movie.commonservice.pay.bean.rep;

import java.util.List;

/* loaded from: classes10.dex */
public class WalletPayp {
    private int firstMinLimit;
    private int giftCounts;
    private int giftType;
    private int goodsId;
    private String goodsName;
    private boolean hasFirstPay;
    private List<Integer> prices;
    private int status;
    private String vipGiveAwayDaysExt;

    public String getVipGiveAwayDays() {
        return this.vipGiveAwayDaysExt;
    }

    public void setVipGiveAwayDays(String str) {
        this.vipGiveAwayDaysExt = str;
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

    public boolean isMoney() {
        return this.giftType == 1;
    }

    public int getGoodsId() {
        return this.goodsId;
    }

    public void setGoodsId(int i) {
        this.goodsId = i;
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

    public List<Integer> getPrices() {
        return this.prices;
    }

    public void setPrices(List<Integer> list) {
        this.prices = list;
    }
}
