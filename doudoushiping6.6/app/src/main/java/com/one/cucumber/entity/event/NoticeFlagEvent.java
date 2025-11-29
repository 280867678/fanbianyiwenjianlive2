package com.one.cucumber.entity.event;

/* loaded from: classes4.dex */
public class NoticeFlagEvent {
    private boolean haveUnreadNotice;

    public NoticeFlagEvent(boolean z) {
        this.haveUnreadNotice = false;
        this.haveUnreadNotice = z;
    }

    public boolean haveUnreadNotice() {
        return this.haveUnreadNotice;
    }
}
