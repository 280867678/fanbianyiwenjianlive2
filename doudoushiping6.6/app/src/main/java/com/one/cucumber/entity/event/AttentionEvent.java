package com.one.cucumber.entity.event;

import com.one.cucumber.utils.C10721u;

/* loaded from: classes4.dex */
public class AttentionEvent {
    private boolean attention;
    private String inviteCode;

    public AttentionEvent(String str, boolean z) {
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

    public static void changeAttention(String str, boolean z) {
        C10721u.m36063d(new AttentionEvent(str, z));
    }
}
