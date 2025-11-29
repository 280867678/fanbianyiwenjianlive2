package com.seven.movie.commonservice.wallet.bean;

import java.util.List;

public class AppPromotionConfigp {
    private int brandId;
    private List<FourBean> four;
    private boolean openAgent;
    private List<TotalBean> total;

    public static class FourBean {
        private int levelNum;
        private int rate;

        public int getLevelNum() {
            return this.levelNum;
        }

        public void setLevelNum(int i) {
            this.levelNum = i;
        }

        public int getRate() {
            return this.rate;
        }

        public void setRate(int i) {
            this.rate = i;
        }
    }

    public static class TotalBean {
        private int max;
        private int min;
        private int rate;

        public int getMax() {
            return this.max;
        }

        public void setMax(int i) {
            this.max = i;
        }

        public int getMin() {
            return this.min;
        }

        public void setMin(int i) {
            this.min = i;
        }

        public int getRate() {
            return this.rate;
        }

        public void setRate(int i) {
            this.rate = i;
        }
    }

    public int getBrandId() {
        return this.brandId;
    }

    public void setBrandId(int i) {
        this.brandId = i;
    }

    public boolean isOpenAgent() {
        return this.openAgent;
    }

    public void setOpenAgent(boolean z) {
        this.openAgent = z;
    }

    public List<FourBean> getFour() {
        return this.four;
    }

    public void setFour(List<FourBean> list) {
        this.four = list;
    }

    public List<TotalBean> getTotal() {
        return this.total;
    }

    public void setTotal(List<TotalBean> list) {
        this.total = list;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AppPromotionConfigp{brandId=");
        stringBuilder.append(this.brandId);
        stringBuilder.append(", openAgent=");
        stringBuilder.append(this.openAgent);
        stringBuilder.append(", four=");
        stringBuilder.append(this.four);
        stringBuilder.append(", total=");
        stringBuilder.append(this.total);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    public String getPromotionRate() {
        List list = this.four;
        if (list == null || list.size() <= 0) {
            return "0%";
        }
        StringBuilder stringBuilder = new StringBuilder();
        List list2 = this.four;
        stringBuilder.append(((FourBean) list2.get(list2.size() - 1)).rate);
        stringBuilder.append("%");
        return stringBuilder.toString();
    }
}
