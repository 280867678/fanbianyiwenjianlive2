package com.limit.shortvideo.p348dc;

/* renamed from: com.limit.shortvideo.dc.FansData */
/* loaded from: classes.dex */
public final class FansData {

    /* renamed from: p */
    private final int f22470p;

    /* renamed from: u */
    private final int f22471u;

    public FansData(int i, int i2) {
        this.f22470p = i;
        this.f22471u = i2;
    }

    public static /* synthetic */ FansData copy$default(FansData fansData, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = fansData.f22470p;
        }
        if ((i3 & 2) != 0) {
            i2 = fansData.f22471u;
        }
        return fansData.copy(i, i2);
    }

    public final int component1() {
        return this.f22470p;
    }

    public final int component2() {
        return this.f22471u;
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
        return this.f22470p == fansData.f22470p && this.f22471u == fansData.f22471u;
    }

    public final int getP() {
        return this.f22470p;
    }

    public final int getU() {
        return this.f22471u;
    }

    public int hashCode() {
        return (this.f22470p * 31) + this.f22471u;
    }

    public String toString() {
        return "FansData(p=" + this.f22470p + ", u=" + this.f22471u + ')';
    }
}
