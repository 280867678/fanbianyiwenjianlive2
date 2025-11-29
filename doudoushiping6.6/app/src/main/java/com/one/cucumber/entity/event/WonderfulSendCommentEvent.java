package com.one.cucumber.entity.event;

/* loaded from: classes4.dex */
public class WonderfulSendCommentEvent {
    public String content;
    public int position;
    public int secionId;

    public WonderfulSendCommentEvent(String str, int i, int i2) {
        this.content = str;
        this.position = i2;
        this.secionId = i;
    }
}
