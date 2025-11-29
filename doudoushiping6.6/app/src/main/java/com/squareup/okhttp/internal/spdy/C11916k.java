package com.squareup.okhttp.internal.spdy;

import java.util.Arrays;

/* renamed from: com.squareup.okhttp.internal.spdy.k */
/* loaded from: classes5.dex */
public final class C11916k {

    /* renamed from: a */
    static final int f40494a = 65536;

    /* renamed from: b */
    static final int f40495b = 1;

    /* renamed from: c */
    static final int f40496c = 1;

    /* renamed from: d */
    static final int f40497d = 2;

    /* renamed from: e */
    static final int f40498e = 1;

    /* renamed from: f */
    static final int f40499f = 1;

    /* renamed from: g */
    static final int f40500g = 2;

    /* renamed from: h */
    static final int f40501h = 2;

    /* renamed from: i */
    static final int f40502i = 3;

    /* renamed from: j */
    static final int f40503j = 4;

    /* renamed from: k */
    static final int f40504k = 5;

    /* renamed from: l */
    static final int f40505l = 5;

    /* renamed from: m */
    static final int f40506m = 6;

    /* renamed from: n */
    static final int f40507n = 7;

    /* renamed from: o */
    static final int f40508o = 8;

    /* renamed from: p */
    static final int f40509p = 10;

    /* renamed from: q */
    static final int f40510q = 10;

    /* renamed from: r */
    static final int f40511r = 1;

    /* renamed from: s */
    private int f40512s;

    /* renamed from: t */
    private int f40513t;

    /* renamed from: u */
    private int f40514u;

    /* renamed from: v */
    private final int[] f40515v = new int[10];

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m32267a() {
        this.f40514u = 0;
        this.f40513t = 0;
        this.f40512s = 0;
        Arrays.fill(this.f40515v, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C11916k m32265a(int i, int i2, int i3) {
        if (i >= this.f40515v.length) {
            return this;
        }
        int i4 = 1 << i;
        this.f40512s |= i4;
        if ((i2 & 1) != 0) {
            this.f40513t |= i4;
        } else {
            this.f40513t &= i4 ^ (-1);
        }
        if ((i2 & 2) != 0) {
            this.f40514u |= i4;
        } else {
            this.f40514u &= i4 ^ (-1);
        }
        this.f40515v[i] = i3;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m32266a(int i) {
        return ((1 << i) & this.f40512s) != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m32261b(int i) {
        return this.f40515v[i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m32258c(int i) {
        int i2 = m32247m(i) ? 2 : 0;
        return m32248l(i) ? i2 | 1 : i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m32262b() {
        return Integer.bitCount(this.f40512s);
    }

    /* renamed from: d */
    int m32256d(int i) {
        return (this.f40512s & 2) != 0 ? this.f40515v[1] : i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m32259c() {
        if ((this.f40512s & 2) != 0) {
            return this.f40515v[1];
        }
        return -1;
    }

    /* renamed from: e */
    int m32255e(int i) {
        return (this.f40512s & 4) != 0 ? this.f40515v[2] : i;
    }

    /* renamed from: a */
    boolean m32263a(boolean z) {
        return ((this.f40512s & 4) != 0 ? this.f40515v[2] : z ? 1 : 0) == 1;
    }

    /* renamed from: f */
    int m32254f(int i) {
        return (this.f40512s & 8) != 0 ? this.f40515v[3] : i;
    }

    /* renamed from: g */
    int m32253g(int i) {
        return (this.f40512s & 16) != 0 ? this.f40515v[4] : i;
    }

    /* renamed from: h */
    int m32252h(int i) {
        return (this.f40512s & 32) != 0 ? this.f40515v[5] : i;
    }

    /* renamed from: b */
    boolean m32260b(boolean z) {
        return ((this.f40512s & 32) != 0 ? this.f40515v[5] : z ? 1 : 0) == 1;
    }

    /* renamed from: i */
    int m32251i(int i) {
        return (this.f40512s & 64) != 0 ? this.f40515v[6] : i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public int m32250j(int i) {
        return (this.f40512s & 128) != 0 ? this.f40515v[7] : i;
    }

    /* renamed from: k */
    int m32249k(int i) {
        return (this.f40512s & 256) != 0 ? this.f40515v[8] : i;
    }

    /* renamed from: d */
    boolean m32257d() {
        return (((this.f40512s & 1024) != 0 ? this.f40515v[10] : 0) & 1) != 0;
    }

    /* renamed from: l */
    boolean m32248l(int i) {
        return ((1 << i) & this.f40513t) != 0;
    }

    /* renamed from: m */
    boolean m32247m(int i) {
        return ((1 << i) & this.f40514u) != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m32264a(C11916k kVar) {
        for (int i = 0; i < 10; i++) {
            if (kVar.m32266a(i)) {
                m32265a(i, kVar.m32258c(i), kVar.m32261b(i));
            }
        }
    }
}
