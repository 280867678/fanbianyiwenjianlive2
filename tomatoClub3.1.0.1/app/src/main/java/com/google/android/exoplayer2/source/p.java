package com.google.android.exoplayer2.source;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.c0;
import com.google.android.exoplayer2.util.a;

/* compiled from: SinglePeriodTimeline.java */
/* loaded from: classes.dex */
public final class p extends c0 {
    private static final Object k = new Object();
    private final long b;
    private final long c;
    private final long d;
    private final long e;
    private final long f;
    private final long g;
    private final boolean h;
    private final boolean i;
    @Nullable
    private final Object j;

    public p(long j, boolean z, boolean z2, @Nullable Object obj) {
        this(j, j, 0L, 0L, z, z2, obj);
    }

    @Override // com.google.android.exoplayer2.c0
    public int a() {
        return 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
        if (r1 > r7) goto L12;
     */
    @Override // com.google.android.exoplayer2.c0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public c0.c a(int i, c0.c cVar, boolean z, long j) {
        long j2;
        a.a(i, 0, 1);
        Object obj = z ? this.j : null;
        long j3 = this.g;
        if (this.i && j != 0) {
            long j4 = this.e;
            if (j4 != -9223372036854775807L) {
                j3 += j;
            }
            j2 = -9223372036854775807L;
            cVar.a(obj, this.b, this.c, this.h, this.i, j2, this.e, 0, 0, this.f);
            return cVar;
        }
        j2 = j3;
        cVar.a(obj, this.b, this.c, this.h, this.i, j2, this.e, 0, 0, this.f);
        return cVar;
    }

    @Override // com.google.android.exoplayer2.c0
    public int b() {
        return 1;
    }

    public p(long j, long j2, long j3, long j4, boolean z, boolean z2, @Nullable Object obj) {
        this(-9223372036854775807L, -9223372036854775807L, j, j2, j3, j4, z, z2, obj);
    }

    public p(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, @Nullable Object obj) {
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = j5;
        this.g = j6;
        this.h = z;
        this.i = z2;
        this.j = obj;
    }

    @Override // com.google.android.exoplayer2.c0
    public c0.b a(int i, c0.b bVar, boolean z) {
        a.a(i, 0, 1);
        bVar.a(null, z ? k : null, 0, this.d, -this.f);
        return bVar;
    }

    @Override // com.google.android.exoplayer2.c0
    public int a(Object obj) {
        return k.equals(obj) ? 0 : -1;
    }
}
