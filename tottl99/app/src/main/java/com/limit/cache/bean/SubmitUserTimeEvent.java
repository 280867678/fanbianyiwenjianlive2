package com.limit.cache.bean;

/* loaded from: classes.dex */
public final class SubmitUserTimeEvent {
    private final long endTime;
    private final long startTime;

    public SubmitUserTimeEvent(long j, long j2) {
        this.startTime = j;
        this.endTime = j2;
    }

    public static /* synthetic */ SubmitUserTimeEvent copy$default(SubmitUserTimeEvent submitUserTimeEvent, long j, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = submitUserTimeEvent.startTime;
        }
        if ((i & 2) != 0) {
            j2 = submitUserTimeEvent.endTime;
        }
        return submitUserTimeEvent.copy(j, j2);
    }

    public final long component1() {
        return this.startTime;
    }

    public final long component2() {
        return this.endTime;
    }

    public final SubmitUserTimeEvent copy(long j, long j2) {
        return new SubmitUserTimeEvent(j, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SubmitUserTimeEvent)) {
            return false;
        }
        SubmitUserTimeEvent submitUserTimeEvent = (SubmitUserTimeEvent) obj;
        return this.startTime == submitUserTimeEvent.startTime && this.endTime == submitUserTimeEvent.endTime;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public int hashCode() {
        return (C5326a.m23657a(this.startTime) * 31) + C5326a.m23657a(this.endTime);
    }

    public String toString() {
        return "SubmitUserTimeEvent(startTime=" + this.startTime + ", endTime=" + this.endTime + ')';
    }
}
