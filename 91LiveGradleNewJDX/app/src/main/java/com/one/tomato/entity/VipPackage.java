package com.one.tomato.entity;

import java.util.ArrayList;

/* loaded from: classes3.dex */
public class VipPackage {
    public static final int VIP_DAYS = Integer.MAX_VALUE;
    public int actualPrice;
    public int days;
    public String description;
    public int id;
    public String name;
    public int originalPrice;
    public String payMethod;
    public ArrayList<PayType> payTypeList;
    public boolean showActivityPic;
    public String skuId;
    public int tomatoGift;
    public int vipDay;
    public int vipType;

    /* loaded from: classes3.dex */
    public static class PayType {
        public String desc;
        public String payType;
        public String vipPackageName;
        public int vipType;
        public int walletAmount;

        public PayType(String str) {
            this.payType = str;
        }
    }
}
