package com.lingrui.app.entity;

/* loaded from: classes6.dex */
public class Version {
    private int code;
    private DataBean data;
    private String msg;

    public int getCode() {
        return this.code;
    }

    public void setCode(int i) {
        this.code = i;
    }

    public String getMsg() {
        return this.msg;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public DataBean getData() {
        return this.data;
    }

    public void setData(DataBean dataBean) {
        this.data = dataBean;
    }

    /* loaded from: classes6.dex */
    public static class DataBean {
        private String app_name;
        private int appid;
        private String client_type;
        private String contact_us;
        private String desc;
        private String download_url;
        private int id;
        private int must_update;
        private String number;
        private String share_img;
        private String title;
        private String url;

        public int getId() {
            return this.id;
        }

        public void setId(int i) {
            this.id = i;
        }

        public int getAppid() {
            return this.appid;
        }

        public void setAppid(int i) {
            this.appid = i;
        }

        public String getTitle() {
            return this.title;
        }

        public void setTitle(String str) {
            this.title = str;
        }

        public String getNumber() {
            return this.number;
        }

        public void setNumber(String str) {
            this.number = str;
        }

        public String getUrl() {
            return this.url;
        }

        public void setUrl(String str) {
            this.url = str;
        }

        public String getClient_type() {
            return this.client_type;
        }

        public void setClient_type(String str) {
            this.client_type = str;
        }

        public int getMust_update() {
            return this.must_update;
        }

        public void setMust_update(int i) {
            this.must_update = i;
        }

        public String getDesc() {
            return this.desc;
        }

        public void setDesc(String str) {
            this.desc = str;
        }

        public String getShare_img() {
            return this.share_img;
        }

        public void setShare_img(String str) {
            this.share_img = str;
        }

        public String getDownload_url() {
            return this.download_url;
        }

        public void setDownload_url(String str) {
            this.download_url = str;
        }

        public String getContact_us() {
            return this.contact_us;
        }

        public void setContact_us(String str) {
            this.contact_us = str;
        }

        public String getApp_name() {
            return this.app_name;
        }

        public void setApp_name(String str) {
            this.app_name = str;
        }
    }
}
