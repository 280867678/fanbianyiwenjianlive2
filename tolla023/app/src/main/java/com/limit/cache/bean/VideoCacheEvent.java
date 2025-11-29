package com.limit.cache.bean;

/* loaded from: classes.dex */
public final class VideoCacheEvent {
    private final int type;

    public VideoCacheEvent(int i) {
        this.type = i;
    }

    public static /* synthetic */ VideoCacheEvent copy$default(VideoCacheEvent videoCacheEvent, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = videoCacheEvent.type;
        }
        return videoCacheEvent.copy(i);
    }

    public final int component1() {
        return this.type;
    }

    public final VideoCacheEvent copy(int i) {
        return new VideoCacheEvent(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof VideoCacheEvent) && this.type == ((VideoCacheEvent) obj).type;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        return this.type;
    }

    public String toString() {
        return "VideoCacheEvent(type=" + this.type + ')';
    }
}
