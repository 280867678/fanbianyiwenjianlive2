package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzhd implements zzjw {

    /* renamed from: a */
    public final zzgy f20544a;

    /* renamed from: b */
    public int f20545b;

    /* renamed from: c */
    public int f20546c;

    /* renamed from: d */
    public int f20547d = 0;

    public zzhd(zzgy zzgyVar) {
        zzhx.m23541a(zzgyVar, "input");
        this.f20544a = zzgyVar;
        this.f20544a.f20530d = this;
    }

    /* renamed from: a */
    public static zzhd m23721a(zzgy zzgyVar) {
        zzhd zzhdVar = zzgyVar.f20530d;
        return zzhdVar != null ? zzhdVar : new zzhd(zzgyVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzjw
    /* renamed from: b */
    public final int mo23385b() throws IOException {
        int i = this.f20547d;
        if (i != 0) {
            this.f20545b = i;
            this.f20547d = 0;
        } else {
            this.f20545b = this.f20544a.mo23753a();
        }
        int i2 = this.f20545b;
        if (i2 == 0 || i2 == this.f20546c) {
            return Integer.MAX_VALUE;
        }
        return i2 >>> 3;
    }

    /* renamed from: c */
    public final <T> T m23716c(zzjv<T> zzjvVar, zzhi zzhiVar) throws IOException {
        zzgy zzgyVar;
        int m = this.f20544a.mo23736m();
        zzgy zzgyVar2 = this.f20544a;
        if (zzgyVar2.f20527a < zzgyVar2.f20528b) {
            int c = zzgyVar2.mo23748c(m);
            T b = zzjvVar.mo23395b();
            this.f20544a.f20527a++;
            zzjvVar.mo23399a(b, this, zzhiVar);
            zzjvVar.mo23392c(b);
            this.f20544a.mo23752a(0);
            zzgyVar.f20527a--;
            this.f20544a.mo23746d(c);
            return b;
        }
        throw new zzig("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
    }

    /* renamed from: d */
    public final <T> T m23714d(zzjv<T> zzjvVar, zzhi zzhiVar) throws IOException {
        int i = this.f20546c;
        this.f20546c = ((this.f20545b >>> 3) << 3) | 4;
        try {
            T b = zzjvVar.mo23395b();
            zzjvVar.mo23399a(b, this, zzhiVar);
            zzjvVar.mo23392c(b);
            if (this.f20545b == this.f20546c) {
                return b;
            }
            throw zzig.m23519h();
        } finally {
            this.f20546c = i;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzjw
    /* renamed from: e */
    public final void mo23379e(List<String> list) throws IOException {
        m23719a(list, false);
    }

    @Override // com.google.android.gms.internal.measurement.zzjw
    /* renamed from: f */
    public final String mo23378f() throws IOException {
        m23722a(2);
        return this.f20544a.mo23738k();
    }

    @Override // com.google.android.gms.internal.measurement.zzjw
    /* renamed from: g */
    public final int mo23376g() throws IOException {
        m23722a(0);
        return this.f20544a.mo23735n();
    }

    @Override // com.google.android.gms.internal.measurement.zzjw
    /* renamed from: h */
    public final int mo23374h() throws IOException {
        m23722a(5);
        return this.f20544a.mo23734o();
    }

    @Override // com.google.android.gms.internal.measurement.zzjw
    /* renamed from: i */
    public final long mo23372i() throws IOException {
        m23722a(0);
        return this.f20544a.mo23731r();
    }

    @Override // com.google.android.gms.internal.measurement.zzjw
    /* renamed from: j */
    public final long mo23370j() throws IOException {
        m23722a(0);
        return this.f20544a.mo23747d();
    }

    @Override // com.google.android.gms.internal.measurement.zzjw
    /* renamed from: k */
    public final long mo23368k() throws IOException {
        m23722a(0);
        return this.f20544a.mo23745e();
    }

    @Override // com.google.android.gms.internal.measurement.zzjw
    /* renamed from: l */
    public final int mo23366l() {
        return this.f20545b;
    }

    @Override // com.google.android.gms.internal.measurement.zzjw
    /* renamed from: m */
    public final boolean mo23364m() throws IOException {
        int i;
        if (this.f20544a.mo23730s() || (i = this.f20545b) == this.f20546c) {
            return false;
        }
        return this.f20544a.mo23750b(i);
    }

    @Override // com.google.android.gms.internal.measurement.zzjw
    /* renamed from: n */
    public final double mo23362n() throws IOException {
        m23722a(1);
        return this.f20544a.mo23751b();
    }

    @Override // com.google.android.gms.internal.measurement.zzjw
    /* renamed from: o */
    public final float mo23360o() throws IOException {
        m23722a(5);
        return this.f20544a.mo23749c();
    }

    @Override // com.google.android.gms.internal.measurement.zzjw
    /* renamed from: p */
    public final int mo23358p() throws IOException {
        m23722a(0);
        return this.f20544a.mo23744f();
    }

    @Override // com.google.android.gms.internal.measurement.zzjw
    /* renamed from: q */
    public final long mo23356q() throws IOException {
        m23722a(1);
        return this.f20544a.mo23742g();
    }

    @Override // com.google.android.gms.internal.measurement.zzjw
    /* renamed from: r */
    public final int mo23354r() throws IOException {
        m23722a(5);
        return this.f20544a.mo23741h();
    }

    @Override // com.google.android.gms.internal.measurement.zzjw
    /* renamed from: s */
    public final boolean mo23353s() throws IOException {
        m23722a(0);
        return this.f20544a.mo23740i();
    }

    @Override // com.google.android.gms.internal.measurement.zzjw
    /* renamed from: t */
    public final long mo23352t() throws IOException {
        m23722a(1);
        return this.f20544a.mo23733p();
    }

    @Override // com.google.android.gms.internal.measurement.zzjw
    /* renamed from: u */
    public final zzgm mo23351u() throws IOException {
        m23722a(2);
        return this.f20544a.mo23737l();
    }

    @Override // com.google.android.gms.internal.measurement.zzjw
    /* renamed from: v */
    public final int mo23350v() throws IOException {
        m23722a(0);
        return this.f20544a.mo23736m();
    }

    @Override // com.google.android.gms.internal.measurement.zzjw
    /* renamed from: w */
    public final int mo23349w() throws IOException {
        m23722a(0);
        return this.f20544a.mo23732q();
    }

    @Override // com.google.android.gms.internal.measurement.zzjw
    /* renamed from: l */
    public final void mo23365l(List<Double> list) throws IOException {
        int a;
        int a2;
        if (list instanceof zzhg) {
            zzhg zzhgVar = (zzhg) list;
            int i = this.f20545b & 7;
            if (i == 1) {
                do {
                    zzhgVar.m23628a(this.f20544a.mo23751b());
                    if (!this.f20544a.mo23730s()) {
                        a2 = this.f20544a.mo23753a();
                    } else {
                        return;
                    }
                } while (a2 == this.f20545b);
                this.f20547d = a2;
            } else if (i == 2) {
                int m = this.f20544a.mo23736m();
                m23718b(m);
                int t = this.f20544a.mo23729t() + m;
                do {
                    zzhgVar.m23628a(this.f20544a.mo23751b());
                } while (this.f20544a.mo23729t() < t);
            } else {
                throw zzig.m23520g();
            }
        } else {
            int i2 = this.f20545b & 7;
            if (i2 == 1) {
                do {
                    list.add(Double.valueOf(this.f20544a.mo23751b()));
                    if (!this.f20544a.mo23730s()) {
                        a = this.f20544a.mo23753a();
                    } else {
                        return;
                    }
                } while (a == this.f20545b);
                this.f20547d = a;
            } else if (i2 == 2) {
                int m2 = this.f20544a.mo23736m();
                m23718b(m2);
                int t2 = this.f20544a.mo23729t() + m2;
                do {
                    list.add(Double.valueOf(this.f20544a.mo23751b()));
                } while (this.f20544a.mo23729t() < t2);
            } else {
                throw zzig.m23520g();
            }
        }
    }

    /* renamed from: a */
    public final void m23722a(int i) throws IOException {
        if ((this.f20545b & 7) != i) {
            throw zzig.m23520g();
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzjw
    /* renamed from: f */
    public final void mo23377f(List<Long> list) throws IOException {
        int a;
        int a2;
        if (list instanceof zziu) {
            zziu zziuVar = (zziu) list;
            int i = this.f20545b & 7;
            if (i == 0) {
                do {
                    zziuVar.m23499a(this.f20544a.mo23747d());
                    if (!this.f20544a.mo23730s()) {
                        a2 = this.f20544a.mo23753a();
                    } else {
                        return;
                    }
                } while (a2 == this.f20545b);
                this.f20547d = a2;
            } else if (i == 2) {
                int t = this.f20544a.mo23729t() + this.f20544a.mo23736m();
                do {
                    zziuVar.m23499a(this.f20544a.mo23747d());
                } while (this.f20544a.mo23729t() < t);
                m23715d(t);
            } else {
                throw zzig.m23520g();
            }
        } else {
            int i2 = this.f20545b & 7;
            if (i2 == 0) {
                do {
                    list.add(Long.valueOf(this.f20544a.mo23747d()));
                    if (!this.f20544a.mo23730s()) {
                        a = this.f20544a.mo23753a();
                    } else {
                        return;
                    }
                } while (a == this.f20545b);
                this.f20547d = a;
            } else if (i2 == 2) {
                int t2 = this.f20544a.mo23729t() + this.f20544a.mo23736m();
                do {
                    list.add(Long.valueOf(this.f20544a.mo23747d()));
                } while (this.f20544a.mo23729t() < t2);
                m23715d(t2);
            } else {
                throw zzig.m23520g();
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzjw
    /* renamed from: g */
    public final void mo23375g(List<Float> list) throws IOException {
        int a;
        int a2;
        if (list instanceof zzhu) {
            zzhu zzhuVar = (zzhu) list;
            int i = this.f20545b & 7;
            if (i == 2) {
                int m = this.f20544a.mo23736m();
                m23717c(m);
                int t = this.f20544a.mo23729t() + m;
                do {
                    zzhuVar.m23586a(this.f20544a.mo23749c());
                } while (this.f20544a.mo23729t() < t);
            } else if (i == 5) {
                do {
                    zzhuVar.m23586a(this.f20544a.mo23749c());
                    if (!this.f20544a.mo23730s()) {
                        a2 = this.f20544a.mo23753a();
                    } else {
                        return;
                    }
                } while (a2 == this.f20545b);
                this.f20547d = a2;
            } else {
                throw zzig.m23520g();
            }
        } else {
            int i2 = this.f20545b & 7;
            if (i2 == 2) {
                int m2 = this.f20544a.mo23736m();
                m23717c(m2);
                int t2 = this.f20544a.mo23729t() + m2;
                do {
                    list.add(Float.valueOf(this.f20544a.mo23749c()));
                } while (this.f20544a.mo23729t() < t2);
            } else if (i2 == 5) {
                do {
                    list.add(Float.valueOf(this.f20544a.mo23749c()));
                    if (!this.f20544a.mo23730s()) {
                        a = this.f20544a.mo23753a();
                    } else {
                        return;
                    }
                } while (a == this.f20545b);
                this.f20547d = a;
            } else {
                throw zzig.m23520g();
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzjw
    /* renamed from: h */
    public final void mo23373h(List<Integer> list) throws IOException {
        int a;
        int a2;
        if (list instanceof zzhy) {
            zzhy zzhyVar = (zzhy) list;
            int i = this.f20545b & 7;
            if (i == 0) {
                do {
                    zzhyVar.m23535d(this.f20544a.mo23744f());
                    if (!this.f20544a.mo23730s()) {
                        a2 = this.f20544a.mo23753a();
                    } else {
                        return;
                    }
                } while (a2 == this.f20545b);
                this.f20547d = a2;
            } else if (i == 2) {
                int t = this.f20544a.mo23729t() + this.f20544a.mo23736m();
                do {
                    zzhyVar.m23535d(this.f20544a.mo23744f());
                } while (this.f20544a.mo23729t() < t);
                m23715d(t);
            } else {
                throw zzig.m23520g();
            }
        } else {
            int i2 = this.f20545b & 7;
            if (i2 == 0) {
                do {
                    list.add(Integer.valueOf(this.f20544a.mo23744f()));
                    if (!this.f20544a.mo23730s()) {
                        a = this.f20544a.mo23753a();
                    } else {
                        return;
                    }
                } while (a == this.f20545b);
                this.f20547d = a;
            } else if (i2 == 2) {
                int t2 = this.f20544a.mo23729t() + this.f20544a.mo23736m();
                do {
                    list.add(Integer.valueOf(this.f20544a.mo23744f()));
                } while (this.f20544a.mo23729t() < t2);
                m23715d(t2);
            } else {
                throw zzig.m23520g();
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzjw
    /* renamed from: i */
    public final void mo23371i(List<Long> list) throws IOException {
        int a;
        int a2;
        if (list instanceof zziu) {
            zziu zziuVar = (zziu) list;
            int i = this.f20545b & 7;
            if (i == 0) {
                do {
                    zziuVar.m23499a(this.f20544a.mo23745e());
                    if (!this.f20544a.mo23730s()) {
                        a2 = this.f20544a.mo23753a();
                    } else {
                        return;
                    }
                } while (a2 == this.f20545b);
                this.f20547d = a2;
            } else if (i == 2) {
                int t = this.f20544a.mo23729t() + this.f20544a.mo23736m();
                do {
                    zziuVar.m23499a(this.f20544a.mo23745e());
                } while (this.f20544a.mo23729t() < t);
                m23715d(t);
            } else {
                throw zzig.m23520g();
            }
        } else {
            int i2 = this.f20545b & 7;
            if (i2 == 0) {
                do {
                    list.add(Long.valueOf(this.f20544a.mo23745e()));
                    if (!this.f20544a.mo23730s()) {
                        a = this.f20544a.mo23753a();
                    } else {
                        return;
                    }
                } while (a == this.f20545b);
                this.f20547d = a;
            } else if (i2 == 2) {
                int t2 = this.f20544a.mo23729t() + this.f20544a.mo23736m();
                do {
                    list.add(Long.valueOf(this.f20544a.mo23745e()));
                } while (this.f20544a.mo23729t() < t2);
                m23715d(t2);
            } else {
                throw zzig.m23520g();
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzjw
    /* renamed from: j */
    public final void mo23369j(List<Integer> list) throws IOException {
        int a;
        int a2;
        if (list instanceof zzhy) {
            zzhy zzhyVar = (zzhy) list;
            int i = this.f20545b & 7;
            if (i == 0) {
                do {
                    zzhyVar.m23535d(this.f20544a.mo23732q());
                    if (!this.f20544a.mo23730s()) {
                        a2 = this.f20544a.mo23753a();
                    } else {
                        return;
                    }
                } while (a2 == this.f20545b);
                this.f20547d = a2;
            } else if (i == 2) {
                int t = this.f20544a.mo23729t() + this.f20544a.mo23736m();
                do {
                    zzhyVar.m23535d(this.f20544a.mo23732q());
                } while (this.f20544a.mo23729t() < t);
                m23715d(t);
            } else {
                throw zzig.m23520g();
            }
        } else {
            int i2 = this.f20545b & 7;
            if (i2 == 0) {
                do {
                    list.add(Integer.valueOf(this.f20544a.mo23732q()));
                    if (!this.f20544a.mo23730s()) {
                        a = this.f20544a.mo23753a();
                    } else {
                        return;
                    }
                } while (a == this.f20545b);
                this.f20547d = a;
            } else if (i2 == 2) {
                int t2 = this.f20544a.mo23729t() + this.f20544a.mo23736m();
                do {
                    list.add(Integer.valueOf(this.f20544a.mo23732q()));
                } while (this.f20544a.mo23729t() < t2);
                m23715d(t2);
            } else {
                throw zzig.m23520g();
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzjw
    /* renamed from: k */
    public final void mo23367k(List<Long> list) throws IOException {
        int a;
        int a2;
        if (list instanceof zziu) {
            zziu zziuVar = (zziu) list;
            int i = this.f20545b & 7;
            if (i == 1) {
                do {
                    zziuVar.m23499a(this.f20544a.mo23733p());
                    if (!this.f20544a.mo23730s()) {
                        a2 = this.f20544a.mo23753a();
                    } else {
                        return;
                    }
                } while (a2 == this.f20545b);
                this.f20547d = a2;
            } else if (i == 2) {
                int m = this.f20544a.mo23736m();
                m23718b(m);
                int t = this.f20544a.mo23729t() + m;
                do {
                    zziuVar.m23499a(this.f20544a.mo23733p());
                } while (this.f20544a.mo23729t() < t);
            } else {
                throw zzig.m23520g();
            }
        } else {
            int i2 = this.f20545b & 7;
            if (i2 == 1) {
                do {
                    list.add(Long.valueOf(this.f20544a.mo23733p()));
                    if (!this.f20544a.mo23730s()) {
                        a = this.f20544a.mo23753a();
                    } else {
                        return;
                    }
                } while (a == this.f20545b);
                this.f20547d = a;
            } else if (i2 == 2) {
                int m2 = this.f20544a.mo23736m();
                m23718b(m2);
                int t2 = this.f20544a.mo23729t() + m2;
                do {
                    list.add(Long.valueOf(this.f20544a.mo23733p()));
                } while (this.f20544a.mo23729t() < t2);
            } else {
                throw zzig.m23520g();
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzjw
    /* renamed from: m */
    public final void mo23363m(List<Long> list) throws IOException {
        int a;
        int a2;
        if (list instanceof zziu) {
            zziu zziuVar = (zziu) list;
            int i = this.f20545b & 7;
            if (i == 0) {
                do {
                    zziuVar.m23499a(this.f20544a.mo23731r());
                    if (!this.f20544a.mo23730s()) {
                        a2 = this.f20544a.mo23753a();
                    } else {
                        return;
                    }
                } while (a2 == this.f20545b);
                this.f20547d = a2;
            } else if (i == 2) {
                int t = this.f20544a.mo23729t() + this.f20544a.mo23736m();
                do {
                    zziuVar.m23499a(this.f20544a.mo23731r());
                } while (this.f20544a.mo23729t() < t);
                m23715d(t);
            } else {
                throw zzig.m23520g();
            }
        } else {
            int i2 = this.f20545b & 7;
            if (i2 == 0) {
                do {
                    list.add(Long.valueOf(this.f20544a.mo23731r()));
                    if (!this.f20544a.mo23730s()) {
                        a = this.f20544a.mo23753a();
                    } else {
                        return;
                    }
                } while (a == this.f20545b);
                this.f20547d = a;
            } else if (i2 == 2) {
                int t2 = this.f20544a.mo23729t() + this.f20544a.mo23736m();
                do {
                    list.add(Long.valueOf(this.f20544a.mo23731r()));
                } while (this.f20544a.mo23729t() < t2);
                m23715d(t2);
            } else {
                throw zzig.m23520g();
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzjw
    /* renamed from: n */
    public final void mo23361n(List<Integer> list) throws IOException {
        int a;
        int a2;
        if (list instanceof zzhy) {
            zzhy zzhyVar = (zzhy) list;
            int i = this.f20545b & 7;
            if (i == 0) {
                do {
                    zzhyVar.m23535d(this.f20544a.mo23736m());
                    if (!this.f20544a.mo23730s()) {
                        a2 = this.f20544a.mo23753a();
                    } else {
                        return;
                    }
                } while (a2 == this.f20545b);
                this.f20547d = a2;
            } else if (i == 2) {
                int t = this.f20544a.mo23729t() + this.f20544a.mo23736m();
                do {
                    zzhyVar.m23535d(this.f20544a.mo23736m());
                } while (this.f20544a.mo23729t() < t);
                m23715d(t);
            } else {
                throw zzig.m23520g();
            }
        } else {
            int i2 = this.f20545b & 7;
            if (i2 == 0) {
                do {
                    list.add(Integer.valueOf(this.f20544a.mo23736m()));
                    if (!this.f20544a.mo23730s()) {
                        a = this.f20544a.mo23753a();
                    } else {
                        return;
                    }
                } while (a == this.f20545b);
                this.f20547d = a;
            } else if (i2 == 2) {
                int t2 = this.f20544a.mo23729t() + this.f20544a.mo23736m();
                do {
                    list.add(Integer.valueOf(this.f20544a.mo23736m()));
                } while (this.f20544a.mo23729t() < t2);
                m23715d(t2);
            } else {
                throw zzig.m23520g();
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzjw
    /* renamed from: o */
    public final void mo23359o(List<zzgm> list) throws IOException {
        int a;
        if ((this.f20545b & 7) == 2) {
            do {
                list.add(mo23351u());
                if (!this.f20544a.mo23730s()) {
                    a = this.f20544a.mo23753a();
                } else {
                    return;
                }
            } while (a == this.f20545b);
            this.f20547d = a;
            return;
        }
        throw zzig.m23520g();
    }

    @Override // com.google.android.gms.internal.measurement.zzjw
    /* renamed from: p */
    public final void mo23357p(List<Integer> list) throws IOException {
        int a;
        int a2;
        if (list instanceof zzhy) {
            zzhy zzhyVar = (zzhy) list;
            int i = this.f20545b & 7;
            if (i == 2) {
                int m = this.f20544a.mo23736m();
                m23717c(m);
                int t = this.f20544a.mo23729t() + m;
                do {
                    zzhyVar.m23535d(this.f20544a.mo23734o());
                } while (this.f20544a.mo23729t() < t);
            } else if (i == 5) {
                do {
                    zzhyVar.m23535d(this.f20544a.mo23734o());
                    if (!this.f20544a.mo23730s()) {
                        a2 = this.f20544a.mo23753a();
                    } else {
                        return;
                    }
                } while (a2 == this.f20545b);
                this.f20547d = a2;
            } else {
                throw zzig.m23520g();
            }
        } else {
            int i2 = this.f20545b & 7;
            if (i2 == 2) {
                int m2 = this.f20544a.mo23736m();
                m23717c(m2);
                int t2 = this.f20544a.mo23729t() + m2;
                do {
                    list.add(Integer.valueOf(this.f20544a.mo23734o()));
                } while (this.f20544a.mo23729t() < t2);
            } else if (i2 == 5) {
                do {
                    list.add(Integer.valueOf(this.f20544a.mo23734o()));
                    if (!this.f20544a.mo23730s()) {
                        a = this.f20544a.mo23753a();
                    } else {
                        return;
                    }
                } while (a == this.f20545b);
                this.f20547d = a;
            } else {
                throw zzig.m23520g();
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzjw
    /* renamed from: q */
    public final void mo23355q(List<Integer> list) throws IOException {
        int a;
        int a2;
        if (list instanceof zzhy) {
            zzhy zzhyVar = (zzhy) list;
            int i = this.f20545b & 7;
            if (i == 0) {
                do {
                    zzhyVar.m23535d(this.f20544a.mo23735n());
                    if (!this.f20544a.mo23730s()) {
                        a2 = this.f20544a.mo23753a();
                    } else {
                        return;
                    }
                } while (a2 == this.f20545b);
                this.f20547d = a2;
            } else if (i == 2) {
                int t = this.f20544a.mo23729t() + this.f20544a.mo23736m();
                do {
                    zzhyVar.m23535d(this.f20544a.mo23735n());
                } while (this.f20544a.mo23729t() < t);
                m23715d(t);
            } else {
                throw zzig.m23520g();
            }
        } else {
            int i2 = this.f20545b & 7;
            if (i2 == 0) {
                do {
                    list.add(Integer.valueOf(this.f20544a.mo23735n()));
                    if (!this.f20544a.mo23730s()) {
                        a = this.f20544a.mo23753a();
                    } else {
                        return;
                    }
                } while (a == this.f20545b);
                this.f20547d = a;
            } else if (i2 == 2) {
                int t2 = this.f20544a.mo23729t() + this.f20544a.mo23736m();
                do {
                    list.add(Integer.valueOf(this.f20544a.mo23735n()));
                } while (this.f20544a.mo23729t() < t2);
                m23715d(t2);
            } else {
                throw zzig.m23520g();
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzjw
    /* renamed from: a */
    public final String mo23390a() throws IOException {
        m23722a(2);
        return this.f20544a.mo23739j();
    }

    @Override // com.google.android.gms.internal.measurement.zzjw
    /* renamed from: b */
    public final <T> T mo23384b(zzjv<T> zzjvVar, zzhi zzhiVar) throws IOException {
        m23722a(3);
        return (T) m23714d(zzjvVar, zzhiVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzjw
    /* renamed from: a */
    public final <T> T mo23389a(zzjv<T> zzjvVar, zzhi zzhiVar) throws IOException {
        m23722a(2);
        return (T) m23716c(zzjvVar, zzhiVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzjw
    /* renamed from: b */
    public final void mo23383b(List<Integer> list) throws IOException {
        int a;
        int a2;
        if (list instanceof zzhy) {
            zzhy zzhyVar = (zzhy) list;
            int i = this.f20545b & 7;
            if (i == 2) {
                int m = this.f20544a.mo23736m();
                m23717c(m);
                int t = this.f20544a.mo23729t() + m;
                do {
                    zzhyVar.m23535d(this.f20544a.mo23741h());
                } while (this.f20544a.mo23729t() < t);
            } else if (i == 5) {
                do {
                    zzhyVar.m23535d(this.f20544a.mo23741h());
                    if (!this.f20544a.mo23730s()) {
                        a2 = this.f20544a.mo23753a();
                    } else {
                        return;
                    }
                } while (a2 == this.f20545b);
                this.f20547d = a2;
            } else {
                throw zzig.m23520g();
            }
        } else {
            int i2 = this.f20545b & 7;
            if (i2 == 2) {
                int m2 = this.f20544a.mo23736m();
                m23717c(m2);
                int t2 = this.f20544a.mo23729t() + m2;
                do {
                    list.add(Integer.valueOf(this.f20544a.mo23741h()));
                } while (this.f20544a.mo23729t() < t2);
            } else if (i2 == 5) {
                do {
                    list.add(Integer.valueOf(this.f20544a.mo23741h()));
                    if (!this.f20544a.mo23730s()) {
                        a = this.f20544a.mo23753a();
                    } else {
                        return;
                    }
                } while (a == this.f20545b);
                this.f20547d = a;
            } else {
                throw zzig.m23520g();
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzjw
    /* renamed from: a */
    public final void mo23388a(List<Boolean> list) throws IOException {
        int a;
        int a2;
        if (list instanceof zzgk) {
            zzgk zzgkVar = (zzgk) list;
            int i = this.f20545b & 7;
            if (i == 0) {
                do {
                    zzgkVar.m23788a(this.f20544a.mo23740i());
                    if (!this.f20544a.mo23730s()) {
                        a2 = this.f20544a.mo23753a();
                    } else {
                        return;
                    }
                } while (a2 == this.f20545b);
                this.f20547d = a2;
            } else if (i == 2) {
                int t = this.f20544a.mo23729t() + this.f20544a.mo23736m();
                do {
                    zzgkVar.m23788a(this.f20544a.mo23740i());
                } while (this.f20544a.mo23729t() < t);
                m23715d(t);
            } else {
                throw zzig.m23520g();
            }
        } else {
            int i2 = this.f20545b & 7;
            if (i2 == 0) {
                do {
                    list.add(Boolean.valueOf(this.f20544a.mo23740i()));
                    if (!this.f20544a.mo23730s()) {
                        a = this.f20544a.mo23753a();
                    } else {
                        return;
                    }
                } while (a == this.f20545b);
                this.f20547d = a;
            } else if (i2 == 2) {
                int t2 = this.f20544a.mo23729t() + this.f20544a.mo23736m();
                do {
                    list.add(Boolean.valueOf(this.f20544a.mo23740i()));
                } while (this.f20544a.mo23729t() < t2);
                m23715d(t2);
            } else {
                throw zzig.m23520g();
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzjw
    /* renamed from: d */
    public final void mo23380d(List<String> list) throws IOException {
        m23719a(list, true);
    }

    @Override // com.google.android.gms.internal.measurement.zzjw
    /* renamed from: c */
    public final void mo23381c(List<Long> list) throws IOException {
        int a;
        int a2;
        if (list instanceof zziu) {
            zziu zziuVar = (zziu) list;
            int i = this.f20545b & 7;
            if (i == 1) {
                do {
                    zziuVar.m23499a(this.f20544a.mo23742g());
                    if (!this.f20544a.mo23730s()) {
                        a2 = this.f20544a.mo23753a();
                    } else {
                        return;
                    }
                } while (a2 == this.f20545b);
                this.f20547d = a2;
            } else if (i == 2) {
                int m = this.f20544a.mo23736m();
                m23718b(m);
                int t = this.f20544a.mo23729t() + m;
                do {
                    zziuVar.m23499a(this.f20544a.mo23742g());
                } while (this.f20544a.mo23729t() < t);
            } else {
                throw zzig.m23520g();
            }
        } else {
            int i2 = this.f20545b & 7;
            if (i2 == 1) {
                do {
                    list.add(Long.valueOf(this.f20544a.mo23742g()));
                    if (!this.f20544a.mo23730s()) {
                        a = this.f20544a.mo23753a();
                    } else {
                        return;
                    }
                } while (a == this.f20545b);
                this.f20547d = a;
            } else if (i2 == 2) {
                int m2 = this.f20544a.mo23736m();
                m23718b(m2);
                int t2 = this.f20544a.mo23729t() + m2;
                do {
                    list.add(Long.valueOf(this.f20544a.mo23742g()));
                } while (this.f20544a.mo23729t() < t2);
            } else {
                throw zzig.m23520g();
            }
        }
    }

    /* renamed from: d */
    public final void m23715d(int i) throws IOException {
        if (this.f20544a.mo23729t() != i) {
            throw zzig.m23525b();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.zzjw
    /* renamed from: b */
    public final <T> void mo23382b(List<T> list, zzjv<T> zzjvVar, zzhi zzhiVar) throws IOException {
        int a;
        int i = this.f20545b;
        if ((i & 7) == 3) {
            do {
                list.add(m23714d(zzjvVar, zzhiVar));
                if (!this.f20544a.mo23730s() && this.f20547d == 0) {
                    a = this.f20544a.mo23753a();
                } else {
                    return;
                }
            } while (a == i);
            this.f20547d = a;
            return;
        }
        throw zzig.m23520g();
    }

    /* renamed from: a */
    public final void m23719a(List<String> list, boolean z) throws IOException {
        int a;
        int a2;
        if ((this.f20545b & 7) != 2) {
            throw zzig.m23520g();
        } else if (!(list instanceof zzin) || z) {
            do {
                list.add(z ? mo23378f() : mo23390a());
                if (!this.f20544a.mo23730s()) {
                    a = this.f20544a.mo23753a();
                } else {
                    return;
                }
            } while (a == this.f20545b);
            this.f20547d = a;
        } else {
            zzin zzinVar = (zzin) list;
            do {
                zzinVar.mo23230a(mo23351u());
                if (!this.f20544a.mo23730s()) {
                    a2 = this.f20544a.mo23753a();
                } else {
                    return;
                }
            } while (a2 == this.f20545b);
            this.f20547d = a2;
        }
    }

    /* renamed from: c */
    public static void m23717c(int i) throws IOException {
        if ((i & 3) != 0) {
            throw zzig.m23519h();
        }
    }

    /* renamed from: b */
    public static void m23718b(int i) throws IOException {
        if ((i & 7) != 0) {
            throw zzig.m23519h();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.zzjw
    /* renamed from: a */
    public final <T> void mo23387a(List<T> list, zzjv<T> zzjvVar, zzhi zzhiVar) throws IOException {
        int a;
        int i = this.f20545b;
        if ((i & 7) == 2) {
            do {
                list.add(m23716c(zzjvVar, zzhiVar));
                if (!this.f20544a.mo23730s() && this.f20547d == 0) {
                    a = this.f20544a.mo23753a();
                } else {
                    return;
                }
            } while (a == i);
            this.f20547d = a;
            return;
        }
        throw zzig.m23520g();
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x005b, code lost:
        r8.put(r2, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0063, code lost:
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.zzjw
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final <K, V> void mo23386a(java.util.Map<K, V> r8, com.google.android.gms.internal.measurement.zzix<K, V> r9, com.google.android.gms.internal.measurement.zzhi r10) throws java.io.IOException {
        /*
            r7 = this;
            r0 = 2
            r7.m23722a(r0)
            com.google.android.gms.internal.measurement.zzgy r1 = r7.f20544a
            int r1 = r1.mo23736m()
            com.google.android.gms.internal.measurement.zzgy r2 = r7.f20544a
            int r1 = r2.mo23748c(r1)
            K r2 = r9.f20708b
            V r3 = r9.f20710d
        L14:
            int r4 = r7.mo23385b()     // Catch: java.lang.Throwable -> L64
            r5 = 2147483647(0x7fffffff, float:NaN)
            if (r4 == r5) goto L5b
            com.google.android.gms.internal.measurement.zzgy r5 = r7.f20544a     // Catch: java.lang.Throwable -> L64
            boolean r5 = r5.mo23730s()     // Catch: java.lang.Throwable -> L64
            if (r5 != 0) goto L5b
            r5 = 1
            java.lang.String r6 = "Unable to parse map entry."
            if (r4 == r5) goto L46
            if (r4 == r0) goto L39
            boolean r4 = r7.mo23364m()     // Catch: com.google.android.gms.internal.measurement.zzif -> L4e java.lang.Throwable -> L64
            if (r4 == 0) goto L33
            goto L14
        L33:
            com.google.android.gms.internal.measurement.zzig r4 = new com.google.android.gms.internal.measurement.zzig     // Catch: com.google.android.gms.internal.measurement.zzif -> L4e java.lang.Throwable -> L64
            r4.<init>(r6)     // Catch: com.google.android.gms.internal.measurement.zzif -> L4e java.lang.Throwable -> L64
            throw r4     // Catch: com.google.android.gms.internal.measurement.zzif -> L4e java.lang.Throwable -> L64
        L39:
            com.google.android.gms.internal.measurement.zzle r4 = r9.f20709c     // Catch: com.google.android.gms.internal.measurement.zzif -> L4e java.lang.Throwable -> L64
            V r5 = r9.f20710d     // Catch: com.google.android.gms.internal.measurement.zzif -> L4e java.lang.Throwable -> L64
            java.lang.Class r5 = r5.getClass()     // Catch: com.google.android.gms.internal.measurement.zzif -> L4e java.lang.Throwable -> L64
            java.lang.Object r3 = r7.m23720a(r4, r5, r10)     // Catch: com.google.android.gms.internal.measurement.zzif -> L4e java.lang.Throwable -> L64
            goto L14
        L46:
            com.google.android.gms.internal.measurement.zzle r4 = r9.f20707a     // Catch: com.google.android.gms.internal.measurement.zzif -> L4e java.lang.Throwable -> L64
            r5 = 0
            java.lang.Object r2 = r7.m23720a(r4, r5, r5)     // Catch: com.google.android.gms.internal.measurement.zzif -> L4e java.lang.Throwable -> L64
            goto L14
        L4e:
            boolean r4 = r7.mo23364m()     // Catch: java.lang.Throwable -> L64
            if (r4 == 0) goto L55
            goto L14
        L55:
            com.google.android.gms.internal.measurement.zzig r8 = new com.google.android.gms.internal.measurement.zzig     // Catch: java.lang.Throwable -> L64
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L64
            throw r8     // Catch: java.lang.Throwable -> L64
        L5b:
            r8.put(r2, r3)     // Catch: java.lang.Throwable -> L64
            com.google.android.gms.internal.measurement.zzgy r8 = r7.f20544a
            r8.mo23746d(r1)
            return
        L64:
            r8 = move-exception
            com.google.android.gms.internal.measurement.zzgy r9 = r7.f20544a
            r9.mo23746d(r1)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzhd.mo23386a(java.util.Map, com.google.android.gms.internal.measurement.zzix, com.google.android.gms.internal.measurement.zzhi):void");
    }

    /* renamed from: a */
    public final Object m23720a(zzle zzleVar, Class<?> cls, zzhi zzhiVar) throws IOException {
        switch (zzhc.f20543a[zzleVar.ordinal()]) {
            case 1:
                return Boolean.valueOf(mo23353s());
            case 2:
                return mo23351u();
            case 3:
                return Double.valueOf(mo23362n());
            case 4:
                return Integer.valueOf(mo23376g());
            case 5:
                return Integer.valueOf(mo23354r());
            case 6:
                return Long.valueOf(mo23356q());
            case 7:
                return Float.valueOf(mo23360o());
            case 8:
                return Integer.valueOf(mo23358p());
            case 9:
                return Long.valueOf(mo23368k());
            case 10:
                m23722a(2);
                return m23716c(zzjr.m23409a().m23408a((Class) cls), zzhiVar);
            case 11:
                return Integer.valueOf(mo23374h());
            case 12:
                return Long.valueOf(mo23352t());
            case 13:
                return Integer.valueOf(mo23349w());
            case 14:
                return Long.valueOf(mo23372i());
            case 15:
                return mo23378f();
            case 16:
                return Integer.valueOf(mo23350v());
            case 17:
                return Long.valueOf(mo23370j());
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }
}
