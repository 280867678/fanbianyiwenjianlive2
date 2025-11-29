package com.seven.movie.commonservice.user.bean;

import java.util.Map;

public class MessageCountp {
    public static final String APPLY_MOIVE = "7";
    public static final String COMMENT = "5";
    public static final String FANS = "6";
    public static final String FEEDBACK = "2";
    public static final String LIKE = "4";
    public static final String REWARD = "7";
    public static final String SYSTEM = "1";
    public static final String USER = "3";
    private Map<String, Integer> messageCount;

    public Map<String, Integer> getMessageCount() {
        return this.messageCount;
    }

    public void setMessageCount(Map<String, Integer> map) {
        this.messageCount = map;
    }

    public int getSystemCount() {
        String str = "1";
        return this.messageCount.containsKey(str) ? ((Integer) this.messageCount.get(str)).intValue() : 0;
    }

    public int getFeedBackCount() {
        String str = "2";
        return this.messageCount.containsKey(str) ? ((Integer) this.messageCount.get(str)).intValue() : 0;
    }

    public int getUserCount() {
        String str = "3";
        return this.messageCount.containsKey(str) ? ((Integer) this.messageCount.get(str)).intValue() : 0;
    }

    public int getLikeCount() {
        String str = "4";
        return this.messageCount.containsKey(str) ? ((Integer) this.messageCount.get(str)).intValue() : 0;
    }

    public int getCommentCount() {
        String str = "5";
        return this.messageCount.containsKey(str) ? ((Integer) this.messageCount.get(str)).intValue() : 0;
    }

    public int getFansCount() {
        String str = "6";
        return this.messageCount.containsKey(str) ? ((Integer) this.messageCount.get(str)).intValue() : 0;
    }

    public int getRewardCount() {
        String str = "7";
        return this.messageCount.containsKey(str) ? ((Integer) this.messageCount.get(str)).intValue() : 0;
    }

    public int getApplyMoiveCount() {
        String str = "7";
        return this.messageCount.containsKey(str) ? ((Integer) this.messageCount.get(str)).intValue() : 0;
    }
}
