package com.one.cucumber.entity.event;

import java.io.Serializable;

/* loaded from: classes4.dex */
public class AttentionChangedEvent implements Serializable {
    private boolean attention;
    private String inviteCode;

    public AttentionChangedEvent(String str, boolean z) {
        this.inviteCode = str;
        this.attention = z;
    }

    public String getInviteCode() {
        return this.inviteCode;
    }

    public boolean attention() {
        return this.attention;
    }

    public String toString() {
        return "AttentionChangedEvent{inviteCode='" + this.inviteCode + "', attention=" + this.attention + '}';
    }
}
