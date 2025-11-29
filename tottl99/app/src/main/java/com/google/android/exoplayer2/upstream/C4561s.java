package com.google.android.exoplayer2.upstream;

import java.util.Arrays;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: com.google.android.exoplayer2.upstream.s */
/* loaded from: classes.dex */
public final class C4561s implements AbstractC4489f {

    /* renamed from: a */
    private final boolean f17549a;

    /* renamed from: b */
    private final int f17550b;

    /* renamed from: c */
    private final byte[] f17551c;

    /* renamed from: d */
    private final C4486e[] f17552d;

    /* renamed from: e */
    private int f17553e;

    /* renamed from: f */
    private int f17554f;

    /* renamed from: g */
    private int f17555g;

    /* renamed from: h */
    private C4486e[] f17556h;

    public C4561s(boolean z, int i) {
        this(z, i, 0);
    }

    public C4561s(boolean z, int i, int i2) {
        C2427f.m11762a(i > 0);
        C2427f.m11762a(i2 >= 0);
        this.f17549a = z;
        this.f17550b = i;
        this.f17555g = i2;
        this.f17556h = new C4486e[i2 + 100];
        if (i2 > 0) {
            this.f17551c = new byte[i2 * i];
            for (int i3 = 0; i3 < i2; i3++) {
                this.f17556h[i3] = new C4486e(this.f17551c, i3 * i);
            }
        } else {
            this.f17551c = null;
        }
        this.f17552d = new C4486e[1];
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4489f
    /* renamed from: a */
    public synchronized void mo15721a(C4486e c4486e) {
        C4486e[] c4486eArr = this.f17552d;
        c4486eArr[0] = c4486e;
        mo15724d(c4486eArr);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4489f
    /* renamed from: b */
    public synchronized C4486e mo15722b() {
        C4486e c4486e;
        this.f17554f++;
        int i = this.f17555g;
        if (i > 0) {
            C4486e[] c4486eArr = this.f17556h;
            int i2 = i - 1;
            this.f17555g = i2;
            c4486e = (C4486e) C2427f.m11766e(c4486eArr[i2]);
            this.f17556h[this.f17555g] = null;
        } else {
            c4486e = new C4486e(new byte[this.f17550b], 0);
        }
        return c4486e;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4489f
    /* renamed from: c */
    public synchronized void mo15723c() {
        int i = 0;
        int max = Math.max(0, C2458p0.m11966k(this.f17553e, this.f17550b) - this.f17554f);
        int i2 = this.f17555g;
        if (max >= i2) {
            return;
        }
        if (this.f17551c != null) {
            int i3 = i2 - 1;
            while (i <= i3) {
                C4486e c4486e = (C4486e) C2427f.m11766e(this.f17556h[i]);
                if (c4486e.f17341a == this.f17551c) {
                    i++;
                } else {
                    C4486e c4486e2 = (C4486e) C2427f.m11766e(this.f17556h[i3]);
                    if (c4486e2.f17341a != this.f17551c) {
                        i3--;
                    } else {
                        C4486e[] c4486eArr = this.f17556h;
                        c4486eArr[i] = c4486e2;
                        c4486eArr[i3] = c4486e;
                        i3--;
                        i++;
                    }
                }
            }
            max = Math.max(max, i);
            if (max >= this.f17555g) {
                return;
            }
        }
        Arrays.fill(this.f17556h, max, this.f17555g, (Object) null);
        this.f17555g = max;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4489f
    /* renamed from: d */
    public synchronized void mo15724d(C4486e[] c4486eArr) {
        int i = this.f17555g;
        int length = c4486eArr.length + i;
        C4486e[] c4486eArr2 = this.f17556h;
        if (length >= c4486eArr2.length) {
            this.f17556h = (C4486e[]) Arrays.copyOf(c4486eArr2, Math.max(c4486eArr2.length * 2, i + c4486eArr.length));
        }
        for (C4486e c4486e : c4486eArr) {
            C4486e[] c4486eArr3 = this.f17556h;
            int i2 = this.f17555g;
            this.f17555g = i2 + 1;
            c4486eArr3[i2] = c4486e;
        }
        this.f17554f -= c4486eArr.length;
        notifyAll();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4489f
    /* renamed from: e */
    public int mo15725e() {
        return this.f17550b;
    }

    /* renamed from: f */
    public synchronized int mo15877f() {
        return this.f17554f * this.f17550b;
    }

    /* renamed from: g */
    public synchronized void mo15878g() {
        if (this.f17549a) {
            mo15879h(0);
        }
    }

    /* renamed from: h */
    public synchronized void mo15879h(int i) {
        boolean z = i < this.f17553e;
        this.f17553e = i;
        if (z) {
            mo15723c();
        }
    }
}
