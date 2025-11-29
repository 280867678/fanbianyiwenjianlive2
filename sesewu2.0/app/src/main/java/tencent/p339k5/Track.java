package tencent.p339k5;

import tencent.p679v4.Format;

/* renamed from: tencent.k5.m */
/* loaded from: classes.dex */
public final class Track {

    /* renamed from: a */
    public final int f12520a;

    /* renamed from: b */
    public final int f12521b;

    /* renamed from: c */
    public final long f12522c;

    /* renamed from: d */
    public final long f12523d;

    /* renamed from: e */
    public final long f12524e;

    /* renamed from: f */
    public final Format f12525f;

    /* renamed from: g */
    public final int f12526g;

    /* renamed from: h */
    public final long[] f12527h;

    /* renamed from: i */
    public final long[] f12528i;

    /* renamed from: j */
    public final int f12529j;

    /* renamed from: k */
    public final TrackEncryptionBox[] f12530k;

    public Track(int i, int i2, long j, long j2, long j3, Format y0Var, int i3, TrackEncryptionBox[] nVarArr, int i4, long[] jArr, long[] jArr2) {
        this.f12520a = i;
        this.f12521b = i2;
        this.f12522c = j;
        this.f12523d = j2;
        this.f12524e = j3;
        this.f12525f = y0Var;
        this.f12526g = i3;
        this.f12530k = nVarArr;
        this.f12529j = i4;
        this.f12527h = jArr;
        this.f12528i = jArr2;
    }

    /* renamed from: a */
    public TrackEncryptionBox m7460a(int i) {
        TrackEncryptionBox[] nVarArr = this.f12530k;
        if (nVarArr == null) {
            return null;
        }
        return nVarArr[i];
    }
}
