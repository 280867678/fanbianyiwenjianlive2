package com.seven.movie.commonservice.user.bean;

import java.util.List;

/* loaded from: classes10.dex */
public class Messagep {
    private List<FeedBackMessageInfo> feedbackMessages;
    private long lastTime;
    private List<MessageListp> systemMessages;
    private List<MessageListp> userMessages;

    public List<MessageListp> getUserMessages() {
        return this.userMessages;
    }

    public void setUserMessages(List<MessageListp> list) {
        this.userMessages = list;
    }

    public long getLastTime() {
        return this.lastTime;
    }

    public void setLastTime(long j) {
        this.lastTime = j;
    }

    public List<MessageListp> getSYSTEM() {
        return this.systemMessages;
    }

    public void setSYSTEM(List<MessageListp> list) {
        this.systemMessages = list;
    }

    public List<FeedBackMessageInfo> getFEEDBACK() {
        return this.feedbackMessages;
    }

    public void setFEEDBACK(List<FeedBackMessageInfo> list) {
        this.feedbackMessages = list;
    }
}
