package com.niming.weipa.model;

import java.io.Serializable;

/* loaded from: classes2.dex */
public class AppUpdate2 implements Serializable {
    private AppRuleBean app_rule;
    private String app_url;
    private String created_at;
    private String device_type;
    private int force;

    /* renamed from: id */
    private int f29280id;
    private String official_url;
    private String package_path;
    private String remark;
    private int status;
    private String title;
    private String updated_at;
    private String version_code;
    private String version_type;

    public String getOfficial_url() {
        return this.official_url;
    }

    public void setOfficial_url(String str) {
        this.official_url = str;
    }

    public AppRuleBean getApp_rule() {
        return this.app_rule;
    }

    public void setApp_rule(AppRuleBean appRuleBean) {
        this.app_rule = appRuleBean;
    }

    public String getVersion_type() {
        return this.version_type;
    }

    public void setVersion_type(String str) {
        this.version_type = str;
    }

    public String getApp_url() {
        return this.app_url;
    }

    public void setApp_url(String str) {
        this.app_url = str;
    }

    public int getId() {
        return this.f29280id;
    }

    public void setId(int i) {
        this.f29280id = i;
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

    public String getDevice_type() {
        return this.device_type;
    }

    public void setDevice_type(String str) {
        this.device_type = str;
    }

    public int getForce() {
        return this.force;
    }

    public void setForce(int i) {
        this.force = i;
    }

    public String getVersion_code() {
        return this.version_code;
    }

    public void setVersion_code(String str) {
        this.version_code = str;
    }

    public String getPackage_path() {
        return this.package_path;
    }

    public void setPackage_path(String str) {
        this.package_path = str;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public String getCreated_at() {
        return this.created_at;
    }

    public void setCreated_at(String str) {
        this.created_at = str;
    }

    public String getUpdated_at() {
        return this.updated_at;
    }

    public void setUpdated_at(String str) {
        this.updated_at = str;
    }

    /* loaded from: classes2.dex */
    public static class AppRuleBean implements Serializable {
        private String fee;
        private String max_coins;
        private String min_coins;
        private String money;

        public String getFee() {
            return this.fee;
        }

        public void setFee(String str) {
            this.fee = str;
        }

        public String getMoney() {
            return this.money;
        }

        public void setMoney(String str) {
            this.money = str;
        }

        public String getMin_coins() {
            return this.min_coins;
        }

        public void setMin_coins(String str) {
            this.min_coins = str;
        }

        public String getMax_coins() {
            return this.max_coins;
        }

        public void setMax_coins(String str) {
            this.max_coins = str;
        }
    }
}
