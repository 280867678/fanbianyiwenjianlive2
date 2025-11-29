package com.one.cucumber.entity.event;

/* loaded from: classes4.dex */
public class RefreshAttentionEvent {
    public int action;
    public String inviteCode;

    public RefreshAttentionEvent(String str, int i) {
        this.inviteCode = str;
        this.action = i;
    }
}
