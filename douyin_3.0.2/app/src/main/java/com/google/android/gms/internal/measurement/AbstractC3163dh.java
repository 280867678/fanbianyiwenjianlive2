package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.dh */
/* loaded from: classes.dex */
public abstract class AbstractC3163dh {

    /* renamed from: a */
    int f20054a;

    /* renamed from: b */
    int f20055b;

    /* renamed from: c */
    C3168dm f20056c;

    /* renamed from: d */
    private int f20057d;

    /* renamed from: e */
    private boolean f20058e;

    /* renamed from: a */
    public static long m18088a(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static AbstractC3163dh m18087a(byte[] bArr, int i, int i2, boolean z) {
        C3165dj djVar = new C3165dj(bArr, 0, i2, false);
        try {
            djVar.mo18078c(i2);
            return djVar;
        } catch (zzfo e) {
            throw new IllegalArgumentException(e);
        }
    }

    /* renamed from: e */
    public static int m18086e(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    /* renamed from: a */
    public abstract int mo18083a() throws IOException;

    /* renamed from: a */
    public abstract void mo18082a(int i) throws zzfo;

    /* renamed from: b */
    public abstract double mo18081b() throws IOException;

    /* renamed from: b */
    public abstract boolean mo18080b(int i) throws IOException;

    /* renamed from: c */
    public abstract float mo18079c() throws IOException;

    /* renamed from: c */
    public abstract int mo18078c(int i) throws zzfo;

    /* renamed from: d */
    public abstract long mo18077d() throws IOException;

    /* renamed from: d */
    public abstract void mo18076d(int i);

    /* renamed from: e */
    public abstract long mo18075e() throws IOException;

    /* renamed from: f */
    public abstract int mo18074f() throws IOException;

    /* renamed from: g */
    public abstract long mo18072g() throws IOException;

    /* renamed from: h */
    public abstract int mo18071h() throws IOException;

    /* renamed from: i */
    public abstract boolean mo18070i() throws IOException;

    /* renamed from: j */
    public abstract String mo18069j() throws IOException;

    /* renamed from: k */
    public abstract String mo18068k() throws IOException;

    /* renamed from: l */
    public abstract zzdu mo18067l() throws IOException;

    /* renamed from: m */
    public abstract int mo18066m() throws IOException;

    /* renamed from: n */
    public abstract int mo18065n() throws IOException;

    /* renamed from: o */
    public abstract int mo18064o() throws IOException;

    /* renamed from: p */
    public abstract long mo18063p() throws IOException;

    /* renamed from: q */
    public abstract int mo18062q() throws IOException;

    /* renamed from: r */
    public abstract long mo18061r() throws IOException;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: s */
    public abstract long mo18060s() throws IOException;

    /* renamed from: t */
    public abstract boolean mo18059t() throws IOException;

    /* renamed from: u */
    public abstract int mo18058u();

    private AbstractC3163dh() {
        this.f20055b = 100;
        this.f20057d = Integer.MAX_VALUE;
        this.f20058e = false;
    }
}
