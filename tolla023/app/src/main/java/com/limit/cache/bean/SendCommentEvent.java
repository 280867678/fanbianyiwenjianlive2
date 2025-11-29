package com.limit.cache.bean;

import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class SendCommentEvent {
    private final String content;

    public SendCommentEvent(String str) {
        C7603l.m1980e(str, "content");
        this.content = str;
    }

    public final String getContent() {
        return this.content;
    }
}
