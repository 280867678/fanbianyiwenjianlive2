package com.google.android.exoplayer2.upstream;

import java.util.Arrays;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: com.google.android.exoplayer2.upstream.s */
/* loaded from: classes.dex */
public final class C4656s implements AbstractC4584f {

    /* renamed from: a */
    private final boolean f17735a;

    /* renamed from: b */
    private final int f17736b;

    /* renamed from: c */
    private final byte[] f17737c;

    /* renamed from: d */
    private final C4581e[] f17738d;

    /* renamed from: e */
    private int f17739e;

    /* renamed from: f */
    private int f17740f;

    /* renamed from: g */
    private int f17741g;

    /* renamed from: h */
    private C4581e[] f17742h;

    public C4656s(boolean z, int i) {
        this(z, i, 0);
    }

    public C4656s(boolean z, int i, int i2) {
        C2469f.m18571a(i > 0);
        C2469f.m18571a(i2 >= 0);
        this.f17735a = z;
        this.f17736b = i;
        this.f17741g = i2;
        this.f17742h = new C4581e[i2 + 100];
        if (i2 > 0) {
            this.f17737c = new byte[i2 * i];
            for (int i3 = 0; i3 < i2; i3++) {
                this.f17742h[i3] = new C4581e(this.f17737c, i3 * i);
            }
        } else {
            this.f17737c = null;
        }
        this.f17738d = new C4581e[1];
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4584f
    /* renamed from: a */
    public synchronized void mo11917a(C4581e c4581e) {
        C4581e[] c4581eArr = this.f17738d;
        c4581eArr[0] = c4581e;
        mo11914d(c4581eArr);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4584f
    /* renamed from: b */
    public synchronized C4581e mo11916b() {
        C4581e c4581e;
        this.f17740f++;
        int i = this.f17741g;
        if (i > 0) {
            C4581e[] c4581eArr = this.f17742h;
            int i2 = i - 1;
            this.f17741g = i2;
            c4581e = (C4581e) C2469f.m18567e(c4581eArr[i2]);
            this.f17742h[this.f17741g] = null;
        } else {
            c4581e = new C4581e(new byte[this.f17736b], 0);
        }
        return c4581e;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4584f
    /* renamed from: c */
    public synchronized void mo11915c() {
        int i = 0;
        int max = Math.max(0, C2500p0.m18390k(this.f17739e, this.f17736b) - this.f17740f);
        int i2 = this.f17741g;
        if (max >= i2) {
            return;
        }
        if (this.f17737c != null) {
            int i3 = i2 - 1;
            while (i <= i3) {
                C4581e c4581e = (C4581e) C2469f.m18567e(this.f17742h[i]);
                if (c4581e.f17527a == this.f17737c) {
                    i++;
                } else {
                    C4581e c4581e2 = (C4581e) C2469f.m18567e(this.f17742h[i3]);
                    if (c4581e2.f17527a != this.f17737c) {
                        i3--;
                    } else {
                        C4581e[] c4581eArr = this.f17742h;
                        c4581eArr[i] = c4581e2;
                        c4581eArr[i3] = c4581e;
                        i3--;
                        i++;
                    }
                }
            }
            max = Math.max(max, i);
            if (max >= this.f17741g) {
                return;
            }
        }
        Arrays.fill(this.f17742h, max, this.f17741g, (Object) null);
        this.f17741g = max;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4584f
    /* renamed from: d */
    public synchronized void mo11914d(C4581e[] c4581eArr) {
        int i = this.f17741g;
        int length = c4581eArr.length + i;
        C4581e[] c4581eArr2 = this.f17742h;
        if (length >= c4581eArr2.length) {
            this.f17742h = (C4581e[]) Arrays.copyOf(c4581eArr2, Math.max(c4581eArr2.length * 2, i + c4581eArr.length));
        }
        for (C4581e c4581e : c4581eArr) {
            C4581e[] c4581eArr3 = this.f17742h;
            int i2 = this.f17741g;
            this.f17741g = i2 + 1;
            c4581eArr3[i2] = c4581e;
        }
        this.f17740f -= c4581eArr.length;
        notifyAll();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4584f
    /* renamed from: e */
    public int mo11913e() {
        return this.f17736b;
    }

    /* renamed from: f */
    public synchronized int m11912f() {
        return this.f17740f * this.f17736b;
    }

    /* renamed from: g */
    public synchronized void m11911g() {
        if (this.f17735a) {
            m11910h(0);
        }
    }

    /* renamed from: h */
    public synchronized void m11910h(int i) {
        boolean z = i < this.f17739e;
        this.f17739e = i;
        if (z) {
            mo11915c();
        }
    }
}
