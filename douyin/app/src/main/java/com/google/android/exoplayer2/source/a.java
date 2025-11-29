package com.google.android.exoplayer2.source;

import android.util.Pair;
import com.google.android.exoplayer2.a0;

/* compiled from: AbstractConcatenatedTimeline.java */
/* loaded from: classes.dex */
abstract class a extends a0 {

    /* renamed from: b  reason: collision with root package name */
    private final int f5061b;

    /* renamed from: c  reason: collision with root package name */
    private final z f5062c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f5063d;

    public a(boolean z, z zVar) {
        this.f5063d = z;
        this.f5062c = zVar;
        this.f5061b = zVar.a();
    }

    protected abstract int a(int i);

    @Override // com.google.android.exoplayer2.a0
    public int a(int i, int i2, boolean z) {
        int i3 = 0;
        if (this.f5063d) {
            if (i2 == 1) {
                i2 = 2;
            }
            z = false;
        }
        int b2 = b(i);
        int e = e(b2);
        a0 f = f(b2);
        int i4 = i - e;
        if (i2 != 2) {
            i3 = i2;
        }
        int a2 = f.a(i4, i3, z);
        if (a2 != -1) {
            return e + a2;
        }
        int a3 = a(b2, z);
        while (a3 != -1 && f(a3).c()) {
            a3 = a(a3, z);
        }
        if (a3 != -1) {
            return e(a3) + f(a3).a(z);
        }
        if (i2 == 2) {
            return a(z);
        }
        return -1;
    }

    protected abstract int b(int i);

    @Override // com.google.android.exoplayer2.a0
    public int b(int i, int i2, boolean z) {
        int i3 = 0;
        if (this.f5063d) {
            if (i2 == 1) {
                i2 = 2;
            }
            z = false;
        }
        int b2 = b(i);
        int e = e(b2);
        a0 f = f(b2);
        int i4 = i - e;
        if (i2 != 2) {
            i3 = i2;
        }
        int b3 = f.b(i4, i3, z);
        if (b3 != -1) {
            return e + b3;
        }
        int b4 = b(b2, z);
        while (b4 != -1 && f(b4).c()) {
            b4 = b(b4, z);
        }
        if (b4 != -1) {
            return e(b4) + f(b4).b(z);
        }
        if (i2 == 2) {
            return b(z);
        }
        return -1;
    }

    protected abstract int b(Object obj);

    protected abstract Object c(int i);

    protected abstract int d(int i);

    protected abstract int e(int i);

    protected abstract a0 f(int i);

    @Override // com.google.android.exoplayer2.a0
    public int a(boolean z) {
        if (this.f5061b == 0) {
            return -1;
        }
        int i = 0;
        if (this.f5063d) {
            z = false;
        }
        if (z) {
            i = this.f5062c.b();
        }
        while (f(i).c()) {
            i = a(i, z);
            if (i == -1) {
                return -1;
            }
        }
        return e(i) + f(i).a(z);
    }

    @Override // com.google.android.exoplayer2.a0
    public int b(boolean z) {
        if (this.f5061b == 0) {
            return -1;
        }
        if (this.f5063d) {
            z = false;
        }
        int c2 = z ? this.f5062c.c() : this.f5061b - 1;
        while (f(c2).c()) {
            c2 = b(c2, z);
            if (c2 == -1) {
                return -1;
            }
        }
        return e(c2) + f(c2).b(z);
    }

    private int b(int i, boolean z) {
        if (z) {
            return this.f5062c.b(i);
        }
        if (i > 0) {
            return i - 1;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.a0
    public final a0.c a(int i, a0.c cVar, boolean z, long j) {
        int b2 = b(i);
        int e = e(b2);
        int d2 = d(b2);
        f(b2).a(i - e, cVar, z, j);
        cVar.f += d2;
        cVar.g += d2;
        return cVar;
    }

    @Override // com.google.android.exoplayer2.a0
    public final a0.b a(int i, a0.b bVar, boolean z) {
        int a2 = a(i);
        int e = e(a2);
        f(a2).a(i - d(a2), bVar, z);
        bVar.f4446c += e;
        if (z) {
            bVar.f4445b = Pair.create(c(a2), bVar.f4445b);
        }
        return bVar;
    }

    @Override // com.google.android.exoplayer2.a0
    public final int a(Object obj) {
        int a2;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        int b2 = b(obj2);
        if (b2 == -1 || (a2 = f(b2).a(obj3)) == -1) {
            return -1;
        }
        return d(b2) + a2;
    }

    private int a(int i, boolean z) {
        if (z) {
            return this.f5062c.c(i);
        }
        if (i < this.f5061b - 1) {
            return i + 1;
        }
        return -1;
    }
}
