package com.seven.movie.pay.mvp.model.entity.rep;

/* loaded from: classes2.dex */
public class ExchangeCodep {
    private int agentNumber;
    private int buyPrice;
    private int discountPrice;
    private int giveAwayQuantity;
    private int giveAwayType;
    private boolean hasFirstPay;

    /* renamed from: id */
    private int f2570id;
    private boolean isSelect;
    private int level;
    private String name;
    private String payType;
    private String subtitle;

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

    public int getLevel() {
        return this.level;
    }

    public void setLevel(int i) {
        this.level = i;
    }

    public boolean isSelect() {
        return this.isSelect;
    }

    public void setSelect(boolean z) {
        this.isSelect = z;
    }

    public String getPayType() {
        return this.payType;
    }

    public void setPayType(String str) {
        this.payType = str;
    }

    public int getId() {
        return this.f2570id;
    }

    public void setId(int i) {
        this.f2570id = i;
    }

    public int getBuyPrice() {
        return this.buyPrice;
    }

    public void setBuyPrice(int i) {
        this.buyPrice = i;
    }

    public int getDiscountPrice() {
        return this.discountPrice;
    }

    public void setDiscountPrice(int i) {
        this.discountPrice = i;
    }

    public int getAgentNumber() {
        return this.agentNumber;
    }

    public void setAgentNumber(int i) {
        this.agentNumber = i;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getSubtitle() {
        return this.subtitle;
    }

    public void setSubtitle(String str) {
        this.subtitle = str;
    }
}
