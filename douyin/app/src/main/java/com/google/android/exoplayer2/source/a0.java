package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.a0;
import com.google.android.exoplayer2.util.a;

/* compiled from: SinglePeriodTimeline.java */
/* loaded from: classes.dex */
public final class a0 extends com.google.android.exoplayer2.a0 {
    private static final Object k = new Object();

    /* renamed from: b  reason: collision with root package name */
    private final long f5064b;

    /* renamed from: c  reason: collision with root package name */
    private final long f5065c;

    /* renamed from: d  reason: collision with root package name */
    private final long f5066d;
    private final long e;
    private final long f;
    private final long g;
    private final boolean h;
    private final boolean i;
    @Nullable
    private final Object j;

    public a0(long j, boolean z, boolean z2) {
        this(j, z, z2, null);
    }

    @Override // com.google.android.exoplayer2.a0
    public int a() {
        return 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
        if (r1 > r7) goto L_0x0027;
     */
    @Override // com.google.android.exoplayer2.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.android.exoplayer2.a0.c a(int r19, com.google.android.exoplayer2.a0.c r20, boolean r21, long r22) {
        /*
            r18 = this;
            r0 = r18
            r1 = 0
            r2 = 1
            r3 = r19
            com.google.android.exoplayer2.util.a.a(r3, r1, r2)
            if (r21 == 0) goto L_0x000e
            java.lang.Object r1 = r0.j
            goto L_0x000f
        L_0x000e:
            r1 = 0
        L_0x000f:
            r3 = r1
            long r1 = r0.g
            boolean r4 = r0.i
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r4 == 0) goto L_0x0030
            r7 = 0
            int r4 = (r22 > r7 ? 1 : (r22 == r7 ? 0 : -1))
            if (r4 == 0) goto L_0x0030
            long r7 = r0.e
            int r4 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r4 != 0) goto L_0x0029
        L_0x0027:
            r10 = r5
            goto L_0x0031
        L_0x0029:
            long r1 = r1 + r22
            int r4 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r4 <= 0) goto L_0x0030
            goto L_0x0027
        L_0x0030:
            r10 = r1
        L_0x0031:
            long r4 = r0.f5064b
            long r6 = r0.f5065c
            boolean r8 = r0.h
            boolean r9 = r0.i
            long r12 = r0.e
            r14 = 0
            r15 = 0
            long r1 = r0.f
            r16 = r1
            r2 = r20
            com.google.android.exoplayer2.a0$c r1 = r2.a(r3, r4, r6, r8, r9, r10, r12, r14, r15, r16)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.a0.a(int, com.google.android.exoplayer2.a0$c, boolean, long):com.google.android.exoplayer2.a0$c");
    }

    @Override // com.google.android.exoplayer2.a0
    public int b() {
        return 1;
    }

    public a0(long j, boolean z, boolean z2, @Nullable Object obj) {
        this(j, j, 0L, 0L, z, z2, obj);
    }

    public a0(long j, long j2, long j3, long j4, boolean z, boolean z2, @Nullable Object obj) {
        this(C.f4435b, C.f4435b, j, j2, j3, j4, z, z2, obj);
    }

    public a0(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, @Nullable Object obj) {
        this.f5064b = j;
        this.f5065c = j2;
        this.f5066d = j3;
        this.e = j4;
        this.f = j5;
        this.g = j6;
        this.h = z;
        this.i = z2;
        this.j = obj;
    }

    @Override // com.google.android.exoplayer2.a0
    public a0.b a(int i, a0.b bVar, boolean z) {
        a.a(i, 0, 1);
        return bVar.a(null, z ? k : null, 0, this.f5066d, -this.f);
    }

    @Override // com.google.android.exoplayer2.a0
    public int a(Object obj) {
        return k.equals(obj) ? 0 : -1;
    }
}
