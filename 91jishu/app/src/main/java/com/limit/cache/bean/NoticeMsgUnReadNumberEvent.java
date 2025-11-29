package com.limit.cache.bean;

/* loaded from: classes.dex */
public final class NoticeMsgUnReadNumberEvent {
    private final int number;

    public NoticeMsgUnReadNumberEvent(int i) {
        this.number = i;
    }

    public static /* synthetic */ NoticeMsgUnReadNumberEvent copy$default(NoticeMsgUnReadNumberEvent noticeMsgUnReadNumberEvent, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = noticeMsgUnReadNumberEvent.number;
        }
        return noticeMsgUnReadNumberEvent.copy(i);
    }

    public final int component1() {
        return this.number;
    }

    public final NoticeMsgUnReadNumberEvent copy(int i) {
        return new NoticeMsgUnReadNumberEvent(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof NoticeMsgUnReadNumberEvent) && this.number == ((NoticeMsgUnReadNumberEvent) obj).number;
    }

    public final int getNumber() {
        return this.number;
    }

    public int hashCode() {
        return this.number;
    }

    public String toString() {
        return "NoticeMsgUnReadNumberEvent(number=" + this.number + ')';
    }
}
