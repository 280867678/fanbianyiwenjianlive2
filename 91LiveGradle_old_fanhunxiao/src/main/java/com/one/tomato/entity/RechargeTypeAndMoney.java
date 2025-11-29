package com.one.tomato.entity;

import java.util.ArrayList;

public class RechargeTypeAndMoney {
    public static final String RECHARGE_AGENT = "delegatePayJC";
    public static final String RECHARGE_ALIPAY = "alipay";
    public static final String RECHARGE_CLOUD_FLASG_PAY = "cloudflashpay";
    public static final String RECHARGE_PTPAY = "Ptpay";
    public static final String RECHARGE_PURSE = "purse";
    public static final String RECHARGE_UNION = "unionpay";
    public static final String RECHARGE_WX = "wx";

    /* renamed from: id */
    public int f1758id;
    public int isFix;
    public String payMethod;
    public ArrayList<RechargeMoney> rechargeFaceList;
    public String sendTitle;

    public static class RechargeMoney {
        public int amount;
        public String carName;

        /* renamed from: id */
        public int f1759id;
        public int num;
        public String skuId;
        public int tomatoCurrency;
        public int type;
    }
}
