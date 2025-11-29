package com.seven.movie.commonservice.pay.bean.req;

import com.seven.movie.commonservice.utils.MoneyUtils;

/* loaded from: classes10.dex */
public class LoufengBean {
    private OrderInfo etc;
    private String pay_price;
    private String witkey_trade_no;

    /* loaded from: classes10.dex */
    public static class OrderInfo {
        private String order_info;
        private String order_name;

        public String getOrder_name() {
            return this.order_name;
        }

        public void setOrder_name(String str) {
            this.order_name = str;
        }

        public String getOrder_info() {
            return this.order_info;
        }

        public void setOrder_info(String str) {
            this.order_info = str;
        }
    }

    public String getPay_price() {
        return this.pay_price;
    }

    public int getPrice() {
        return MoneyUtils.getRealMoney(this.pay_price);
    }

    public void setPay_price(String str) {
        this.pay_price = str;
    }

    public String getWitkey_trade_no() {
        return this.witkey_trade_no;
    }

    public void setWitkey_trade_no(String str) {
        this.witkey_trade_no = str;
    }

    public OrderInfo getEtc() {
        return this.etc;
    }

    public void setEtc(OrderInfo orderInfo) {
        this.etc = orderInfo;
    }
}
