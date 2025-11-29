package com.one.cucumber.entity;

import java.util.ArrayList;

/* loaded from: classes4.dex */
public class VipLevelQueryBean {
    private int currentIntegral;
    private int currentLevel;
    private int nextLevelIntegral;
    private ArrayList<VipLevelListBean> vipLevelList;

    public int getCurrentIntegral() {
        return this.currentIntegral;
    }

    public void setCurrentIntegral(int i) {
        this.currentIntegral = i;
    }

    public int getCurrentLevel() {
        return this.currentLevel;
    }

    public void setCurrentLevel(int i) {
        this.currentLevel = i;
    }

    public int getNextLevelIntegral() {
        return this.nextLevelIntegral;
    }

    public void setNextLevelIntegral(int i) {
        this.nextLevelIntegral = i;
    }

    public ArrayList<VipLevelListBean> getVipLevelList() {
        return this.vipLevelList;
    }

    public void setVipLevelList(ArrayList<VipLevelListBean> arrayList) {
        this.vipLevelList = arrayList;
    }

    /* loaded from: classes4.dex */
    public static class VipLevelListBean {
        private int high;
        private int vipLevel;
        private int vipLevelIntegeral;

        public int getHigh() {
            return this.high;
        }

        public void setHigh(int i) {
            this.high = i;
        }

        public int getVipLevel() {
            return this.vipLevel;
        }

        public void setVipLevel(int i) {
            this.vipLevel = i;
        }

        public int getVipLevelIntegeral() {
            return this.vipLevelIntegeral;
        }

        public void setVipLevelIntegeral(int i) {
            this.vipLevelIntegeral = i;
        }
    }
}
