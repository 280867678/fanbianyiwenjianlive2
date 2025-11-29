package com.niming.weipa.model;

import java.util.List;

/* loaded from: classes2.dex */
public class GameModel {

    /* renamed from: ad */
    private List<Ad2> f29301ad;
    private String balance;
    private List<ListBean> list;

    public String getBalance() {
        return this.balance;
    }

    public void setBalance(String str) {
        this.balance = str;
    }

    public List<Ad2> getAd() {
        return this.f29301ad;
    }

    public void setAd(List<Ad2> list) {
        this.f29301ad = list;
    }

    public List<ListBean> getList() {
        return this.list;
    }

    public void setList(List<ListBean> list) {
        this.list = list;
    }

    /* loaded from: classes2.dex */
    public static class ListBean {
        private String code;
        private String description;
        private String image;
        private String name;

        public String getCode() {
            return this.code;
        }

        public void setCode(String str) {
            this.code = str;
        }

        public String getName() {
            return this.name;
        }

        public void setName(String str) {
            this.name = str;
        }

        public String getImage() {
            return this.image;
        }

        public void setImage(String str) {
            this.image = str;
        }

        public String getDescription() {
            return this.description;
        }

        public void setDescription(String str) {
            this.description = str;
        }
    }
}
