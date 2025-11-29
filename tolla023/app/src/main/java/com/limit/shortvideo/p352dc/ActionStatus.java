package com.limit.shortvideo.p352dc;

/* renamed from: com.limit.shortvideo.dc.ActionStatus */
/* loaded from: classes.dex */
public final class ActionStatus {
    private final int status;

    public ActionStatus(int i) {
        this.status = i;
    }

    public static /* synthetic */ ActionStatus copy$default(ActionStatus actionStatus, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = actionStatus.status;
        }
        return actionStatus.copy(i);
    }

    public final int component1() {
        return this.status;
    }

    public final ActionStatus copy(int i) {
        return new ActionStatus(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ActionStatus) && this.status == ((ActionStatus) obj).status;
    }

    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        return this.status;
    }

    public String toString() {
        return "ActionStatus(status=" + this.status + ')';
    }
}
