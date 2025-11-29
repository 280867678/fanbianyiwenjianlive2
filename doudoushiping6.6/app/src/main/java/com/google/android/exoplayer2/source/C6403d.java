package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.C5954ad;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.C6300n;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.p194c.C6033e;
import com.google.android.exoplayer2.source.AbstractC6539r;
import com.google.android.exoplayer2.trackselection.AbstractC6687f;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6828n;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.source.d */
/* loaded from: classes4.dex */
public final class C6403d implements AbstractC6539r, AbstractC6539r.AbstractC6540a {

    /* renamed from: a */
    public final AbstractC6539r f20094a;

    /* renamed from: b */
    long f20095b;

    /* renamed from: c */
    long f20096c;

    /* renamed from: d */
    private AbstractC6539r.AbstractC6540a f20097d;

    /* renamed from: e */
    private C6404a[] f20098e = new C6404a[0];

    /* renamed from: f */
    private long f20099f;

    public C6403d(AbstractC6539r rVar, boolean z, long j, long j2) {
        this.f20094a = rVar;
        this.f20099f = z ? j : C6011c.f17743b;
        this.f20095b = j;
        this.f20096c = j2;
    }

    /* renamed from: a */
    public void m49513a(long j, long j2) {
        this.f20095b = j;
        this.f20096c = j2;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: a */
    public void mo48850a(AbstractC6539r.AbstractC6540a aVar, long j) {
        this.f20097d = aVar;
        this.f20094a.mo48850a(this, j);
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: w_ */
    public void mo48843w_() throws IOException {
        this.f20094a.mo48843w_();
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: b */
    public TrackGroupArray mo48847b() {
        return this.f20094a.mo48847b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0062, code lost:
        if (r2 > r4) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006e  */
    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long mo48848a(com.google.android.exoplayer2.trackselection.AbstractC6687f[] r13, boolean[] r14, com.google.android.exoplayer2.source.AbstractC6588x[] r15, boolean[] r16, long r17) {
        /*
            r12 = this;
            r0 = r12
            r1 = r15
            int r2 = r1.length
            com.google.android.exoplayer2.source.d$a[] r2 = new com.google.android.exoplayer2.source.C6403d.C6404a[r2]
            r0.f20098e = r2
            int r2 = r1.length
            com.google.android.exoplayer2.source.x[] r9 = new com.google.android.exoplayer2.source.AbstractC6588x[r2]
            r10 = 0
            r2 = 0
        Lc:
            int r3 = r1.length
            r11 = 0
            if (r2 >= r3) goto L25
            com.google.android.exoplayer2.source.d$a[] r3 = r0.f20098e
            r4 = r1[r2]
            com.google.android.exoplayer2.source.d$a r4 = (com.google.android.exoplayer2.source.C6403d.C6404a) r4
            r3[r2] = r4
            r4 = r3[r2]
            if (r4 == 0) goto L20
            r3 = r3[r2]
            com.google.android.exoplayer2.source.x r11 = r3.f20100a
        L20:
            r9[r2] = r11
            int r2 = r2 + 1
            goto Lc
        L25:
            com.google.android.exoplayer2.source.r r2 = r0.f20094a
            r3 = r13
            r4 = r14
            r5 = r9
            r6 = r16
            r7 = r17
            long r2 = r2.mo48848a(r3, r4, r5, r6, r7)
            boolean r4 = r12.m49509f()
            if (r4 == 0) goto L47
            long r4 = r0.f20095b
            int r6 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            if (r6 != 0) goto L47
            r6 = r13
            boolean r4 = m49512a(r4, r13)
            if (r4 == 0) goto L47
            r4 = r2
            goto L4c
        L47:
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L4c:
            r0.f20099f = r4
            int r4 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r4 == 0) goto L67
            long r4 = r0.f20095b
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 < 0) goto L65
            long r4 = r0.f20096c
            r6 = -9223372036854775808
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 == 0) goto L67
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 > 0) goto L65
            goto L67
        L65:
            r4 = 0
            goto L68
        L67:
            r4 = 1
        L68:
            com.google.android.exoplayer2.util.C6808a.m47822b(r4)
        L6b:
            int r4 = r1.length
            if (r10 >= r4) goto L99
            r4 = r9[r10]
            if (r4 != 0) goto L77
            com.google.android.exoplayer2.source.d$a[] r4 = r0.f20098e
            r4[r10] = r11
            goto L90
        L77:
            r4 = r1[r10]
            if (r4 == 0) goto L85
            com.google.android.exoplayer2.source.d$a[] r4 = r0.f20098e
            r4 = r4[r10]
            com.google.android.exoplayer2.source.x r4 = r4.f20100a
            r5 = r9[r10]
            if (r4 == r5) goto L90
        L85:
            com.google.android.exoplayer2.source.d$a[] r4 = r0.f20098e
            com.google.android.exoplayer2.source.d$a r5 = new com.google.android.exoplayer2.source.d$a
            r6 = r9[r10]
            r5.<init>(r6)
            r4[r10] = r5
        L90:
            com.google.android.exoplayer2.source.d$a[] r4 = r0.f20098e
            r4 = r4[r10]
            r1[r10] = r4
            int r10 = r10 + 1
            goto L6b
        L99:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.C6403d.mo48848a(com.google.android.exoplayer2.trackselection.f[], boolean[], com.google.android.exoplayer2.source.x[], boolean[], long):long");
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: a */
    public void mo48851a(long j, boolean z) {
        this.f20094a.mo48851a(j, z);
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r, com.google.android.exoplayer2.source.AbstractC6589y
    /* renamed from: a */
    public void mo48771a(long j) {
        this.f20094a.mo48771a(j);
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: c */
    public long mo48844c() {
        if (m49509f()) {
            long j = this.f20099f;
            this.f20099f = C6011c.f17743b;
            long c = mo48844c();
            return c != C6011c.f17743b ? c : j;
        }
        long c2 = this.f20094a.mo48844c();
        if (c2 == C6011c.f17743b) {
            return C6011c.f17743b;
        }
        boolean z = true;
        C6808a.m47822b(c2 >= this.f20095b);
        long j2 = this.f20096c;
        if (j2 != Long.MIN_VALUE && c2 > j2) {
            z = false;
        }
        C6808a.m47822b(z);
        return c2;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r, com.google.android.exoplayer2.source.AbstractC6589y
    /* renamed from: d */
    public long mo48769d() {
        long d = this.f20094a.mo48769d();
        if (d != Long.MIN_VALUE) {
            long j = this.f20096c;
            if (j == Long.MIN_VALUE || d < j) {
                return d;
            }
        }
        return Long.MIN_VALUE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
        if (r0 > r7) goto L17;
     */
    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long mo48846b(long r7) {
        /*
            r6 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r6.f20099f = r0
            com.google.android.exoplayer2.source.d$a[] r0 = r6.f20098e
            int r1 = r0.length
            r2 = 0
            r3 = 0
        Lc:
            if (r3 >= r1) goto L18
            r4 = r0[r3]
            if (r4 == 0) goto L15
            r4.m49508a()
        L15:
            int r3 = r3 + 1
            goto Lc
        L18:
            com.google.android.exoplayer2.source.r r0 = r6.f20094a
            long r0 = r0.mo48846b(r7)
            int r3 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r3 == 0) goto L34
            long r7 = r6.f20095b
            int r3 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r3 < 0) goto L35
            long r7 = r6.f20096c
            r3 = -9223372036854775808
            int r5 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r5 == 0) goto L34
            int r3 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r3 > 0) goto L35
        L34:
            r2 = 1
        L35:
            com.google.android.exoplayer2.util.C6808a.m47822b(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.C6403d.mo48846b(long):long");
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: a */
    public long mo48852a(long j, C5954ad adVar) {
        long j2 = this.f20095b;
        if (j == j2) {
            return j2;
        }
        return this.f20094a.mo48852a(j, m49511b(j, adVar));
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r, com.google.android.exoplayer2.source.AbstractC6589y
    /* renamed from: e */
    public long mo48768e() {
        long e = this.f20094a.mo48768e();
        if (e != Long.MIN_VALUE) {
            long j = this.f20096c;
            if (j == Long.MIN_VALUE || e < j) {
                return e;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r, com.google.android.exoplayer2.source.AbstractC6589y
    /* renamed from: c */
    public boolean mo48770c(long j) {
        return this.f20094a.mo48770c(j);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer2.source.AbstractC6539r.AbstractC6540a
    /* renamed from: a */
    public void mo48849a(AbstractC6539r rVar) {
        this.f20097d.mo48849a((AbstractC6539r) this);
    }

    /* renamed from: b */
    public void mo48767a(AbstractC6539r rVar) {
        this.f20097d.mo48767a((AbstractC6539r.AbstractC6540a) this);
    }

    /* renamed from: f */
    boolean m49509f() {
        return this.f20099f != C6011c.f17743b;
    }

    /* renamed from: b */
    private C5954ad m49511b(long j, C5954ad adVar) {
        long a = C6812ad.m47794a(adVar.f17267f, 0L, j - this.f20095b);
        long j2 = adVar.f17268g;
        long j3 = this.f20096c;
        long a2 = C6812ad.m47794a(j2, 0L, j3 == Long.MIN_VALUE ? Long.MAX_VALUE : j3 - j);
        return (a == adVar.f17267f && a2 == adVar.f17268g) ? adVar : new C5954ad(a, a2);
    }

    /* renamed from: a */
    private static boolean m49512a(long j, AbstractC6687f[] fVarArr) {
        if (j != 0) {
            for (AbstractC6687f fVar : fVarArr) {
                if (!(fVar == null || C6828n.m47656a(fVar.mo48324h().f17199h))) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: com.google.android.exoplayer2.source.d$a */
    /* loaded from: classes4.dex */
    private final class C6404a implements AbstractC6588x {

        /* renamed from: a */
        public final AbstractC6588x f20100a;

        /* renamed from: c */
        private boolean f20102c;

        public C6404a(AbstractC6588x xVar) {
            this.f20100a = xVar;
        }

        /* renamed from: a */
        public void m49508a() {
            this.f20102c = false;
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6588x
        /* renamed from: b */
        public boolean mo48773b() {
            return !C6403d.this.m49509f() && this.f20100a.mo48773b();
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6588x
        /* renamed from: c */
        public void mo48772c() throws IOException {
            this.f20100a.mo48772c();
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6588x
        /* renamed from: a */
        public int mo48775a(C6300n nVar, C6033e eVar, boolean z) {
            if (C6403d.this.m49509f()) {
                return -3;
            }
            if (this.f20102c) {
                eVar.m50775d_(4);
                return -4;
            }
            int a = this.f20100a.mo48775a(nVar, eVar, z);
            if (a == -5) {
                Format format = nVar.f19675a;
                if (!(format.f17215x == 0 && format.f17216y == 0)) {
                    int i = 0;
                    int i2 = C6403d.this.f20095b != 0 ? 0 : format.f17215x;
                    if (C6403d.this.f20096c == Long.MIN_VALUE) {
                        i = format.f17216y;
                    }
                    nVar.f19675a = format.m51144a(i2, i);
                }
                return -5;
            } else if (C6403d.this.f20096c == Long.MIN_VALUE || ((a != -4 || eVar.f17826f < C6403d.this.f20096c) && (a != -3 || C6403d.this.mo48769d() != Long.MIN_VALUE))) {
                return a;
            } else {
                eVar.mo48456a();
                eVar.m50775d_(4);
                this.f20102c = true;
                return -4;
            }
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6588x
        /* renamed from: a_ */
        public int mo48774a_(long j) {
            if (C6403d.this.m49509f()) {
                return -3;
            }
            return this.f20100a.mo48774a_(j);
        }
    }
}
