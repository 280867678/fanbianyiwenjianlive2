package e.j.a.a.m0.v;

import e.j.a.a.w0.e;
import e.j.a.a.w0.i0;

/* compiled from: TrackSampleTable.java */
/* loaded from: classes.dex */
public final class o {

    /* renamed from: a  reason: collision with root package name */
    public final l f9466a;

    /* renamed from: b  reason: collision with root package name */
    public final int f9467b;

    /* renamed from: c  reason: collision with root package name */
    public final long[] f9468c;

    /* renamed from: d  reason: collision with root package name */
    public final int[] f9469d;

    /* renamed from: e  reason: collision with root package name */
    public final int f9470e;

    /* renamed from: f  reason: collision with root package name */
    public final long[] f9471f;

    /* renamed from: g  reason: collision with root package name */
    public final int[] f9472g;

    /* renamed from: h  reason: collision with root package name */
    public final long f9473h;

    public o(l lVar, long[] jArr, int[] iArr, int i2, long[] jArr2, int[] iArr2, long j) {
        boolean z = true;
        e.a(iArr.length == jArr2.length);
        e.a(jArr.length == jArr2.length);
        e.a(iArr2.length != jArr2.length ? false : z);
        this.f9466a = lVar;
        this.f9468c = jArr;
        this.f9469d = iArr;
        this.f9470e = i2;
        this.f9471f = jArr2;
        this.f9472g = iArr2;
        this.f9473h = j;
        this.f9467b = jArr.length;
    }

    public int a(long j) {
        for (int b2 = i0.b(this.f9471f, j, true, false); b2 >= 0; b2--) {
            if ((this.f9472g[b2] & 1) != 0) {
                return b2;
            }
        }
        return -1;
    }

    public int b(long j) {
        for (int a2 = i0.a(this.f9471f, j, true, false); a2 < this.f9471f.length; a2++) {
            if ((this.f9472g[a2] & 1) != 0) {
                return a2;
            }
        }
        return -1;
    }
}
