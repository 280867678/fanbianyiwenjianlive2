package com.limit.cache.bean;

/* loaded from: classes.dex */
public final class MineNoticeMsgUnReadNumberEvent {
    private final int number;

    public MineNoticeMsgUnReadNumberEvent(int i) {
        this.number = i;
    }

    public static /* synthetic */ MineNoticeMsgUnReadNumberEvent copy$default(MineNoticeMsgUnReadNumberEvent mineNoticeMsgUnReadNumberEvent, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = mineNoticeMsgUnReadNumberEvent.number;
        }
        return mineNoticeMsgUnReadNumberEvent.copy(i);
    }

    public final int component1() {
        return this.number;
    }

    public final MineNoticeMsgUnReadNumberEvent copy(int i) {
        return new MineNoticeMsgUnReadNumberEvent(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MineNoticeMsgUnReadNumberEvent) && this.number == ((MineNoticeMsgUnReadNumberEvent) obj).number;
    }

    public final int getNumber() {
        return this.number;
    }

    public int hashCode() {
        return this.number;
    }

    public String toString() {
        return "MineNoticeMsgUnReadNumberEvent(number=" + this.number + ')';
    }
}
