package com.limit.cache.bean;

import p421f.p435x.p437c.C7261l;

/* loaded from: classes.dex */
public final class SendCommentEvent {
    private final String content;

    public SendCommentEvent(String str) {
        C7261l.m1863e(str, "content");
        this.content = str;
    }

    public final String getContent() {
        return this.content;
    }
}
