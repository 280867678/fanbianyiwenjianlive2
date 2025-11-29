package com.one.cucumber.entity;

import java.util.List;

/* loaded from: classes4.dex */
public class PromoBean {
    private int dailyDownNum;
    private int dailyShortViewNum;
    private int dailyViewNum;
    private int exentionDay;
    private int inviteCnt;
    private int level;
    private String levelName;
    private int personNum;
    private List<PromoItem> promoList;
    private String title;
    private int vipDay;

    public int getDailyDownNum() {
        return this.dailyDownNum;
    }

    public void setDailyDownNum(int i) {
        this.dailyDownNum = i;
    }

    public int getLevel() {
        return this.level;
    }

    public void setLevel(int i) {
        this.level = i;
    }

    public int getPersonNum() {
        return this.personNum;
    }

    public void setPersonNum(int i) {
        this.personNum = i;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public int getDailyViewNum() {
        return this.dailyViewNum;
    }

    public void setDailyViewNum(int i) {
        this.dailyViewNum = i;
    }

    public int getVipDay() {
        return this.vipDay;
    }

    public void setVipDay(int i) {
        this.vipDay = i;
    }

    public String getLevelName() {
        return this.levelName;
    }

    public void setLevelName(String str) {
        this.levelName = str;
    }

    public int getExentionDay() {
        return this.exentionDay;
    }

    public void setExentionDay(int i) {
        this.exentionDay = i;
    }

    public int getDailyShortViewNum() {
        return this.dailyShortViewNum;
    }

    public void setDailyShortViewNum(int i) {
        this.dailyShortViewNum = i;
    }

    public List<PromoItem> getPromoList() {
        return this.promoList;
    }

    public void setPromoList(List<PromoItem> list) {
        this.promoList = list;
    }

    public int getInviteCnt() {
        return this.inviteCnt;
    }

    public void setInviteCnt(int i) {
        this.inviteCnt = i;
    }

    /* loaded from: classes4.dex */
    public class PromoItem {
        private String channelCode;
        private int dailyDownNum;
        private int dailyShortViewNum;
        private int dailyViewNum;
        private int level;
        private int personNum;
        private String title;

        public PromoItem() {
        }

        public int getDailyDownNum() {
            return this.dailyDownNum;
        }

        public void setDailyDownNum(int i) {
            this.dailyDownNum = i;
        }

        public int getLevel() {
            return this.level;
        }

        public void setLevel(int i) {
            this.level = i;
        }

        public int getPersonNum() {
            return this.personNum;
        }

        public void setPersonNum(int i) {
            this.personNum = i;
        }

        public String getTitle() {
            return this.title;
        }

        public void setTitle(String str) {
            this.title = str;
        }

        public int getDailyViewNum() {
            return this.dailyViewNum;
        }

        public void setDailyViewNum(int i) {
            this.dailyViewNum = i;
        }

        public int getDailyShortViewNum() {
            return this.dailyShortViewNum;
        }

        public void setDailyShortViewNum(int i) {
            this.dailyShortViewNum = i;
        }

        public String getChannelCode() {
            return this.channelCode;
        }

        public void setChannelCode(String str) {
            this.channelCode = str;
        }
    }

    public String toString() {
        return "PromoBean{dailyDownNum=" + this.dailyDownNum + ", level=" + this.level + ", personNum=" + this.personNum + ", title='" + this.title + "', dailyViewNum=" + this.dailyViewNum + ", vipDay=" + this.vipDay + ", levelName='" + this.levelName + "', exentionDay=" + this.exentionDay + ", dailyShortViewNum=" + this.dailyShortViewNum + ", promoList=" + this.promoList + '}';
    }
}
