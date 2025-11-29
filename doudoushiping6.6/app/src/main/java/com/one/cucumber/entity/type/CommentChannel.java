package com.one.cucumber.entity.type;

/* loaded from: classes4.dex */
public enum CommentChannel {
    VIDEO_DETAIL(1),
    COMMUNITY(2),
    SHORT_VIDEO(3);
    
    private final int type;

    CommentChannel(int i) {
        this.type = i;
    }

    public int getType() {
        return this.type;
    }

    public static CommentChannel from(int i) {
        CommentChannel[] values;
        for (CommentChannel commentChannel : values()) {
            if (i == commentChannel.getType()) {
                return commentChannel;
            }
        }
        return VIDEO_DETAIL;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "CommentChannel{type=" + this.type + '}';
    }
}
