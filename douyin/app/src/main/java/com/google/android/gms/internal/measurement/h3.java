package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
public abstract class h3 {

    /* renamed from: a  reason: collision with root package name */
    int f6225a;

    /* renamed from: b  reason: collision with root package name */
    int f6226b;

    /* renamed from: c  reason: collision with root package name */
    private int f6227c;

    /* renamed from: d  reason: collision with root package name */
    m3 f6228d;
    private boolean e;

    private h3() {
        this.f6226b = 100;
        this.f6227c = Integer.MAX_VALUE;
        this.e = false;
    }

    public static long a(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static h3 a(byte[] bArr, int i, int i2, boolean z) {
        j3 j3Var = new j3(bArr, 0, i2, false);
        try {
            j3Var.c(i2);
            return j3Var;
        } catch (zzfo e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static int e(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    public abstract int a() throws IOException;

    public abstract void a(int i) throws zzfo;

    public abstract double b() throws IOException;

    public abstract boolean b(int i) throws IOException;

    public abstract float c() throws IOException;

    public abstract int c(int i) throws zzfo;

    public abstract long d() throws IOException;

    public abstract void d(int i);

    public abstract long e() throws IOException;

    public abstract int f() throws IOException;

    public abstract long g() throws IOException;

    public abstract int h() throws IOException;

    public abstract boolean i() throws IOException;

    public abstract String j() throws IOException;

    public abstract String k() throws IOException;

    public abstract zzdu l() throws IOException;

    public abstract int m() throws IOException;

    public abstract int n() throws IOException;

    public abstract int o() throws IOException;

    public abstract long p() throws IOException;

    public abstract int q() throws IOException;

    public abstract long r() throws IOException;

    abstract long s() throws IOException;

    public abstract boolean t() throws IOException;

    public abstract int u();
}
