package com.one.cucumber.entity;

import java.io.Serializable;
import java.util.List;

/* loaded from: classes4.dex */
public class EverydayPromoteBean implements Serializable {
    private List<GameListBean> gameList;
    private List<PayBean> serlist;
    private UserIncomeBean userIncome;

    public List<PayBean> getSerlist() {
        return this.serlist;
    }

    public void setSerlist(List<PayBean> list) {
        this.serlist = list;
    }

    public UserIncomeBean getUserIncome() {
        return this.userIncome;
    }

    public void setUserIncome(UserIncomeBean userIncomeBean) {
        this.userIncome = userIncomeBean;
    }

    public List<GameListBean> getGameList() {
        return this.gameList;
    }

    public void setGameList(List<GameListBean> list) {
        this.gameList = list;
    }

    /* loaded from: classes4.dex */
    public static class UserIncomeBean implements Serializable {
        private int totalIncome;
        private int yesterdayIncome;

        public int getTotalIncome() {
            return this.totalIncome;
        }

        public void setTotalIncome(int i) {
            this.totalIncome = i;
        }

        public int getYesterdayIncome() {
            return this.yesterdayIncome;
        }

        public void setYesterdayIncome(int i) {
            this.yesterdayIncome = i;
        }
    }

    /* loaded from: classes4.dex */
    public static class GameListBean implements Serializable {
        private String channelId;
        private String descs;

        /* renamed from: id */
        private int f29507id;
        private String link;
        private String logo;
        private String name;
        private String shareProportionStr;

        public String getShareProportionStr() {
            return this.shareProportionStr;
        }

        public void setShareProportionStr(String str) {
            this.shareProportionStr = str;
        }

        public String getDescs() {
            return this.descs;
        }

        public void setDescs(String str) {
            this.descs = str;
        }

        public String getName() {
            return this.name;
        }

        public void setName(String str) {
            this.name = str;
        }

        public String getLink() {
            return this.link;
        }

        public void setLink(String str) {
            this.link = str;
        }

        public String getLogo() {
            return this.logo;
        }

        public void setLogo(String str) {
            this.logo = str;
        }

        public int getId() {
            return this.f29507id;
        }

        public void setId(int i) {
            this.f29507id = i;
        }

        public String getChannelId() {
            return this.channelId;
        }

        public void setChannelId(String str) {
            this.channelId = str;
        }
    }

    /* loaded from: classes4.dex */
    public static class PayBean implements Serializable {
        private String account;
        private String link;
        private String name;
        private String type;

        public String getLink() {
            return this.link;
        }

        public void setLink(String str) {
            this.link = str;
        }

        public String getName() {
            return this.name;
        }

        public void setName(String str) {
            this.name = str;
        }

        public String getType() {
            return this.type;
        }

        public void setType(String str) {
            this.type = str;
        }

        public String getAccount() {
            return this.account;
        }

        public void setAccount(String str) {
            this.account = str;
        }
    }
}
