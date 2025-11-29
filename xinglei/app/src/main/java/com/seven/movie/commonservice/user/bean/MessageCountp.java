package com.seven.movie.commonservice.user.bean;

import java.util.Map;

/* loaded from: classes10.dex */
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
        if (this.messageCount.containsKey("1")) {
            return this.messageCount.get("1").intValue();
        }
        return 0;
    }

    public int getFeedBackCount() {
        if (this.messageCount.containsKey("2")) {
            return this.messageCount.get("2").intValue();
        }
        return 0;
    }

    public int getUserCount() {
        if (this.messageCount.containsKey("3")) {
            return this.messageCount.get("3").intValue();
        }
        return 0;
    }

    public int getLikeCount() {
        if (this.messageCount.containsKey("4")) {
            return this.messageCount.get("4").intValue();
        }
        return 0;
    }

    public int getCommentCount() {
        if (this.messageCount.containsKey("5")) {
            return this.messageCount.get("5").intValue();
        }
        return 0;
    }

    public int getFansCount() {
        if (this.messageCount.containsKey("6")) {
            return this.messageCount.get("6").intValue();
        }
        return 0;
    }

    public int getRewardCount() {
        if (this.messageCount.containsKey("7")) {
            return this.messageCount.get("7").intValue();
        }
        return 0;
    }

    public int getApplyMoiveCount() {
        if (this.messageCount.containsKey("7")) {
            return this.messageCount.get("7").intValue();
        }
        return 0;
    }
}
