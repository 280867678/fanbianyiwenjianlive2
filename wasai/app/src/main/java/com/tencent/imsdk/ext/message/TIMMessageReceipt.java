package com.tencent.imsdk.ext.message;

import com.tencent.imsdk.TIMConversation;

/* loaded from: classes.dex */
public class TIMMessageReceipt {
    private TIMConversation conversation;
    private long timestamp;

    TIMMessageReceipt(TIMConversation tIMConversation, long j) {
        this.timestamp = 0L;
        this.conversation = tIMConversation;
        this.timestamp = j;
    }

    public TIMConversation getConversation() {
        return this.conversation;
    }

    void setConversation(TIMConversation tIMConversation) {
        this.conversation = tIMConversation;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    void setTimestamp(long j) {
        this.timestamp = j;
    }
}
