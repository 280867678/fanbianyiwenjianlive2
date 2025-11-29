package com.limit.cache.bean;

import java.io.Serializable;
import java.util.List;

/* loaded from: classes.dex */
public class MyVipEntity implements Serializable {
    private List<MyVipInfoEntity> info;
    private MyVipTimeEntity is_super_vip;
    private MyVipTimeEntity is_vip;
    private List<MyVipItemEntity> vip;
    private VipFirstEvent vip_first_event;

    /* loaded from: classes.dex */
    public static class MyVipInfoEntity implements Serializable {
        private String cover;

        /* renamed from: id */
        private int f23104id;
        private String sub_title;
        private String title;

        public String getCover() {
            return this.cover;
        }

        public int getId() {
            return this.f23104id;
        }

        public String getSub_title() {
            return this.sub_title;
        }

        public String getTitle() {
            return this.title;
        }

        public void setCover(String str) {
            this.cover = str;
        }

        public void setId(int i) {
            this.f23104id = i;
        }

        public void setSub_title(String str) {
            this.sub_title = str;
        }

        public void setTitle(String str) {
            this.title = str;
        }
    }

    /* loaded from: classes.dex */
    public static class MyVipItemEntity implements Serializable {
        private double cheap;
        private boolean isChecked;
        private String month_price;
        private int original_price;
        private int price;
        private int type;
        private String vip_text;

        public MyVipItemEntity() {
        }

        public MyVipItemEntity(int i, int i2, String str, double d, String str2, int i3, boolean z) {
            this.type = i;
            this.price = i2;
            this.month_price = str;
            this.cheap = d;
            this.vip_text = str2;
            this.original_price = i3;
            this.isChecked = z;
        }

        public double getCheap() {
            return this.cheap;
        }

        public String getMonth_price() {
            return this.month_price;
        }

        public double getOriginal_price() {
            return this.original_price;
        }

        public double getPrice() {
            return this.price;
        }

        public int getType() {
            return this.type;
        }

        public String getVip_text() {
            return this.vip_text;
        }

        public boolean isChecked() {
            return this.isChecked;
        }

        public void setCheap(double d) {
            this.cheap = d;
        }

        public void setChecked(boolean z) {
            this.isChecked = z;
        }

        public void setMonth_price(String str) {
            this.month_price = str;
        }

        public void setOriginal_price(int i) {
            this.original_price = i;
        }

        public void setPrice(int i) {
            this.price = i;
        }

        public void setType(int i) {
            this.type = i;
        }

        public void setVip_text(String str) {
            this.vip_text = str;
        }
    }

    /* loaded from: classes.dex */
    public static class MyVipTimeEntity implements Serializable {
        private String expire_time;
        private int is_super_vip;
        private int is_vip;
        private String super_vip_expire_time;

        public String getExpire_time() {
            return this.expire_time;
        }

        public int getIs_super_vip() {
            return this.is_super_vip;
        }

        public int getIs_vip() {
            return this.is_vip;
        }

        public String getSuper_vip_expire_time() {
            return this.super_vip_expire_time;
        }

        public void setExpire_time(String str) {
            this.expire_time = str;
        }

        public void setIs_super_vip(int i) {
            this.is_super_vip = i;
        }

        public void setIs_vip(int i) {
            this.is_vip = i;
        }

        public void setSuper_vip_expire_time(String str) {
            this.super_vip_expire_time = str;
        }
    }

    /* loaded from: classes.dex */
    public static class VipFirstEvent implements Serializable {
        private List<VipFirstEventItem> info;
        private String status;

        public List<VipFirstEventItem> getInfo() {
            return this.info;
        }

        public String getStatus() {
            return this.status;
        }

        public void setInfo(List<VipFirstEventItem> list) {
            this.info = list;
        }

        public void setStatus(String str) {
            this.status = str;
        }
    }

    /* loaded from: classes.dex */
    public static class VipFirstEventItem implements Serializable {
        private int amount;
        private String content;
        private String title;
        private int type;

        public int getAmount() {
            return this.amount;
        }

        public String getContent() {
            return this.content;
        }

        public String getTitle() {
            return this.title;
        }

        public int getType() {
            return this.type;
        }

        public void setAmount(int i) {
            this.amount = i;
        }

        public void setContent(String str) {
            this.content = str;
        }

        public void setTitle(String str) {
            this.title = str;
        }

        public void setType(int i) {
            this.type = i;
        }
    }

    public List<MyVipInfoEntity> getInfo() {
        return this.info;
    }

    public MyVipTimeEntity getIs_super_vip() {
        return this.is_super_vip;
    }

    public MyVipTimeEntity getIs_vip() {
        return this.is_vip;
    }

    public List<MyVipItemEntity> getVip() {
        return this.vip;
    }

    public VipFirstEvent getVip_first_event() {
        return this.vip_first_event;
    }

    public void setInfo(List<MyVipInfoEntity> list) {
        this.info = list;
    }

    public void setIs_super_vip(MyVipTimeEntity myVipTimeEntity) {
        this.is_super_vip = myVipTimeEntity;
    }

    public void setIs_vip(MyVipTimeEntity myVipTimeEntity) {
        this.is_vip = myVipTimeEntity;
    }

    public void setVip(List<MyVipItemEntity> list) {
        this.vip = list;
    }

    public void setVip_first_event(VipFirstEvent vipFirstEvent) {
        this.vip_first_event = vipFirstEvent;
    }
}
