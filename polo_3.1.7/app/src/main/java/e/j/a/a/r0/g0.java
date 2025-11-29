package e.j.a.a.r0;

import android.support.annotation.Nullable;
import e.j.a.a.g0;
import e.j.a.a.w0.e;

/* compiled from: SinglePeriodTimeline.java */
/* loaded from: classes.dex */
public final class g0 extends e.j.a.a.g0 {
    public static final Object k = new Object();

    /* renamed from: b  reason: collision with root package name */
    public final long f9896b;

    /* renamed from: c  reason: collision with root package name */
    public final long f9897c;

    /* renamed from: d  reason: collision with root package name */
    public final long f9898d;

    /* renamed from: e  reason: collision with root package name */
    public final long f9899e;

    /* renamed from: f  reason: collision with root package name */
    public final long f9900f;

    /* renamed from: g  reason: collision with root package name */
    public final long f9901g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f9902h;

    /* renamed from: i  reason: collision with root package name */
    public final boolean f9903i;
    @Nullable
    public final Object j;

    public g0(long j, boolean z, boolean z2, @Nullable Object obj) {
        this(j, j, 0L, 0L, z, z2, obj);
    }

    @Override // e.j.a.a.g0
    public int a() {
        return 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
        if (r1 > r7) goto L_0x0027;
     */
    @Override // e.j.a.a.g0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public e.j.a.a.g0.c a(int r19, e.j.a.a.g0.c r20, boolean r21, long r22) {
        /*
            r18 = this;
            r0 = r18
            r1 = 0
            r2 = 1
            r3 = r19
            e.j.a.a.w0.e.a(r3, r1, r2)
            if (r21 == 0) goto L_0x000e
            java.lang.Object r1 = r0.j
            goto L_0x000f
        L_0x000e:
            r1 = 0
        L_0x000f:
            r3 = r1
            long r1 = r0.f9901g
            boolean r4 = r0.f9903i
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r4 == 0) goto L_0x0030
            r7 = 0
            int r4 = (r22 > r7 ? 1 : (r22 == r7 ? 0 : -1))
            if (r4 == 0) goto L_0x0030
            long r7 = r0.f9899e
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
            long r4 = r0.f9896b
            long r6 = r0.f9897c
            boolean r8 = r0.f9902h
            boolean r9 = r0.f9903i
            long r12 = r0.f9899e
            r14 = 0
            r15 = 0
            long r1 = r0.f9900f
            r16 = r1
            r2 = r20
            r2.a(r3, r4, r6, r8, r9, r10, r12, r14, r15, r16)
            return r20
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j.a.a.r0.g0.a(int, e.j.a.a.g0$c, boolean, long):e.j.a.a.g0$c");
    }

    @Override // e.j.a.a.g0
    public int b() {
        return 1;
    }

    public g0(long j, long j2, long j3, long j4, boolean z, boolean z2, @Nullable Object obj) {
        this(-9223372036854775807L, -9223372036854775807L, j, j2, j3, j4, z, z2, obj);
    }

    public g0(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, @Nullable Object obj) {
        this.f9896b = j;
        this.f9897c = j2;
        this.f9898d = j3;
        this.f9899e = j4;
        this.f9900f = j5;
        this.f9901g = j6;
        this.f9902h = z;
        this.f9903i = z2;
        this.j = obj;
    }

    @Override // e.j.a.a.g0
    public g0.b a(int i2, g0.b bVar, boolean z) {
        e.a(i2, 0, 1);
        bVar.a(null, z ? k : null, 0, this.f9898d, -this.f9900f);
        return bVar;
    }

    @Override // e.j.a.a.g0
    public int a(Object obj) {
        return k.equals(obj) ? 0 : -1;
    }

    @Override // e.j.a.a.g0
    public Object a(int i2) {
        e.a(i2, 0, 1);
        return k;
    }
}
