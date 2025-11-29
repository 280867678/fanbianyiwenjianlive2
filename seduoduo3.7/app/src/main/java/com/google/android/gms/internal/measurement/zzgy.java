package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public abstract class zzgy {

    /* renamed from: a */
    public int f20527a;

    /* renamed from: b */
    public int f20528b;

    /* renamed from: c */
    public int f20529c;

    /* renamed from: d */
    public zzhd f20530d;

    /* renamed from: e */
    public boolean f20531e;

    public zzgy() {
        this.f20528b = 100;
        this.f20529c = Integer.MAX_VALUE;
        this.f20531e = false;
    }

    /* renamed from: a */
    public static long m23763a(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    /* renamed from: a */
    public static zzgy m23762a(byte[] bArr, int i, int i2, boolean z) {
        zzha zzhaVar = new zzha(bArr, i2);
        try {
            zzhaVar.mo23748c(i2);
            return zzhaVar;
        } catch (zzig e) {
            throw new IllegalArgumentException(e);
        }
    }

    /* renamed from: e */
    public static int m23761e(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    /* renamed from: a */
    public abstract int mo23753a() throws IOException;

    /* renamed from: a */
    public abstract void mo23752a(int i) throws zzig;

    /* renamed from: b */
    public abstract double mo23751b() throws IOException;

    /* renamed from: b */
    public abstract boolean mo23750b(int i) throws IOException;

    /* renamed from: c */
    public abstract float mo23749c() throws IOException;

    /* renamed from: c */
    public abstract int mo23748c(int i) throws zzig;

    /* renamed from: d */
    public abstract long mo23747d() throws IOException;

    /* renamed from: d */
    public abstract void mo23746d(int i);

    /* renamed from: e */
    public abstract long mo23745e() throws IOException;

    /* renamed from: f */
    public abstract int mo23744f() throws IOException;

    /* renamed from: g */
    public abstract long mo23742g() throws IOException;

    /* renamed from: h */
    public abstract int mo23741h() throws IOException;

    /* renamed from: i */
    public abstract boolean mo23740i() throws IOException;

    /* renamed from: j */
    public abstract String mo23739j() throws IOException;

    /* renamed from: k */
    public abstract String mo23738k() throws IOException;

    /* renamed from: l */
    public abstract zzgm mo23737l() throws IOException;

    /* renamed from: m */
    public abstract int mo23736m() throws IOException;

    /* renamed from: n */
    public abstract int mo23735n() throws IOException;

    /* renamed from: o */
    public abstract int mo23734o() throws IOException;

    /* renamed from: p */
    public abstract long mo23733p() throws IOException;

    /* renamed from: q */
    public abstract int mo23732q() throws IOException;

    /* renamed from: r */
    public abstract long mo23731r() throws IOException;

    /* renamed from: s */
    public abstract boolean mo23730s() throws IOException;

    /* renamed from: t */
    public abstract int mo23729t();
}
