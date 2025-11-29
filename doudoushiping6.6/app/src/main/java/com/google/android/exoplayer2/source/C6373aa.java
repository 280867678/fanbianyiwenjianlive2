package com.google.android.exoplayer2.source;

import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.AbstractC5959af;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.util.C6808a;

/* renamed from: com.google.android.exoplayer2.source.aa */
/* loaded from: classes4.dex */
public final class C6373aa extends AbstractC5959af {

    /* renamed from: b */
    private static final Object f19986b = new Object();

    /* renamed from: c */
    private final long f19987c;

    /* renamed from: d */
    private final long f19988d;

    /* renamed from: e */
    private final long f19989e;

    /* renamed from: f */
    private final long f19990f;

    /* renamed from: g */
    private final long f19991g;

    /* renamed from: h */
    private final long f19992h;

    /* renamed from: i */
    private final boolean f19993i;

    /* renamed from: j */
    private final boolean f19994j;
    @AbstractC0209ag

    /* renamed from: k */
    private final Object f19995k;

    @Override // com.google.android.exoplayer2.AbstractC5959af
    /* renamed from: b */
    public int mo48984b() {
        return 1;
    }

    @Override // com.google.android.exoplayer2.AbstractC5959af
    /* renamed from: c */
    public int mo48981c() {
        return 1;
    }

    public C6373aa(long j, boolean z, boolean z2) {
        this(j, z, z2, null);
    }

    public C6373aa(long j, boolean z, boolean z2, @AbstractC0209ag Object obj) {
        this(j, j, 0L, 0L, z, z2, obj);
    }

    public C6373aa(long j, long j2, long j3, long j4, boolean z, boolean z2, @AbstractC0209ag Object obj) {
        this(C6011c.f17743b, C6011c.f17743b, j, j2, j3, j4, z, z2, obj);
    }

    public C6373aa(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, @AbstractC0209ag Object obj) {
        this.f19987c = j;
        this.f19988d = j2;
        this.f19989e = j3;
        this.f19990f = j4;
        this.f19991g = j5;
        this.f19992h = j6;
        this.f19993i = z;
        this.f19994j = z2;
        this.f19995k = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
        if (r1 > r7) goto L12;
     */
    @Override // com.google.android.exoplayer2.AbstractC5959af
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.android.exoplayer2.AbstractC5959af.C5962b mo48993a(int r19, com.google.android.exoplayer2.AbstractC5959af.C5962b r20, boolean r21, long r22) {
        /*
            r18 = this;
            r0 = r18
            r1 = 0
            r2 = 1
            r3 = r19
            com.google.android.exoplayer2.util.C6808a.m47829a(r3, r1, r2)
            if (r21 == 0) goto Le
            java.lang.Object r1 = r0.f19995k
            goto Lf
        Le:
            r1 = 0
        Lf:
            r3 = r1
            long r1 = r0.f19992h
            boolean r4 = r0.f19994j
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r4 == 0) goto L30
            r7 = 0
            int r4 = (r22 > r7 ? 1 : (r22 == r7 ? 0 : -1))
            if (r4 == 0) goto L30
            long r7 = r0.f19990f
            int r4 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r4 != 0) goto L29
        L27:
            r10 = r5
            goto L31
        L29:
            long r1 = r1 + r22
            int r4 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r4 <= 0) goto L30
            goto L27
        L30:
            r10 = r1
        L31:
            long r4 = r0.f19987c
            long r6 = r0.f19988d
            boolean r8 = r0.f19993i
            boolean r9 = r0.f19994j
            long r12 = r0.f19990f
            r14 = 0
            r15 = 0
            long r1 = r0.f19991g
            r16 = r1
            r2 = r20
            com.google.android.exoplayer2.af$b r1 = r2.m51005a(r3, r4, r6, r8, r9, r10, r12, r14, r15, r16)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.C6373aa.mo48993a(int, com.google.android.exoplayer2.af$b, boolean, long):com.google.android.exoplayer2.af$b");
    }

    @Override // com.google.android.exoplayer2.AbstractC5959af
    /* renamed from: a */
    public AbstractC5959af.C5961a mo48994a(int i, AbstractC5959af.C5961a aVar, boolean z) {
        C6808a.m47829a(i, 0, 1);
        return aVar.m51019a(null, z ? f19986b : null, 0, this.f19989e, -this.f19991g);
    }

    @Override // com.google.android.exoplayer2.AbstractC5959af
    /* renamed from: a */
    public int mo48992a(Object obj) {
        return f19986b.equals(obj) ? 0 : -1;
    }
}
