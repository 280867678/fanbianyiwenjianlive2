package com.google.android.exoplayer2.upstream;

import java.util.Arrays;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: com.google.android.exoplayer2.upstream.s */
/* loaded from: classes.dex */
public final class C4583s implements AbstractC4511f {

    /* renamed from: a */
    private final boolean f17562a;

    /* renamed from: b */
    private final int f17563b;

    /* renamed from: c */
    private final byte[] f17564c;

    /* renamed from: d */
    private final C4508e[] f17565d;

    /* renamed from: e */
    private int f17566e;

    /* renamed from: f */
    private int f17567f;

    /* renamed from: g */
    private int f17568g;

    /* renamed from: h */
    private C4508e[] f17569h;

    public C4583s(boolean z, int i) {
        this(z, i, 0);
    }

    public C4583s(boolean z, int i, int i2) {
        C2445f.m17564a(i > 0);
        C2445f.m17564a(i2 >= 0);
        this.f17562a = z;
        this.f17563b = i;
        this.f17568g = i2;
        this.f17569h = new C4508e[i2 + 100];
        if (i2 > 0) {
            this.f17564c = new byte[i2 * i];
            for (int i3 = 0; i3 < i2; i3++) {
                this.f17569h[i3] = new C4508e(this.f17564c, i3 * i);
            }
        } else {
            this.f17564c = null;
        }
        this.f17565d = new C4508e[1];
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4511f
    /* renamed from: a */
    public synchronized void mo11007a(C4508e c4508e) {
        C4508e[] c4508eArr = this.f17565d;
        c4508eArr[0] = c4508e;
        mo11004d(c4508eArr);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4511f
    /* renamed from: b */
    public synchronized C4508e mo11006b() {
        C4508e c4508e;
        this.f17567f++;
        int i = this.f17568g;
        if (i > 0) {
            C4508e[] c4508eArr = this.f17569h;
            int i2 = i - 1;
            this.f17568g = i2;
            c4508e = (C4508e) C2445f.m17560e(c4508eArr[i2]);
            this.f17569h[this.f17568g] = null;
        } else {
            c4508e = new C4508e(new byte[this.f17563b], 0);
        }
        return c4508e;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4511f
    /* renamed from: c */
    public synchronized void mo11005c() {
        int i = 0;
        int max = Math.max(0, C2476p0.m17383k(this.f17566e, this.f17563b) - this.f17567f);
        int i2 = this.f17568g;
        if (max >= i2) {
            return;
        }
        if (this.f17564c != null) {
            int i3 = i2 - 1;
            while (i <= i3) {
                C4508e c4508e = (C4508e) C2445f.m17560e(this.f17569h[i]);
                if (c4508e.f17354a == this.f17564c) {
                    i++;
                } else {
                    C4508e c4508e2 = (C4508e) C2445f.m17560e(this.f17569h[i3]);
                    if (c4508e2.f17354a != this.f17564c) {
                        i3--;
                    } else {
                        C4508e[] c4508eArr = this.f17569h;
                        c4508eArr[i] = c4508e2;
                        c4508eArr[i3] = c4508e;
                        i3--;
                        i++;
                    }
                }
            }
            max = Math.max(max, i);
            if (max >= this.f17568g) {
                return;
            }
        }
        Arrays.fill(this.f17569h, max, this.f17568g, (Object) null);
        this.f17568g = max;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4511f
    /* renamed from: d */
    public synchronized void mo11004d(C4508e[] c4508eArr) {
        int i = this.f17568g;
        int length = c4508eArr.length + i;
        C4508e[] c4508eArr2 = this.f17569h;
        if (length >= c4508eArr2.length) {
            this.f17569h = (C4508e[]) Arrays.copyOf(c4508eArr2, Math.max(c4508eArr2.length * 2, i + c4508eArr.length));
        }
        for (C4508e c4508e : c4508eArr) {
            C4508e[] c4508eArr3 = this.f17569h;
            int i2 = this.f17568g;
            this.f17568g = i2 + 1;
            c4508eArr3[i2] = c4508e;
        }
        this.f17567f -= c4508eArr.length;
        notifyAll();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4511f
    /* renamed from: e */
    public int mo11003e() {
        return this.f17563b;
    }

    /* renamed from: f */
    public synchronized int m11002f() {
        return this.f17567f * this.f17563b;
    }

    /* renamed from: g */
    public synchronized void m11001g() {
        if (this.f17562a) {
            m11000h(0);
        }
    }

    /* renamed from: h */
    public synchronized void m11000h(int i) {
        boolean z = i < this.f17566e;
        this.f17566e = i;
        if (z) {
            mo11005c();
        }
    }
}
