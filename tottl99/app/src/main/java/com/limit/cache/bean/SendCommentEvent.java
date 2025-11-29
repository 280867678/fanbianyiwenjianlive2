package com.limit.cache.bean;

import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class SendCommentEvent {
    private final String content;

    public SendCommentEvent(String str) {
        C7234l.m30617e(str, "content");
        this.content = str;
    }

    public final String getContent() {
        return this.content;
    }
}
