package com.one.tomato.entity.event;

/* loaded from: classes.dex */
public class NewMessage {
    private boolean isShowRead;

    public NewMessage(boolean z) {
        this.isShowRead = z;
    }

    public boolean isShowRead() {
        return this.isShowRead;
    }

    public void setShowRead(boolean z) {
        this.isShowRead = z;
    }
}
