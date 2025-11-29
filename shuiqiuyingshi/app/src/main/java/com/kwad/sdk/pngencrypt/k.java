package com.kwad.sdk.pngencrypt;

/* loaded from: classes6.dex */
public final class k {

    /* renamed from: a  reason: collision with root package name */
    public final int f3683a;

    /* renamed from: b  reason: collision with root package name */
    public final int f3684b;
    public final int c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final int i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;
    private long n = -1;
    private long o = -1;

    public k(int i, int i2, int i3, boolean z, boolean z2, boolean z3) {
        this.f3683a = i;
        this.f3684b = i2;
        this.e = z;
        this.g = z3;
        this.f = z2;
        if (!z2 || !z3) {
            int i4 = (z2 || z3) ? z ? 2 : 1 : z ? 4 : 3;
            this.d = i4;
            this.c = i3;
            boolean z4 = i3 < 8;
            this.h = z4;
            int i5 = i4 * i3;
            this.i = i5;
            this.j = (i5 + 7) / 8;
            int i6 = ((i5 * i) + 7) / 8;
            this.k = i6;
            int i7 = i4 * i;
            this.l = i7;
            this.m = !z4 ? i7 : i6;
            if (i3 == 1 || i3 == 2 || i3 == 4) {
                if (!z3 && !z2) {
                    throw new PngjException("only indexed or grayscale can have bitdepth=" + i3);
                }
            } else if (i3 != 8) {
                if (i3 != 16) {
                    throw new PngjException("invalid bitdepth=" + i3);
                } else if (z3) {
                    throw new PngjException("indexed can't have bitdepth=" + i3);
                }
            }
            if (i <= 0 || i > 16777216) {
                throw new PngjException("invalid cols=" + i + " ???");
            } else if (i2 > 0 && i2 <= 16777216) {
                if (i7 <= 0) {
                    throw new PngjException("invalid image parameters (overflow?)");
                }
                return;
            } else {
                throw new PngjException("invalid rows=" + i2 + " ???");
            }
        }
        throw new PngjException("palette and greyscale are mutually exclusive");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        k kVar = (k) obj;
        return this.e == kVar.e && this.c == kVar.c && this.f3683a == kVar.f3683a && this.f == kVar.f && this.g == kVar.g && this.f3684b == kVar.f3684b;
    }

    public final int hashCode() {
        int i = 1231;
        int i2 = ((((((((this.e ? 1231 : 1237) + 31) * 31) + this.c) * 31) + this.f3683a) * 31) + (this.f ? 1231 : 1237)) * 31;
        if (!this.g) {
            i = 1237;
        }
        return ((i2 + i) * 31) + this.f3684b;
    }

    public final String toString() {
        return "ImageInfo [cols=" + this.f3683a + ", rows=" + this.f3684b + ", bitDepth=" + this.c + ", channels=" + this.d + ", alpha=" + this.e + ", greyscale=" + this.f + ", indexed=" + this.g + "]";
    }
}
