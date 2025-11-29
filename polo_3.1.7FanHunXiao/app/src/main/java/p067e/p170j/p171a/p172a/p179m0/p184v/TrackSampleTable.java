package p067e.p170j.p171a.p172a.p179m0.p184v;

import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* renamed from: e.j.a.a.m0.v.o */
/* loaded from: classes.dex */
public final class TrackSampleTable {

    /* renamed from: a */
    public final Track f14376a;

    /* renamed from: b */
    public final int f14377b;

    /* renamed from: c */
    public final long[] f14378c;

    /* renamed from: d */
    public final int[] f14379d;

    /* renamed from: e */
    public final int f14380e;

    /* renamed from: f */
    public final long[] f14381f;

    /* renamed from: g */
    public final int[] f14382g;

    /* renamed from: h */
    public final long f14383h;

    public TrackSampleTable(Track lVar, long[] jArr, int[] iArr, int i, long[] jArr2, int[] iArr2, long j) {
        boolean z = true;
        Assertions.m6343a(iArr.length == jArr2.length);
        Assertions.m6343a(jArr.length == jArr2.length);
        Assertions.m6343a(iArr2.length != jArr2.length ? false : z);
        this.f14376a = lVar;
        this.f14378c = jArr;
        this.f14379d = iArr;
        this.f14380e = i;
        this.f14381f = jArr2;
        this.f14382g = iArr2;
        this.f14383h = j;
        this.f14377b = jArr.length;
    }

    /* renamed from: a */
    public int m8047a(long j) {
        for (int b = C4643i0.m6235b(this.f14381f, j, true, false); b >= 0; b--) {
            if ((this.f14382g[b] & 1) != 0) {
                return b;
            }
        }
        return -1;
    }

    /* renamed from: b */
    public int m8046b(long j) {
        for (int a = C4643i0.m6248a(this.f14381f, j, true, false); a < this.f14381f.length; a++) {
            if ((this.f14382g[a] & 1) != 0) {
                return a;
            }
        }
        return -1;
    }
}
