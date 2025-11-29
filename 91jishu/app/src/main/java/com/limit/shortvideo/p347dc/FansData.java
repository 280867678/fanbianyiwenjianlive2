package com.limit.shortvideo.p347dc;

/* renamed from: com.limit.shortvideo.dc.FansData */
/* loaded from: classes.dex */
public final class FansData {

    /* renamed from: p */
    private final int f24622p;

    /* renamed from: u */
    private final int f24623u;

    public FansData(int i, int i2) {
        this.f24622p = i;
        this.f24623u = i2;
    }

    public static /* synthetic */ FansData copy$default(FansData fansData, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = fansData.f24622p;
        }
        if ((i3 & 2) != 0) {
            i2 = fansData.f24623u;
        }
        return fansData.copy(i, i2);
    }

    public final int component1() {
        return this.f24622p;
    }

    public final int component2() {
        return this.f24623u;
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
        return this.f24622p == fansData.f24622p && this.f24623u == fansData.f24623u;
    }

    public final int getP() {
        return this.f24622p;
    }

    public final int getU() {
        return this.f24623u;
    }

    public int hashCode() {
        return (this.f24622p * 31) + this.f24623u;
    }

    public String toString() {
        return "FansData(p=" + this.f24622p + ", u=" + this.f24623u + ')';
    }
}
