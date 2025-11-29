package com.limit.cache.bean;

/* loaded from: classes.dex */
public final class NoticeUnReadNumberEvent {
    private final int number;

    public NoticeUnReadNumberEvent(int i) {
        this.number = i;
    }

    public static /* synthetic */ NoticeUnReadNumberEvent copy$default(NoticeUnReadNumberEvent noticeUnReadNumberEvent, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = noticeUnReadNumberEvent.number;
        }
        return noticeUnReadNumberEvent.copy(i);
    }

    public final int component1() {
        return this.number;
    }

    public final NoticeUnReadNumberEvent copy(int i) {
        return new NoticeUnReadNumberEvent(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof NoticeUnReadNumberEvent) && this.number == ((NoticeUnReadNumberEvent) obj).number;
    }

    public final int getNumber() {
        return this.number;
    }

    public int hashCode() {
        return this.number;
    }

    public String toString() {
        return "NoticeUnReadNumberEvent(number=" + this.number + ')';
    }
}
