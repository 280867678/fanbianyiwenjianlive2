package com.niming.weipa.model;

import java.util.List;

/* loaded from: classes2.dex */
public class VipListsModel {
    private String buy_notice;
    private int coins;
    private CountDown countdown;
    private String day;

    /* renamed from: id */
    private int f29345id;
    private String intro;
    private String mark;
    private List<PaymentBean> payment;
    private String price;
    private String remark;
    private boolean selected;
    private int send_coins;
    private boolean showLabel;
    private String title;
    private List<VipCardAuthorityBean> vip_card_authority;

    public List<VipCardAuthorityBean> getVip_card_authority() {
        return this.vip_card_authority;
    }

    public void setVip_card_authority(List<VipCardAuthorityBean> list) {
        this.vip_card_authority = list;
    }

    public String getMark() {
        return this.mark;
    }

    public void setMark(String str) {
        this.mark = str;
    }

    public CountDown getCountdown() {
        return this.countdown;
    }

    public void setCountdown(CountDown countDown) {
        this.countdown = countDown;
    }

    public String getIntro() {
        return this.intro;
    }

    public void setIntro(String str) {
        this.intro = str;
    }

    public int getSend_coins() {
        return this.send_coins;
    }

    public void setSend_coins(int i) {
        this.send_coins = i;
    }

    public int getCoins() {
        return this.coins;
    }

    public void setCoins(int i) {
        this.coins = i;
    }

    public boolean isShowLabel() {
        return this.showLabel;
    }

    public void setShowLabel(boolean z) {
        this.showLabel = z;
    }

    public boolean isSelected() {
        return this.selected;
    }

    public void setSelected(boolean z) {
        this.selected = z;
    }

    public int getId() {
        return this.f29345id;
    }

    public void setId(int i) {
        this.f29345id = i;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getRemark() {
        return this.remark;
    }

    public void setRemark(String str) {
        this.remark = str;
    }

    public String getDay() {
        return this.day;
    }

    public void setDay(String str) {
        this.day = str;
    }

    public String getPrice() {
        return this.price;
    }

    public void setPrice(String str) {
        this.price = str;
    }

    public String getBuy_notice() {
        return this.buy_notice;
    }

    public void setBuy_notice(String str) {
        this.buy_notice = str;
    }

    public List<PaymentBean> getPayment() {
        return this.payment;
    }

    public void setPayment(List<PaymentBean> list) {
        this.payment = list;
    }

    /* loaded from: classes2.dex */
    public static class PaymentBean {

        /* renamed from: id */
        private String f29346id;
        private String img;
        private String name;
        private boolean selected = false;

        public boolean isSelected() {
            return this.selected;
        }

        public void setSelected(boolean z) {
            this.selected = z;
        }

        public String getId() {
            return this.f29346id;
        }

        public void setId(String str) {
            this.f29346id = str;
        }

        public String getName() {
            return this.name;
        }

        public void setName(String str) {
            this.name = str;
        }

        public String getImg() {
            return this.img;
        }

        public void setImg(String str) {
            this.img = str;
        }
    }

    /* loaded from: classes2.dex */
    public static class VipCardAuthorityBean {
        private String cover;
        private String remark;
        private String title;

        public String getTitle() {
            return this.title;
        }

        public void setTitle(String str) {
            this.title = str;
        }

        public String getCover() {
            return this.cover;
        }

        public void setCover(String str) {
            this.cover = str;
        }

        public String getRemark() {
            return this.remark;
        }

        public void setRemark(String str) {
            this.remark = str;
        }
    }
}
