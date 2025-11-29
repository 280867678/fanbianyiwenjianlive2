package com.limit.shortvideo.p352dc;

/* renamed from: com.limit.shortvideo.dc.FansData */
/* loaded from: classes.dex */
public final class FansData {

    /* renamed from: p */
    private final int f25380p;

    /* renamed from: u */
    private final int f25381u;

    public FansData(int i, int i2) {
        this.f25380p = i;
        this.f25381u = i2;
    }

    public static /* synthetic */ FansData copy$default(FansData fansData, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = fansData.f25380p;
        }
        if ((i3 & 2) != 0) {
            i2 = fansData.f25381u;
        }
        return fansData.copy(i, i2);
    }

    public final int component1() {
        return this.f25380p;
    }

    public final int component2() {
        return this.f25381u;
    }

    public final FansData copy(int i, int i2) {
        return new FansData(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FansData)) {
            return false;
        }
        FansData fansData = (FansData) obj;
        return this.f25380p == fansData.f25380p && this.f25381u == fansData.f25381u;
    }

    public final int getP() {
        return this.f25380p;
    }

    public final int getU() {
        return this.f25381u;
    }

    public int hashCode() {
        return (this.f25380p * 31) + this.f25381u;
    }

    public String toString() {
        return "FansData(p=" + this.f25380p + ", u=" + this.f25381u + ')';
    }
}
