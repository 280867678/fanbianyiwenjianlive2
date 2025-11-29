package com.seven.movie.commonservice.lvideo.bean;

import java.util.List;

/* loaded from: classes10.dex */
public class LevelDataBean {
    private int applicationState;
    private int avatarId;
    private String avatarPath;
    private int income;
    private List<LevelListBean> levelList;
    private List<String> likesNum;
    private String nickName;
    private Integer upLevel;
    private Integer vipType;
    private List<Integer> worksNum;

    public int getApplicationState() {
        return this.applicationState;
    }

    public void setApplicationState(int i) {
        this.applicationState = i;
    }

    public int getAvatarId() {
        return this.avatarId;
    }

    public void setAvatarId(int i) {
        this.avatarId = i;
    }

    public String getAvatarPath() {
        return this.avatarPath;
    }

    public void setAvatarPath(String str) {
        this.avatarPath = str;
    }

    public int getIncome() {
        return this.income;
    }

    public void setIncome(int i) {
        this.income = i;
    }

    public String getNickName() {
        return this.nickName;
    }

    public void setNickName(String str) {
        this.nickName = str;
    }

    public Integer getUpLevel() {
        return this.upLevel;
    }

    public void setUpLevel(Integer num) {
        this.upLevel = num;
    }

    public Integer getVipType() {
        return this.vipType;
    }

    public void setVipType(Integer num) {
        this.vipType = num;
    }

    public List<LevelListBean> getLevelList() {
        return this.levelList;
    }

    public void setLevelList(List<LevelListBean> list) {
        this.levelList = list;
    }

    public List<String> getLikesNum() {
        return this.likesNum;
    }

    public void setLikesNum(List<String> list) {
        this.likesNum = list;
    }

    public List<Integer> getWorksNum() {
        return this.worksNum;
    }

    public void setWorksNum(List<Integer> list) {
        this.worksNum = list;
    }

    /* loaded from: classes10.dex */
    public static class LevelListBean {
        private int agentRate;
        private int commonRate;
        private int income;
        private int level;
        private int likeNum;
        private int monthRate;
        private int quarterRate;
        private int shortUpNum;
        private int vodNum;
        private int vodUpNum;
        private int yearRate;

        public int getVodUpNum() {
            return this.vodUpNum;
        }

        public void setVodUpNum(int i) {
            this.vodUpNum = i;
        }

        public int getShortUpNum() {
            return this.shortUpNum;
        }

        public void setShortUpNum(int i) {
            this.shortUpNum = i;
        }

        public int getLikeNum() {
            return this.likeNum;
        }

        public void setLikeNum(int i) {
            this.likeNum = i;
        }

        public int getVodNum() {
            return this.vodNum;
        }

        public void setVodNum(int i) {
            this.vodNum = i;
        }

        public int getAgentRate() {
            return this.agentRate;
        }

        public void setAgentRate(int i) {
            this.agentRate = i;
        }

        public int getCommonRate() {
            return this.commonRate;
        }

        public void setCommonRate(int i) {
            this.commonRate = i;
        }

        public int getIncome() {
            return this.income;
        }

        public void setIncome(int i) {
            this.income = i;
        }

        public int getLevel() {
            return this.level;
        }

        public void setLevel(int i) {
            this.level = i;
        }

        public int getMonthRate() {
            return this.monthRate;
        }

        public void setMonthRate(int i) {
            this.monthRate = i;
        }

        public int getQuarterRate() {
            return this.quarterRate;
        }

        public void setQuarterRate(int i) {
            this.quarterRate = i;
        }

        public int getYearRate() {
            return this.yearRate;
        }

        public void setYearRate(int i) {
            this.yearRate = i;
        }
    }
}
