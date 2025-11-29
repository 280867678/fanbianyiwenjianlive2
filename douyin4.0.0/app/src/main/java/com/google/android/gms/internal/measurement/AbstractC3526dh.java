package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.dh */
/* loaded from: classes.dex */
public abstract class AbstractC3526dh {

    /* renamed from: a */
    int f22080a;

    /* renamed from: b */
    int f22081b;

    /* renamed from: c */
    C3531dm f22082c;

    /* renamed from: d */
    private int f22083d;

    /* renamed from: e */
    private boolean f22084e;

    /* renamed from: a */
    public static long m20673a(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static AbstractC3526dh m20672a(byte[] bArr, int i, int i2, boolean z) {
        C3528dj djVar = new C3528dj(bArr, 0, i2, false);
        try {
            djVar.mo20663c(i2);
            return djVar;
        } catch (zzfo e) {
            throw new IllegalArgumentException(e);
        }
    }

    /* renamed from: e */
    public static int m20671e(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    /* renamed from: a */
    public abstract int mo20668a() throws IOException;

    /* renamed from: a */
    public abstract void mo20667a(int i) throws zzfo;

    /* renamed from: b */
    public abstract double mo20666b() throws IOException;

    /* renamed from: b */
    public abstract boolean mo20665b(int i) throws IOException;

    /* renamed from: c */
    public abstract float mo20664c() throws IOException;

    /* renamed from: c */
    public abstract int mo20663c(int i) throws zzfo;

    /* renamed from: d */
    public abstract long mo20662d() throws IOException;

    /* renamed from: d */
    public abstract void mo20661d(int i);

    /* renamed from: e */
    public abstract long mo20660e() throws IOException;

    /* renamed from: f */
    public abstract int mo20659f() throws IOException;

    /* renamed from: g */
    public abstract long mo20657g() throws IOException;

    /* renamed from: h */
    public abstract int mo20656h() throws IOException;

    /* renamed from: i */
    public abstract boolean mo20655i() throws IOException;

    /* renamed from: j */
    public abstract String mo20654j() throws IOException;

    /* renamed from: k */
    public abstract String mo20653k() throws IOException;

    /* renamed from: l */
    public abstract zzdu mo20652l() throws IOException;

    /* renamed from: m */
    public abstract int mo20651m() throws IOException;

    /* renamed from: n */
    public abstract int mo20650n() throws IOException;

    /* renamed from: o */
    public abstract int mo20649o() throws IOException;

    /* renamed from: p */
    public abstract long mo20648p() throws IOException;

    /* renamed from: q */
    public abstract int mo20647q() throws IOException;

    /* renamed from: r */
    public abstract long mo20646r() throws IOException;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: s */
    public abstract long mo20645s() throws IOException;

    /* renamed from: t */
    public abstract boolean mo20644t() throws IOException;

    /* renamed from: u */
    public abstract int mo20643u();

    private AbstractC3526dh() {
        this.f22081b = 100;
        this.f22083d = Integer.MAX_VALUE;
        this.f22084e = false;
    }
}
