package com.fasterxml.jackson.core.util;

import com.alipay.sdk.app.OpenAuthTask;

/* renamed from: com.fasterxml.jackson.core.util.a */
/* loaded from: classes3.dex */
public class C4830a {

    /* renamed from: a */
    public static final int f14444a = 0;

    /* renamed from: b */
    public static final int f14445b = 1;

    /* renamed from: c */
    public static final int f14446c = 2;

    /* renamed from: d */
    public static final int f14447d = 3;

    /* renamed from: e */
    public static final int f14448e = 0;

    /* renamed from: f */
    public static final int f14449f = 1;

    /* renamed from: g */
    public static final int f14450g = 2;

    /* renamed from: h */
    public static final int f14451h = 3;

    /* renamed from: k */
    private static final int[] f14452k = {8000, 8000, 2000, 2000};

    /* renamed from: l */
    private static final int[] f14453l = {OpenAuthTask.f5402d, OpenAuthTask.f5402d, 200, 200};

    /* renamed from: i */
    protected final byte[][] f14454i;

    /* renamed from: j */
    protected final char[][] f14455j;

    public C4830a() {
        this(4, 4);
    }

    protected C4830a(int i, int i2) {
        this.f14454i = new byte[i];
        this.f14455j = new char[i2];
    }

    /* renamed from: a */
    public final byte[] m54034a(int i) {
        return m54033a(i, 0);
    }

    /* renamed from: a */
    public byte[] m54033a(int i, int i2) {
        int c = m54028c(i);
        if (i2 < c) {
            i2 = c;
        }
        byte[][] bArr = this.f14454i;
        byte[] bArr2 = bArr[i];
        if (bArr2 == null || bArr2.length < i2) {
            return m54026e(i2);
        }
        bArr[i] = null;
        return bArr2;
    }

    /* renamed from: a */
    public void m54032a(int i, byte[] bArr) {
        this.f14454i[i] = bArr;
    }

    /* renamed from: b */
    public final char[] m54030b(int i) {
        return m54029b(i, 0);
    }

    /* renamed from: b */
    public char[] m54029b(int i, int i2) {
        int d = m54027d(i);
        if (i2 < d) {
            i2 = d;
        }
        char[][] cArr = this.f14455j;
        char[] cArr2 = cArr[i];
        if (cArr2 == null || cArr2.length < i2) {
            return m54025f(i2);
        }
        cArr[i] = null;
        return cArr2;
    }

    /* renamed from: a */
    public void m54031a(int i, char[] cArr) {
        this.f14455j[i] = cArr;
    }

    /* renamed from: c */
    protected int m54028c(int i) {
        return f14452k[i];
    }

    /* renamed from: d */
    protected int m54027d(int i) {
        return f14453l[i];
    }

    /* renamed from: e */
    protected byte[] m54026e(int i) {
        return new byte[i];
    }

    /* renamed from: f */
    protected char[] m54025f(int i) {
        return new char[i];
    }
}
