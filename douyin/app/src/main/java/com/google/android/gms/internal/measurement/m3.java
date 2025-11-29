package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
public final class m3 implements c6 {

    /* renamed from: a  reason: collision with root package name */
    private final h3 f6269a;

    /* renamed from: b  reason: collision with root package name */
    private int f6270b;

    /* renamed from: c  reason: collision with root package name */
    private int f6271c;

    /* renamed from: d  reason: collision with root package name */
    private int f6272d = 0;

    private m3(h3 h3Var) {
        this.f6269a = (h3) f4.a(h3Var, "input");
        this.f6269a.f6228d = this;
    }

    public static m3 a(h3 h3Var) {
        m3 m3Var = h3Var.f6228d;
        return m3Var != null ? m3Var : new m3(h3Var);
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final <T> T b(b6<T> b6Var, q3 q3Var) throws IOException {
        a(3);
        return (T) d(b6Var, q3Var);
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final boolean c() throws IOException {
        int i;
        if (this.f6269a.t() || (i = this.f6270b) == this.f6271c) {
            return false;
        }
        return this.f6269a.b(i);
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final double d() throws IOException {
        a(1);
        return this.f6269a.b();
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final float e() throws IOException {
        a(5);
        return this.f6269a.c();
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final zzdu f() throws IOException {
        a(2);
        return this.f6269a.l();
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final void g(List<Double> list) throws IOException {
        int a2;
        int a3;
        if (list instanceof o3) {
            o3 o3Var = (o3) list;
            int i = this.f6270b & 7;
            if (i == 1) {
                do {
                    o3Var.a(this.f6269a.b());
                    if (!this.f6269a.t()) {
                        a3 = this.f6269a.a();
                    } else {
                        return;
                    }
                } while (a3 == this.f6270b);
                this.f6272d = a3;
            } else if (i == 2) {
                int m = this.f6269a.m();
                b(m);
                int u = this.f6269a.u() + m;
                do {
                    o3Var.a(this.f6269a.b());
                } while (this.f6269a.u() < u);
            } else {
                throw zzfo.f();
            }
        } else {
            int i2 = this.f6270b & 7;
            if (i2 == 1) {
                do {
                    list.add(Double.valueOf(this.f6269a.b()));
                    if (!this.f6269a.t()) {
                        a2 = this.f6269a.a();
                    } else {
                        return;
                    }
                } while (a2 == this.f6270b);
                this.f6272d = a2;
            } else if (i2 == 2) {
                int m2 = this.f6269a.m();
                b(m2);
                int u2 = this.f6269a.u() + m2;
                do {
                    list.add(Double.valueOf(this.f6269a.b()));
                } while (this.f6269a.u() < u2);
            } else {
                throw zzfo.f();
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final void h(List<String> list) throws IOException {
        a(list, false);
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final void i(List<Long> list) throws IOException {
        int a2;
        int a3;
        if (list instanceof a5) {
            a5 a5Var = (a5) list;
            int i = this.f6270b & 7;
            if (i == 0) {
                do {
                    a5Var.m(this.f6269a.r());
                    if (!this.f6269a.t()) {
                        a3 = this.f6269a.a();
                    } else {
                        return;
                    }
                } while (a3 == this.f6270b);
                this.f6272d = a3;
            } else if (i == 2) {
                int u = this.f6269a.u() + this.f6269a.m();
                do {
                    a5Var.m(this.f6269a.r());
                } while (this.f6269a.u() < u);
                d(u);
            } else {
                throw zzfo.f();
            }
        } else {
            int i2 = this.f6270b & 7;
            if (i2 == 0) {
                do {
                    list.add(Long.valueOf(this.f6269a.r()));
                    if (!this.f6269a.t()) {
                        a2 = this.f6269a.a();
                    } else {
                        return;
                    }
                } while (a2 == this.f6270b);
                this.f6272d = a2;
            } else if (i2 == 2) {
                int u2 = this.f6269a.u() + this.f6269a.m();
                do {
                    list.add(Long.valueOf(this.f6269a.r()));
                } while (this.f6269a.u() < u2);
                d(u2);
            } else {
                throw zzfo.f();
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final void j(List<Integer> list) throws IOException {
        int a2;
        int a3;
        if (list instanceof g4) {
            g4 g4Var = (g4) list;
            int i = this.f6270b & 7;
            if (i == 0) {
                do {
                    g4Var.a(this.f6269a.m());
                    if (!this.f6269a.t()) {
                        a3 = this.f6269a.a();
                    } else {
                        return;
                    }
                } while (a3 == this.f6270b);
                this.f6272d = a3;
            } else if (i == 2) {
                int u = this.f6269a.u() + this.f6269a.m();
                do {
                    g4Var.a(this.f6269a.m());
                } while (this.f6269a.u() < u);
                d(u);
            } else {
                throw zzfo.f();
            }
        } else {
            int i2 = this.f6270b & 7;
            if (i2 == 0) {
                do {
                    list.add(Integer.valueOf(this.f6269a.m()));
                    if (!this.f6269a.t()) {
                        a2 = this.f6269a.a();
                    } else {
                        return;
                    }
                } while (a2 == this.f6270b);
                this.f6272d = a2;
            } else if (i2 == 2) {
                int u2 = this.f6269a.u() + this.f6269a.m();
                do {
                    list.add(Integer.valueOf(this.f6269a.m()));
                } while (this.f6269a.u() < u2);
                d(u2);
            } else {
                throw zzfo.f();
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final void k(List<Long> list) throws IOException {
        int a2;
        int a3;
        if (list instanceof a5) {
            a5 a5Var = (a5) list;
            int i = this.f6270b & 7;
            if (i == 0) {
                do {
                    a5Var.m(this.f6269a.d());
                    if (!this.f6269a.t()) {
                        a3 = this.f6269a.a();
                    } else {
                        return;
                    }
                } while (a3 == this.f6270b);
                this.f6272d = a3;
            } else if (i == 2) {
                int u = this.f6269a.u() + this.f6269a.m();
                do {
                    a5Var.m(this.f6269a.d());
                } while (this.f6269a.u() < u);
                d(u);
            } else {
                throw zzfo.f();
            }
        } else {
            int i2 = this.f6270b & 7;
            if (i2 == 0) {
                do {
                    list.add(Long.valueOf(this.f6269a.d()));
                    if (!this.f6269a.t()) {
                        a2 = this.f6269a.a();
                    } else {
                        return;
                    }
                } while (a2 == this.f6270b);
                this.f6272d = a2;
            } else if (i2 == 2) {
                int u2 = this.f6269a.u() + this.f6269a.m();
                do {
                    list.add(Long.valueOf(this.f6269a.d()));
                } while (this.f6269a.u() < u2);
                d(u2);
            } else {
                throw zzfo.f();
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final String l() throws IOException {
        a(2);
        return this.f6269a.k();
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final int m() throws IOException {
        a(0);
        return this.f6269a.f();
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final long n() throws IOException {
        a(1);
        return this.f6269a.g();
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final long o() throws IOException {
        a(0);
        return this.f6269a.d();
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final long p() throws IOException {
        a(0);
        return this.f6269a.e();
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final void q(List<Long> list) throws IOException {
        int a2;
        int a3;
        if (list instanceof a5) {
            a5 a5Var = (a5) list;
            int i = this.f6270b & 7;
            if (i == 0) {
                do {
                    a5Var.m(this.f6269a.e());
                    if (!this.f6269a.t()) {
                        a3 = this.f6269a.a();
                    } else {
                        return;
                    }
                } while (a3 == this.f6270b);
                this.f6272d = a3;
            } else if (i == 2) {
                int u = this.f6269a.u() + this.f6269a.m();
                do {
                    a5Var.m(this.f6269a.e());
                } while (this.f6269a.u() < u);
                d(u);
            } else {
                throw zzfo.f();
            }
        } else {
            int i2 = this.f6270b & 7;
            if (i2 == 0) {
                do {
                    list.add(Long.valueOf(this.f6269a.e()));
                    if (!this.f6269a.t()) {
                        a2 = this.f6269a.a();
                    } else {
                        return;
                    }
                } while (a2 == this.f6270b);
                this.f6272d = a2;
            } else if (i2 == 2) {
                int u2 = this.f6269a.u() + this.f6269a.m();
                do {
                    list.add(Long.valueOf(this.f6269a.e()));
                } while (this.f6269a.u() < u2);
                d(u2);
            } else {
                throw zzfo.f();
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final int r() throws IOException {
        a(0);
        return this.f6269a.n();
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final int s() throws IOException {
        a(0);
        return this.f6269a.m();
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final int t() throws IOException {
        a(0);
        return this.f6269a.q();
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final long u() throws IOException {
        a(0);
        return this.f6269a.r();
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final String v() throws IOException {
        a(2);
        return this.f6269a.j();
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final int w() throws IOException {
        a(5);
        return this.f6269a.h();
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final boolean x() throws IOException {
        a(0);
        return this.f6269a.i();
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final int zza() throws IOException {
        int i = this.f6272d;
        if (i != 0) {
            this.f6270b = i;
            this.f6272d = 0;
        } else {
            this.f6270b = this.f6269a.a();
        }
        int i2 = this.f6270b;
        if (i2 == 0 || i2 == this.f6271c) {
            return Integer.MAX_VALUE;
        }
        return i2 >>> 3;
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final int zzb() {
        return this.f6270b;
    }

    private final void a(int i) throws IOException {
        if ((this.f6270b & 7) != i) {
            throw zzfo.f();
        }
    }

    private final <T> T c(b6<T> b6Var, q3 q3Var) throws IOException {
        h3 h3Var;
        int m = this.f6269a.m();
        h3 h3Var2 = this.f6269a;
        if (h3Var2.f6225a < h3Var2.f6226b) {
            int c2 = h3Var2.c(m);
            T zza = b6Var.zza();
            this.f6269a.f6225a++;
            b6Var.a(zza, this, q3Var);
            b6Var.c(zza);
            this.f6269a.a(0);
            h3Var.f6225a--;
            this.f6269a.d(c2);
            return zza;
        }
        throw new zzfo("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
    }

    private final <T> T d(b6<T> b6Var, q3 q3Var) throws IOException {
        int i = this.f6271c;
        this.f6271c = ((this.f6270b >>> 3) << 3) | 4;
        try {
            T zza = b6Var.zza();
            b6Var.a(zza, this, q3Var);
            b6Var.c(zza);
            if (this.f6270b == this.f6271c) {
                return zza;
            }
            throw zzfo.g();
        } finally {
            this.f6271c = i;
        }
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final long b() throws IOException {
        a(1);
        return this.f6269a.p();
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final void e(List<Long> list) throws IOException {
        int a2;
        int a3;
        if (list instanceof a5) {
            a5 a5Var = (a5) list;
            int i = this.f6270b & 7;
            if (i == 1) {
                do {
                    a5Var.m(this.f6269a.g());
                    if (!this.f6269a.t()) {
                        a3 = this.f6269a.a();
                    } else {
                        return;
                    }
                } while (a3 == this.f6270b);
                this.f6272d = a3;
            } else if (i == 2) {
                int m = this.f6269a.m();
                b(m);
                int u = this.f6269a.u() + m;
                do {
                    a5Var.m(this.f6269a.g());
                } while (this.f6269a.u() < u);
            } else {
                throw zzfo.f();
            }
        } else {
            int i2 = this.f6270b & 7;
            if (i2 == 1) {
                do {
                    list.add(Long.valueOf(this.f6269a.g()));
                    if (!this.f6269a.t()) {
                        a2 = this.f6269a.a();
                    } else {
                        return;
                    }
                } while (a2 == this.f6270b);
                this.f6272d = a2;
            } else if (i2 == 2) {
                int m2 = this.f6269a.m();
                b(m2);
                int u2 = this.f6269a.u() + m2;
                do {
                    list.add(Long.valueOf(this.f6269a.g()));
                } while (this.f6269a.u() < u2);
            } else {
                throw zzfo.f();
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final void f(List<String> list) throws IOException {
        a(list, true);
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final void l(List<zzdu> list) throws IOException {
        int a2;
        if ((this.f6270b & 7) == 2) {
            do {
                list.add(f());
                if (!this.f6269a.t()) {
                    a2 = this.f6269a.a();
                } else {
                    return;
                }
            } while (a2 == this.f6270b);
            this.f6272d = a2;
            return;
        }
        throw zzfo.f();
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final void m(List<Float> list) throws IOException {
        int a2;
        int a3;
        if (list instanceof c4) {
            c4 c4Var = (c4) list;
            int i = this.f6270b & 7;
            if (i == 2) {
                int m = this.f6269a.m();
                c(m);
                int u = this.f6269a.u() + m;
                do {
                    c4Var.a(this.f6269a.c());
                } while (this.f6269a.u() < u);
            } else if (i == 5) {
                do {
                    c4Var.a(this.f6269a.c());
                    if (!this.f6269a.t()) {
                        a3 = this.f6269a.a();
                    } else {
                        return;
                    }
                } while (a3 == this.f6270b);
                this.f6272d = a3;
            } else {
                throw zzfo.f();
            }
        } else {
            int i2 = this.f6270b & 7;
            if (i2 == 2) {
                int m2 = this.f6269a.m();
                c(m2);
                int u2 = this.f6269a.u() + m2;
                do {
                    list.add(Float.valueOf(this.f6269a.c()));
                } while (this.f6269a.u() < u2);
            } else if (i2 == 5) {
                do {
                    list.add(Float.valueOf(this.f6269a.c()));
                    if (!this.f6269a.t()) {
                        a2 = this.f6269a.a();
                    } else {
                        return;
                    }
                } while (a2 == this.f6270b);
                this.f6272d = a2;
            } else {
                throw zzfo.f();
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final void n(List<Integer> list) throws IOException {
        int a2;
        int a3;
        if (list instanceof g4) {
            g4 g4Var = (g4) list;
            int i = this.f6270b & 7;
            if (i == 2) {
                int m = this.f6269a.m();
                c(m);
                int u = this.f6269a.u() + m;
                do {
                    g4Var.a(this.f6269a.o());
                } while (this.f6269a.u() < u);
            } else if (i == 5) {
                do {
                    g4Var.a(this.f6269a.o());
                    if (!this.f6269a.t()) {
                        a3 = this.f6269a.a();
                    } else {
                        return;
                    }
                } while (a3 == this.f6270b);
                this.f6272d = a3;
            } else {
                throw zzfo.f();
            }
        } else {
            int i2 = this.f6270b & 7;
            if (i2 == 2) {
                int m2 = this.f6269a.m();
                c(m2);
                int u2 = this.f6269a.u() + m2;
                do {
                    list.add(Integer.valueOf(this.f6269a.o()));
                } while (this.f6269a.u() < u2);
            } else if (i2 == 5) {
                do {
                    list.add(Integer.valueOf(this.f6269a.o()));
                    if (!this.f6269a.t()) {
                        a2 = this.f6269a.a();
                    } else {
                        return;
                    }
                } while (a2 == this.f6270b);
                this.f6272d = a2;
            } else {
                throw zzfo.f();
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final void o(List<Integer> list) throws IOException {
        int a2;
        int a3;
        if (list instanceof g4) {
            g4 g4Var = (g4) list;
            int i = this.f6270b & 7;
            if (i == 0) {
                do {
                    g4Var.a(this.f6269a.f());
                    if (!this.f6269a.t()) {
                        a3 = this.f6269a.a();
                    } else {
                        return;
                    }
                } while (a3 == this.f6270b);
                this.f6272d = a3;
            } else if (i == 2) {
                int u = this.f6269a.u() + this.f6269a.m();
                do {
                    g4Var.a(this.f6269a.f());
                } while (this.f6269a.u() < u);
                d(u);
            } else {
                throw zzfo.f();
            }
        } else {
            int i2 = this.f6270b & 7;
            if (i2 == 0) {
                do {
                    list.add(Integer.valueOf(this.f6269a.f()));
                    if (!this.f6269a.t()) {
                        a2 = this.f6269a.a();
                    } else {
                        return;
                    }
                } while (a2 == this.f6270b);
                this.f6272d = a2;
            } else if (i2 == 2) {
                int u2 = this.f6269a.u() + this.f6269a.m();
                do {
                    list.add(Integer.valueOf(this.f6269a.f()));
                } while (this.f6269a.u() < u2);
                d(u2);
            } else {
                throw zzfo.f();
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final void p(List<Integer> list) throws IOException {
        int a2;
        int a3;
        if (list instanceof g4) {
            g4 g4Var = (g4) list;
            int i = this.f6270b & 7;
            if (i == 0) {
                do {
                    g4Var.a(this.f6269a.n());
                    if (!this.f6269a.t()) {
                        a3 = this.f6269a.a();
                    } else {
                        return;
                    }
                } while (a3 == this.f6270b);
                this.f6272d = a3;
            } else if (i == 2) {
                int u = this.f6269a.u() + this.f6269a.m();
                do {
                    g4Var.a(this.f6269a.n());
                } while (this.f6269a.u() < u);
                d(u);
            } else {
                throw zzfo.f();
            }
        } else {
            int i2 = this.f6270b & 7;
            if (i2 == 0) {
                do {
                    list.add(Integer.valueOf(this.f6269a.n()));
                    if (!this.f6269a.t()) {
                        a2 = this.f6269a.a();
                    } else {
                        return;
                    }
                } while (a2 == this.f6270b);
                this.f6272d = a2;
            } else if (i2 == 2) {
                int u2 = this.f6269a.u() + this.f6269a.m();
                do {
                    list.add(Integer.valueOf(this.f6269a.n()));
                } while (this.f6269a.u() < u2);
                d(u2);
            } else {
                throw zzfo.f();
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final <T> T a(b6<T> b6Var, q3 q3Var) throws IOException {
        a(2);
        return (T) c(b6Var, q3Var);
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final void b(List<Integer> list) throws IOException {
        int a2;
        int a3;
        if (list instanceof g4) {
            g4 g4Var = (g4) list;
            int i = this.f6270b & 7;
            if (i == 2) {
                int m = this.f6269a.m();
                c(m);
                int u = this.f6269a.u() + m;
                do {
                    g4Var.a(this.f6269a.h());
                } while (this.f6269a.u() < u);
            } else if (i == 5) {
                do {
                    g4Var.a(this.f6269a.h());
                    if (!this.f6269a.t()) {
                        a3 = this.f6269a.a();
                    } else {
                        return;
                    }
                } while (a3 == this.f6270b);
                this.f6272d = a3;
            } else {
                throw zzfo.f();
            }
        } else {
            int i2 = this.f6270b & 7;
            if (i2 == 2) {
                int m2 = this.f6269a.m();
                c(m2);
                int u2 = this.f6269a.u() + m2;
                do {
                    list.add(Integer.valueOf(this.f6269a.h()));
                } while (this.f6269a.u() < u2);
            } else if (i2 == 5) {
                do {
                    list.add(Integer.valueOf(this.f6269a.h()));
                    if (!this.f6269a.t()) {
                        a2 = this.f6269a.a();
                    } else {
                        return;
                    }
                } while (a2 == this.f6270b);
                this.f6272d = a2;
            } else {
                throw zzfo.f();
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final int a() throws IOException {
        a(5);
        return this.f6269a.o();
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final void a(List<Boolean> list) throws IOException {
        int a2;
        int a3;
        if (list instanceof t2) {
            t2 t2Var = (t2) list;
            int i = this.f6270b & 7;
            if (i == 0) {
                do {
                    t2Var.a(this.f6269a.i());
                    if (!this.f6269a.t()) {
                        a3 = this.f6269a.a();
                    } else {
                        return;
                    }
                } while (a3 == this.f6270b);
                this.f6272d = a3;
            } else if (i == 2) {
                int u = this.f6269a.u() + this.f6269a.m();
                do {
                    t2Var.a(this.f6269a.i());
                } while (this.f6269a.u() < u);
                d(u);
            } else {
                throw zzfo.f();
            }
        } else {
            int i2 = this.f6270b & 7;
            if (i2 == 0) {
                do {
                    list.add(Boolean.valueOf(this.f6269a.i()));
                    if (!this.f6269a.t()) {
                        a2 = this.f6269a.a();
                    } else {
                        return;
                    }
                } while (a2 == this.f6270b);
                this.f6272d = a2;
            } else if (i2 == 2) {
                int u2 = this.f6269a.u() + this.f6269a.m();
                do {
                    list.add(Boolean.valueOf(this.f6269a.i()));
                } while (this.f6269a.u() < u2);
                d(u2);
            } else {
                throw zzfo.f();
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final void d(List<Long> list) throws IOException {
        int a2;
        int a3;
        if (list instanceof a5) {
            a5 a5Var = (a5) list;
            int i = this.f6270b & 7;
            if (i == 1) {
                do {
                    a5Var.m(this.f6269a.p());
                    if (!this.f6269a.t()) {
                        a3 = this.f6269a.a();
                    } else {
                        return;
                    }
                } while (a3 == this.f6270b);
                this.f6272d = a3;
            } else if (i == 2) {
                int m = this.f6269a.m();
                b(m);
                int u = this.f6269a.u() + m;
                do {
                    a5Var.m(this.f6269a.p());
                } while (this.f6269a.u() < u);
            } else {
                throw zzfo.f();
            }
        } else {
            int i2 = this.f6270b & 7;
            if (i2 == 1) {
                do {
                    list.add(Long.valueOf(this.f6269a.p()));
                    if (!this.f6269a.t()) {
                        a2 = this.f6269a.a();
                    } else {
                        return;
                    }
                } while (a2 == this.f6270b);
                this.f6272d = a2;
            } else if (i2 == 2) {
                int m2 = this.f6269a.m();
                b(m2);
                int u2 = this.f6269a.u() + m2;
                do {
                    list.add(Long.valueOf(this.f6269a.p()));
                } while (this.f6269a.u() < u2);
            } else {
                throw zzfo.f();
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.c6
    public final void c(List<Integer> list) throws IOException {
        int a2;
        int a3;
        if (list instanceof g4) {
            g4 g4Var = (g4) list;
            int i = this.f6270b & 7;
            if (i == 0) {
                do {
                    g4Var.a(this.f6269a.q());
                    if (!this.f6269a.t()) {
                        a3 = this.f6269a.a();
                    } else {
                        return;
                    }
                } while (a3 == this.f6270b);
                this.f6272d = a3;
            } else if (i == 2) {
                int u = this.f6269a.u() + this.f6269a.m();
                do {
                    g4Var.a(this.f6269a.q());
                } while (this.f6269a.u() < u);
                d(u);
            } else {
                throw zzfo.f();
            }
        } else {
            int i2 = this.f6270b & 7;
            if (i2 == 0) {
                do {
                    list.add(Integer.valueOf(this.f6269a.q()));
                    if (!this.f6269a.t()) {
                        a2 = this.f6269a.a();
                    } else {
                        return;
                    }
                } while (a2 == this.f6270b);
                this.f6272d = a2;
            } else if (i2 == 2) {
                int u2 = this.f6269a.u() + this.f6269a.m();
                do {
                    list.add(Integer.valueOf(this.f6269a.q()));
                } while (this.f6269a.u() < u2);
                d(u2);
            } else {
                throw zzfo.f();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.c6
    public final <T> void b(List<T> list, b6<T> b6Var, q3 q3Var) throws IOException {
        int a2;
        int i = this.f6270b;
        if ((i & 7) == 2) {
            do {
                list.add(c(b6Var, q3Var));
                if (!this.f6269a.t() && this.f6272d == 0) {
                    a2 = this.f6269a.a();
                } else {
                    return;
                }
            } while (a2 == i);
            this.f6272d = a2;
            return;
        }
        throw zzfo.f();
    }

    private final void a(List<String> list, boolean z) throws IOException {
        int a2;
        int a3;
        if ((this.f6270b & 7) != 2) {
            throw zzfo.f();
        } else if (!(list instanceof s4) || z) {
            do {
                list.add(z ? l() : v());
                if (!this.f6269a.t()) {
                    a2 = this.f6269a.a();
                } else {
                    return;
                }
            } while (a2 == this.f6270b);
            this.f6272d = a2;
        } else {
            s4 s4Var = (s4) list;
            do {
                s4Var.a(f());
                if (!this.f6269a.t()) {
                    a3 = this.f6269a.a();
                } else {
                    return;
                }
            } while (a3 == this.f6270b);
            this.f6272d = a3;
        }
    }

    private static void b(int i) throws IOException {
        if ((i & 7) != 0) {
            throw zzfo.g();
        }
    }

    private final void d(int i) throws IOException {
        if (this.f6269a.u() != i) {
            throw zzfo.a();
        }
    }

    private static void c(int i) throws IOException {
        if ((i & 3) != 0) {
            throw zzfo.g();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.c6
    public final <T> void a(List<T> list, b6<T> b6Var, q3 q3Var) throws IOException {
        int a2;
        int i = this.f6270b;
        if ((i & 7) == 3) {
            do {
                list.add(d(b6Var, q3Var));
                if (!this.f6269a.t() && this.f6272d == 0) {
                    a2 = this.f6269a.a();
                } else {
                    return;
                }
            } while (a2 == i);
            this.f6272d = a2;
            return;
        }
        throw zzfo.f();
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x005b, code lost:
        r8.put(r2, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0063, code lost:
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.c6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final <K, V> void a(java.util.Map<K, V> r8, com.google.android.gms.internal.measurement.d5<K, V> r9, com.google.android.gms.internal.measurement.q3 r10) throws java.io.IOException {
        /*
            r7 = this;
            r0 = 2
            r7.a(r0)
            com.google.android.gms.internal.measurement.h3 r1 = r7.f6269a
            int r1 = r1.m()
            com.google.android.gms.internal.measurement.h3 r2 = r7.f6269a
            int r1 = r2.c(r1)
            K r2 = r9.f6190b
            V r3 = r9.f6192d
        L_0x0014:
            int r4 = r7.zza()     // Catch: all -> 0x0064
            r5 = 2147483647(0x7fffffff, float:NaN)
            if (r4 == r5) goto L_0x005b
            com.google.android.gms.internal.measurement.h3 r5 = r7.f6269a     // Catch: all -> 0x0064
            boolean r5 = r5.t()     // Catch: all -> 0x0064
            if (r5 != 0) goto L_0x005b
            r5 = 1
            java.lang.String r6 = "Unable to parse map entry."
            if (r4 == r5) goto L_0x0046
            if (r4 == r0) goto L_0x0039
            boolean r4 = r7.c()     // Catch: zzfn -> 0x004e, all -> 0x0064
            if (r4 == 0) goto L_0x0033
            goto L_0x0014
        L_0x0033:
            com.google.android.gms.internal.measurement.zzfo r4 = new com.google.android.gms.internal.measurement.zzfo     // Catch: zzfn -> 0x004e, all -> 0x0064
            r4.<init>(r6)     // Catch: zzfn -> 0x004e, all -> 0x0064
            throw r4     // Catch: zzfn -> 0x004e, all -> 0x0064
        L_0x0039:
            com.google.android.gms.internal.measurement.zzim r4 = r9.f6191c     // Catch: zzfn -> 0x004e, all -> 0x0064
            V r5 = r9.f6192d     // Catch: zzfn -> 0x004e, all -> 0x0064
            java.lang.Class r5 = r5.getClass()     // Catch: zzfn -> 0x004e, all -> 0x0064
            java.lang.Object r3 = r7.a(r4, r5, r10)     // Catch: zzfn -> 0x004e, all -> 0x0064
            goto L_0x0014
        L_0x0046:
            com.google.android.gms.internal.measurement.zzim r4 = r9.f6189a     // Catch: zzfn -> 0x004e, all -> 0x0064
            r5 = 0
            java.lang.Object r2 = r7.a(r4, r5, r5)     // Catch: zzfn -> 0x004e, all -> 0x0064
            goto L_0x0014
        L_0x004e:
            boolean r4 = r7.c()     // Catch: all -> 0x0064
            if (r4 == 0) goto L_0x0055
            goto L_0x0014
        L_0x0055:
            com.google.android.gms.internal.measurement.zzfo r8 = new com.google.android.gms.internal.measurement.zzfo     // Catch: all -> 0x0064
            r8.<init>(r6)     // Catch: all -> 0x0064
            throw r8     // Catch: all -> 0x0064
        L_0x005b:
            r8.put(r2, r3)     // Catch: all -> 0x0064
            com.google.android.gms.internal.measurement.h3 r8 = r7.f6269a
            r8.d(r1)
            return
        L_0x0064:
            r8 = move-exception
            com.google.android.gms.internal.measurement.h3 r9 = r7.f6269a
            r9.d(r1)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.m3.a(java.util.Map, com.google.android.gms.internal.measurement.d5, com.google.android.gms.internal.measurement.q3):void");
    }

    private final Object a(zzim zzimVar, Class<?> cls, q3 q3Var) throws IOException {
        switch (l3.f6257a[zzimVar.ordinal()]) {
            case 1:
                return Boolean.valueOf(x());
            case 2:
                return f();
            case 3:
                return Double.valueOf(d());
            case 4:
                return Integer.valueOf(r());
            case 5:
                return Integer.valueOf(w());
            case 6:
                return Long.valueOf(n());
            case 7:
                return Float.valueOf(e());
            case 8:
                return Integer.valueOf(m());
            case 9:
                return Long.valueOf(p());
            case 10:
                a(2);
                return c(w5.a().a((Class) cls), q3Var);
            case 11:
                return Integer.valueOf(a());
            case 12:
                return Long.valueOf(b());
            case 13:
                return Integer.valueOf(t());
            case 14:
                return Long.valueOf(u());
            case 15:
                return l();
            case 16:
                return Integer.valueOf(s());
            case 17:
                return Long.valueOf(o());
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }
}
