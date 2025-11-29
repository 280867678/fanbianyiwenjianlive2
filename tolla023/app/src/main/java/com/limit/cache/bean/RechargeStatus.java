package com.limit.cache.bean;

/* loaded from: classes.dex */
public final class RechargeStatus {
    private final int status;

    public RechargeStatus(int i) {
        this.status = i;
    }

    public static /* synthetic */ RechargeStatus copy$default(RechargeStatus rechargeStatus, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = rechargeStatus.status;
        }
        return rechargeStatus.copy(i);
    }

    public final int component1() {
        return this.status;
    }

    public final RechargeStatus copy(int i) {
        return new RechargeStatus(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RechargeStatus) && this.status == ((RechargeStatus) obj).status;
    }

    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        return this.status;
    }

    public String toString() {
        return "RechargeStatus(status=" + this.status + ')';
    }
}
