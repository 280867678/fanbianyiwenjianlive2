package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.dm */
/* loaded from: classes.dex */
public final class C3531dm implements AbstractC3609gc {

    /* renamed from: a */
    private final AbstractC3526dh f22094a;

    /* renamed from: b */
    private int f22095b;

    /* renamed from: c */
    private int f22096c;

    /* renamed from: d */
    private int f22097d = 0;

    /* renamed from: a */
    public static C3531dm m20636a(AbstractC3526dh dhVar) {
        if (dhVar.f22082c != null) {
            return dhVar.f22082c;
        }
        return new C3531dm(dhVar);
    }

    private C3531dm(AbstractC3526dh dhVar) {
        this.f22094a = (AbstractC3526dh) C3558ef.m20541a(dhVar, "input");
        this.f22094a.f22082c = this;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3609gc
    /* renamed from: a */
    public final int mo20402a() throws IOException {
        int i = this.f22097d;
        if (i != 0) {
            this.f22095b = i;
            this.f22097d = 0;
        } else {
            this.f22095b = this.f22094a.mo20668a();
        }
        int i2 = this.f22095b;
        if (i2 == 0 || i2 == this.f22096c) {
            return Integer.MAX_VALUE;
        }
        return i2 >>> 3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3609gc
    /* renamed from: b */
    public final int mo20397b() {
        return this.f22095b;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3609gc
    /* renamed from: c */
    public final boolean mo20393c() throws IOException {
        int i;
        if (this.f22094a.mo20644t() || (i = this.f22095b) == this.f22096c) {
            return false;
        }
        return this.f22094a.mo20665b(i);
    }

    /* renamed from: a */
    private final void m20637a(int i) throws IOException {
        if ((this.f22095b & 7) != i) {
            throw zzfo.m19186f();
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3609gc
    /* renamed from: d */
    public final double mo20391d() throws IOException {
        m20637a(1);
        return this.f22094a.mo20666b();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3609gc
    /* renamed from: e */
    public final float mo20389e() throws IOException {
        m20637a(5);
        return this.f22094a.mo20664c();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3609gc
    /* renamed from: f */
    public final long mo20387f() throws IOException {
        m20637a(0);
        return this.f22094a.mo20662d();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3609gc
    /* renamed from: g */
    public final long mo20385g() throws IOException {
        m20637a(0);
        return this.f22094a.mo20660e();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3609gc
    /* renamed from: h */
    public final int mo20383h() throws IOException {
        m20637a(0);
        return this.f22094a.mo20659f();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3609gc
    /* renamed from: i */
    public final long mo20381i() throws IOException {
        m20637a(1);
        return this.f22094a.mo20657g();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3609gc
    /* renamed from: j */
    public final int mo20379j() throws IOException {
        m20637a(5);
        return this.f22094a.mo20656h();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3609gc
    /* renamed from: k */
    public final boolean mo20377k() throws IOException {
        m20637a(0);
        return this.f22094a.mo20655i();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3609gc
    /* renamed from: l */
    public final String mo20375l() throws IOException {
        m20637a(2);
        return this.f22094a.mo20654j();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3609gc
    /* renamed from: m */
    public final String mo20373m() throws IOException {
        m20637a(2);
        return this.f22094a.mo20653k();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3609gc
    /* renamed from: a */
    public final <T> T mo20401a(AbstractC3608gb<T> gbVar, C3535dq dqVar) throws IOException {
        m20637a(2);
        return (T) m20631c(gbVar, dqVar);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3609gc
    /* renamed from: b */
    public final <T> T mo20396b(AbstractC3608gb<T> gbVar, C3535dq dqVar) throws IOException {
        m20637a(3);
        return (T) m20629d(gbVar, dqVar);
    }

    /* renamed from: c */
    private final <T> T m20631c(AbstractC3608gb<T> gbVar, C3535dq dqVar) throws IOException {
        int m = this.f22094a.mo20651m();
        if (this.f22094a.f22080a < this.f22094a.f22081b) {
            int c = this.f22094a.mo20663c(m);
            T a = gbVar.mo20412a();
            this.f22094a.f22080a++;
            gbVar.mo20410a(a, this, dqVar);
            gbVar.mo20404c(a);
            this.f22094a.mo20667a(0);
            AbstractC3526dh dhVar = this.f22094a;
            dhVar.f22080a--;
            this.f22094a.mo20661d(c);
            return a;
        }
        throw new zzfo("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
    }

    /* renamed from: d */
    private final <T> T m20629d(AbstractC3608gb<T> gbVar, C3535dq dqVar) throws IOException {
        int i = this.f22096c;
        this.f22096c = ((this.f22095b >>> 3) << 3) | 4;
        try {
            T a = gbVar.mo20412a();
            gbVar.mo20410a(a, this, dqVar);
            gbVar.mo20404c(a);
            if (this.f22095b == this.f22096c) {
                return a;
            }
            throw zzfo.m19185g();
        } finally {
            this.f22096c = i;
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3609gc
    /* renamed from: n */
    public final zzdu mo20371n() throws IOException {
        m20637a(2);
        return this.f22094a.mo20652l();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3609gc
    /* renamed from: o */
    public final int mo20369o() throws IOException {
        m20637a(0);
        return this.f22094a.mo20651m();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3609gc
    /* renamed from: p */
    public final int mo20367p() throws IOException {
        m20637a(0);
        return this.f22094a.mo20650n();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3609gc
    /* renamed from: q */
    public final int mo20365q() throws IOException {
        m20637a(5);
        return this.f22094a.mo20649o();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3609gc
    /* renamed from: r */
    public final long mo20363r() throws IOException {
        m20637a(1);
        return this.f22094a.mo20648p();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3609gc
    /* renamed from: s */
    public final int mo20362s() throws IOException {
        m20637a(0);
        return this.f22094a.mo20647q();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3609gc
    /* renamed from: t */
    public final long mo20361t() throws IOException {
        m20637a(0);
        return this.f22094a.mo20646r();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3609gc
    /* renamed from: a */
    public final void mo20400a(List<Double> list) throws IOException {
        int a;
        int a2;
        if (list instanceof C3533do) {
            C3533do doVar = (C3533do) list;
            switch (this.f22095b & 7) {
                case 1:
                    break;
                case 2:
                    int m = this.f22094a.mo20651m();
                    m20633b(m);
                    int u = this.f22094a.mo20643u() + m;
                    do {
                        doVar.m20628a(this.f22094a.mo20666b());
                    } while (this.f22094a.mo20643u() < u);
                    return;
                default:
                    throw zzfo.m19186f();
            }
            do {
                doVar.m20628a(this.f22094a.mo20666b());
                if (!this.f22094a.mo20644t()) {
                    a2 = this.f22094a.mo20668a();
                } else {
                    return;
                }
            } while (a2 == this.f22095b);
            this.f22097d = a2;
            return;
        }
        switch (this.f22095b & 7) {
            case 1:
                break;
            case 2:
                int m2 = this.f22094a.mo20651m();
                m20633b(m2);
                int u2 = this.f22094a.mo20643u() + m2;
                do {
                    list.add(Double.valueOf(this.f22094a.mo20666b()));
                } while (this.f22094a.mo20643u() < u2);
                return;
            default:
                throw zzfo.m19186f();
        }
        do {
            list.add(Double.valueOf(this.f22094a.mo20666b()));
            if (!this.f22094a.mo20644t()) {
                a = this.f22094a.mo20668a();
            } else {
                return;
            }
        } while (a == this.f22095b);
        this.f22097d = a;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3609gc
    /* renamed from: b */
    public final void mo20395b(List<Float> list) throws IOException {
        int a;
        int a2;
        if (list instanceof C3549ec) {
            C3549ec ecVar = (C3549ec) list;
            int i = this.f22095b & 7;
            if (i == 2) {
                int m = this.f22094a.mo20651m();
                m20632c(m);
                int u = this.f22094a.mo20643u() + m;
                do {
                    ecVar.m20585a(this.f22094a.mo20664c());
                } while (this.f22094a.mo20643u() < u);
            } else if (i == 5) {
                do {
                    ecVar.m20585a(this.f22094a.mo20664c());
                    if (!this.f22094a.mo20644t()) {
                        a2 = this.f22094a.mo20668a();
                    } else {
                        return;
                    }
                } while (a2 == this.f22095b);
                this.f22097d = a2;
            } else {
                throw zzfo.m19186f();
            }
        } else {
            int i2 = this.f22095b & 7;
            if (i2 == 2) {
                int m2 = this.f22094a.mo20651m();
                m20632c(m2);
                int u2 = this.f22094a.mo20643u() + m2;
                do {
                    list.add(Float.valueOf(this.f22094a.mo20664c()));
                } while (this.f22094a.mo20643u() < u2);
            } else if (i2 == 5) {
                do {
                    list.add(Float.valueOf(this.f22094a.mo20664c()));
                    if (!this.f22094a.mo20644t()) {
                        a = this.f22094a.mo20668a();
                    } else {
                        return;
                    }
                } while (a == this.f22095b);
                this.f22097d = a;
            } else {
                throw zzfo.m19186f();
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3609gc
    /* renamed from: c */
    public final void mo20392c(List<Long> list) throws IOException {
        int a;
        int a2;
        if (list instanceof C3580fa) {
            C3580fa faVar = (C3580fa) list;
            int i = this.f22095b & 7;
            if (i == 0) {
                do {
                    faVar.mo20509a(this.f22094a.mo20662d());
                    if (!this.f22094a.mo20644t()) {
                        a2 = this.f22094a.mo20668a();
                    } else {
                        return;
                    }
                } while (a2 == this.f22095b);
                this.f22097d = a2;
            } else if (i == 2) {
                int u = this.f22094a.mo20643u() + this.f22094a.mo20651m();
                do {
                    faVar.mo20509a(this.f22094a.mo20662d());
                } while (this.f22094a.mo20643u() < u);
                m20630d(u);
            } else {
                throw zzfo.m19186f();
            }
        } else {
            int i2 = this.f22095b & 7;
            if (i2 == 0) {
                do {
                    list.add(Long.valueOf(this.f22094a.mo20662d()));
                    if (!this.f22094a.mo20644t()) {
                        a = this.f22094a.mo20668a();
                    } else {
                        return;
                    }
                } while (a == this.f22095b);
                this.f22097d = a;
            } else if (i2 == 2) {
                int u2 = this.f22094a.mo20643u() + this.f22094a.mo20651m();
                do {
                    list.add(Long.valueOf(this.f22094a.mo20662d()));
                } while (this.f22094a.mo20643u() < u2);
                m20630d(u2);
            } else {
                throw zzfo.m19186f();
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3609gc
    /* renamed from: d */
    public final void mo20390d(List<Long> list) throws IOException {
        int a;
        int a2;
        if (list instanceof C3580fa) {
            C3580fa faVar = (C3580fa) list;
            int i = this.f22095b & 7;
            if (i == 0) {
                do {
                    faVar.mo20509a(this.f22094a.mo20660e());
                    if (!this.f22094a.mo20644t()) {
                        a2 = this.f22094a.mo20668a();
                    } else {
                        return;
                    }
                } while (a2 == this.f22095b);
                this.f22097d = a2;
            } else if (i == 2) {
                int u = this.f22094a.mo20643u() + this.f22094a.mo20651m();
                do {
                    faVar.mo20509a(this.f22094a.mo20660e());
                } while (this.f22094a.mo20643u() < u);
                m20630d(u);
            } else {
                throw zzfo.m19186f();
            }
        } else {
            int i2 = this.f22095b & 7;
            if (i2 == 0) {
                do {
                    list.add(Long.valueOf(this.f22094a.mo20660e()));
                    if (!this.f22094a.mo20644t()) {
                        a = this.f22094a.mo20668a();
                    } else {
                        return;
                    }
                } while (a == this.f22095b);
                this.f22097d = a;
            } else if (i2 == 2) {
                int u2 = this.f22094a.mo20643u() + this.f22094a.mo20651m();
                do {
                    list.add(Long.valueOf(this.f22094a.mo20660e()));
                } while (this.f22094a.mo20643u() < u2);
                m20630d(u2);
            } else {
                throw zzfo.m19186f();
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3609gc
    /* renamed from: e */
    public final void mo20388e(List<Integer> list) throws IOException {
        int a;
        int a2;
        if (list instanceof C3559eg) {
            C3559eg egVar = (C3559eg) list;
            int i = this.f22095b & 7;
            if (i == 0) {
                do {
                    egVar.m20534d(this.f22094a.mo20659f());
                    if (!this.f22094a.mo20644t()) {
                        a2 = this.f22094a.mo20668a();
                    } else {
                        return;
                    }
                } while (a2 == this.f22095b);
                this.f22097d = a2;
            } else if (i == 2) {
                int u = this.f22094a.mo20643u() + this.f22094a.mo20651m();
                do {
                    egVar.m20534d(this.f22094a.mo20659f());
                } while (this.f22094a.mo20643u() < u);
                m20630d(u);
            } else {
                throw zzfo.m19186f();
            }
        } else {
            int i2 = this.f22095b & 7;
            if (i2 == 0) {
                do {
                    list.add(Integer.valueOf(this.f22094a.mo20659f()));
                    if (!this.f22094a.mo20644t()) {
                        a = this.f22094a.mo20668a();
                    } else {
                        return;
                    }
                } while (a == this.f22095b);
                this.f22097d = a;
            } else if (i2 == 2) {
                int u2 = this.f22094a.mo20643u() + this.f22094a.mo20651m();
                do {
                    list.add(Integer.valueOf(this.f22094a.mo20659f()));
                } while (this.f22094a.mo20643u() < u2);
                m20630d(u2);
            } else {
                throw zzfo.m19186f();
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3609gc
    /* renamed from: f */
    public final void mo20386f(List<Long> list) throws IOException {
        int a;
        int a2;
        if (list instanceof C3580fa) {
            C3580fa faVar = (C3580fa) list;
            switch (this.f22095b & 7) {
                case 1:
                    break;
                case 2:
                    int m = this.f22094a.mo20651m();
                    m20633b(m);
                    int u = this.f22094a.mo20643u() + m;
                    do {
                        faVar.mo20509a(this.f22094a.mo20657g());
                    } while (this.f22094a.mo20643u() < u);
                    return;
                default:
                    throw zzfo.m19186f();
            }
            do {
                faVar.mo20509a(this.f22094a.mo20657g());
                if (!this.f22094a.mo20644t()) {
                    a2 = this.f22094a.mo20668a();
                } else {
                    return;
                }
            } while (a2 == this.f22095b);
            this.f22097d = a2;
            return;
        }
        switch (this.f22095b & 7) {
            case 1:
                break;
            case 2:
                int m2 = this.f22094a.mo20651m();
                m20633b(m2);
                int u2 = this.f22094a.mo20643u() + m2;
                do {
                    list.add(Long.valueOf(this.f22094a.mo20657g()));
                } while (this.f22094a.mo20643u() < u2);
                return;
            default:
                throw zzfo.m19186f();
        }
        do {
            list.add(Long.valueOf(this.f22094a.mo20657g()));
            if (!this.f22094a.mo20644t()) {
                a = this.f22094a.mo20668a();
            } else {
                return;
            }
        } while (a == this.f22095b);
        this.f22097d = a;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3609gc
    /* renamed from: g */
    public final void mo20384g(List<Integer> list) throws IOException {
        int a;
        int a2;
        if (list instanceof C3559eg) {
            C3559eg egVar = (C3559eg) list;
            int i = this.f22095b & 7;
            if (i == 2) {
                int m = this.f22094a.mo20651m();
                m20632c(m);
                int u = this.f22094a.mo20643u() + m;
                do {
                    egVar.m20534d(this.f22094a.mo20656h());
                } while (this.f22094a.mo20643u() < u);
            } else if (i == 5) {
                do {
                    egVar.m20534d(this.f22094a.mo20656h());
                    if (!this.f22094a.mo20644t()) {
                        a2 = this.f22094a.mo20668a();
                    } else {
                        return;
                    }
                } while (a2 == this.f22095b);
                this.f22097d = a2;
            } else {
                throw zzfo.m19186f();
            }
        } else {
            int i2 = this.f22095b & 7;
            if (i2 == 2) {
                int m2 = this.f22094a.mo20651m();
                m20632c(m2);
                int u2 = this.f22094a.mo20643u() + m2;
                do {
                    list.add(Integer.valueOf(this.f22094a.mo20656h()));
                } while (this.f22094a.mo20643u() < u2);
            } else if (i2 == 5) {
                do {
                    list.add(Integer.valueOf(this.f22094a.mo20656h()));
                    if (!this.f22094a.mo20644t()) {
                        a = this.f22094a.mo20668a();
                    } else {
                        return;
                    }
                } while (a == this.f22095b);
                this.f22097d = a;
            } else {
                throw zzfo.m19186f();
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3609gc
    /* renamed from: h */
    public final void mo20382h(List<Boolean> list) throws IOException {
        int a;
        int a2;
        if (list instanceof C3511ct) {
            C3511ct ctVar = (C3511ct) list;
            int i = this.f22095b & 7;
            if (i == 0) {
                do {
                    ctVar.m20681a(this.f22094a.mo20655i());
                    if (!this.f22094a.mo20644t()) {
                        a2 = this.f22094a.mo20668a();
                    } else {
                        return;
                    }
                } while (a2 == this.f22095b);
                this.f22097d = a2;
            } else if (i == 2) {
                int u = this.f22094a.mo20643u() + this.f22094a.mo20651m();
                do {
                    ctVar.m20681a(this.f22094a.mo20655i());
                } while (this.f22094a.mo20643u() < u);
                m20630d(u);
            } else {
                throw zzfo.m19186f();
            }
        } else {
            int i2 = this.f22095b & 7;
            if (i2 == 0) {
                do {
                    list.add(Boolean.valueOf(this.f22094a.mo20655i()));
                    if (!this.f22094a.mo20644t()) {
                        a = this.f22094a.mo20668a();
                    } else {
                        return;
                    }
                } while (a == this.f22095b);
                this.f22097d = a;
            } else if (i2 == 2) {
                int u2 = this.f22094a.mo20643u() + this.f22094a.mo20651m();
                do {
                    list.add(Boolean.valueOf(this.f22094a.mo20655i()));
                } while (this.f22094a.mo20643u() < u2);
                m20630d(u2);
            } else {
                throw zzfo.m19186f();
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3609gc
    /* renamed from: i */
    public final void mo20380i(List<String> list) throws IOException {
        m20634a(list, false);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3609gc
    /* renamed from: j */
    public final void mo20378j(List<String> list) throws IOException {
        m20634a(list, true);
    }

    /* renamed from: a */
    private final void m20634a(List<String> list, boolean z) throws IOException {
        int a;
        int a2;
        if ((this.f22095b & 7) != 2) {
            throw zzfo.m19186f();
        } else if (!(list instanceof AbstractC3571es) || z) {
            do {
                list.add(z ? mo20373m() : mo20375l());
                if (!this.f22094a.mo20644t()) {
                    a = this.f22094a.mo20668a();
                } else {
                    return;
                }
            } while (a == this.f22095b);
            this.f22097d = a;
        } else {
            AbstractC3571es esVar = (AbstractC3571es) list;
            do {
                esVar.mo20243a(mo20371n());
                if (!this.f22094a.mo20644t()) {
                    a2 = this.f22094a.mo20668a();
                } else {
                    return;
                }
            } while (a2 == this.f22095b);
            this.f22097d = a2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.AbstractC3609gc
    /* renamed from: a */
    public final <T> void mo20399a(List<T> list, AbstractC3608gb<T> gbVar, C3535dq dqVar) throws IOException {
        int a;
        int i = this.f22095b;
        if ((i & 7) == 2) {
            do {
                list.add(m20631c(gbVar, dqVar));
                if (!this.f22094a.mo20644t() && this.f22097d == 0) {
                    a = this.f22094a.mo20668a();
                } else {
                    return;
                }
            } while (a == i);
            this.f22097d = a;
            return;
        }
        throw zzfo.m19186f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.AbstractC3609gc
    /* renamed from: b */
    public final <T> void mo20394b(List<T> list, AbstractC3608gb<T> gbVar, C3535dq dqVar) throws IOException {
        int a;
        int i = this.f22095b;
        if ((i & 7) == 3) {
            do {
                list.add(m20629d(gbVar, dqVar));
                if (!this.f22094a.mo20644t() && this.f22097d == 0) {
                    a = this.f22094a.mo20668a();
                } else {
                    return;
                }
            } while (a == i);
            this.f22097d = a;
            return;
        }
        throw zzfo.m19186f();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3609gc
    /* renamed from: k */
    public final void mo20376k(List<zzdu> list) throws IOException {
        int a;
        if ((this.f22095b & 7) == 2) {
            do {
                list.add(mo20371n());
                if (!this.f22094a.mo20644t()) {
                    a = this.f22094a.mo20668a();
                } else {
                    return;
                }
            } while (a == this.f22095b);
            this.f22097d = a;
            return;
        }
        throw zzfo.m19186f();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3609gc
    /* renamed from: l */
    public final void mo20374l(List<Integer> list) throws IOException {
        int a;
        int a2;
        if (list instanceof C3559eg) {
            C3559eg egVar = (C3559eg) list;
            int i = this.f22095b & 7;
            if (i == 0) {
                do {
                    egVar.m20534d(this.f22094a.mo20651m());
                    if (!this.f22094a.mo20644t()) {
                        a2 = this.f22094a.mo20668a();
                    } else {
                        return;
                    }
                } while (a2 == this.f22095b);
                this.f22097d = a2;
            } else if (i == 2) {
                int u = this.f22094a.mo20643u() + this.f22094a.mo20651m();
                do {
                    egVar.m20534d(this.f22094a.mo20651m());
                } while (this.f22094a.mo20643u() < u);
                m20630d(u);
            } else {
                throw zzfo.m19186f();
            }
        } else {
            int i2 = this.f22095b & 7;
            if (i2 == 0) {
                do {
                    list.add(Integer.valueOf(this.f22094a.mo20651m()));
                    if (!this.f22094a.mo20644t()) {
                        a = this.f22094a.mo20668a();
                    } else {
                        return;
                    }
                } while (a == this.f22095b);
                this.f22097d = a;
            } else if (i2 == 2) {
                int u2 = this.f22094a.mo20643u() + this.f22094a.mo20651m();
                do {
                    list.add(Integer.valueOf(this.f22094a.mo20651m()));
                } while (this.f22094a.mo20643u() < u2);
                m20630d(u2);
            } else {
                throw zzfo.m19186f();
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3609gc
    /* renamed from: m */
    public final void mo20372m(List<Integer> list) throws IOException {
        int a;
        int a2;
        if (list instanceof C3559eg) {
            C3559eg egVar = (C3559eg) list;
            int i = this.f22095b & 7;
            if (i == 0) {
                do {
                    egVar.m20534d(this.f22094a.mo20650n());
                    if (!this.f22094a.mo20644t()) {
                        a2 = this.f22094a.mo20668a();
                    } else {
                        return;
                    }
                } while (a2 == this.f22095b);
                this.f22097d = a2;
            } else if (i == 2) {
                int u = this.f22094a.mo20643u() + this.f22094a.mo20651m();
                do {
                    egVar.m20534d(this.f22094a.mo20650n());
                } while (this.f22094a.mo20643u() < u);
                m20630d(u);
            } else {
                throw zzfo.m19186f();
            }
        } else {
            int i2 = this.f22095b & 7;
            if (i2 == 0) {
                do {
                    list.add(Integer.valueOf(this.f22094a.mo20650n()));
                    if (!this.f22094a.mo20644t()) {
                        a = this.f22094a.mo20668a();
                    } else {
                        return;
                    }
                } while (a == this.f22095b);
                this.f22097d = a;
            } else if (i2 == 2) {
                int u2 = this.f22094a.mo20643u() + this.f22094a.mo20651m();
                do {
                    list.add(Integer.valueOf(this.f22094a.mo20650n()));
                } while (this.f22094a.mo20643u() < u2);
                m20630d(u2);
            } else {
                throw zzfo.m19186f();
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3609gc
    /* renamed from: n */
    public final void mo20370n(List<Integer> list) throws IOException {
        int a;
        int a2;
        if (list instanceof C3559eg) {
            C3559eg egVar = (C3559eg) list;
            int i = this.f22095b & 7;
            if (i == 2) {
                int m = this.f22094a.mo20651m();
                m20632c(m);
                int u = this.f22094a.mo20643u() + m;
                do {
                    egVar.m20534d(this.f22094a.mo20649o());
                } while (this.f22094a.mo20643u() < u);
            } else if (i == 5) {
                do {
                    egVar.m20534d(this.f22094a.mo20649o());
                    if (!this.f22094a.mo20644t()) {
                        a2 = this.f22094a.mo20668a();
                    } else {
                        return;
                    }
                } while (a2 == this.f22095b);
                this.f22097d = a2;
            } else {
                throw zzfo.m19186f();
            }
        } else {
            int i2 = this.f22095b & 7;
            if (i2 == 2) {
                int m2 = this.f22094a.mo20651m();
                m20632c(m2);
                int u2 = this.f22094a.mo20643u() + m2;
                do {
                    list.add(Integer.valueOf(this.f22094a.mo20649o()));
                } while (this.f22094a.mo20643u() < u2);
            } else if (i2 == 5) {
                do {
                    list.add(Integer.valueOf(this.f22094a.mo20649o()));
                    if (!this.f22094a.mo20644t()) {
                        a = this.f22094a.mo20668a();
                    } else {
                        return;
                    }
                } while (a == this.f22095b);
                this.f22097d = a;
            } else {
                throw zzfo.m19186f();
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3609gc
    /* renamed from: o */
    public final void mo20368o(List<Long> list) throws IOException {
        int a;
        int a2;
        if (list instanceof C3580fa) {
            C3580fa faVar = (C3580fa) list;
            switch (this.f22095b & 7) {
                case 1:
                    break;
                case 2:
                    int m = this.f22094a.mo20651m();
                    m20633b(m);
                    int u = this.f22094a.mo20643u() + m;
                    do {
                        faVar.mo20509a(this.f22094a.mo20648p());
                    } while (this.f22094a.mo20643u() < u);
                    return;
                default:
                    throw zzfo.m19186f();
            }
            do {
                faVar.mo20509a(this.f22094a.mo20648p());
                if (!this.f22094a.mo20644t()) {
                    a2 = this.f22094a.mo20668a();
                } else {
                    return;
                }
            } while (a2 == this.f22095b);
            this.f22097d = a2;
            return;
        }
        switch (this.f22095b & 7) {
            case 1:
                break;
            case 2:
                int m2 = this.f22094a.mo20651m();
                m20633b(m2);
                int u2 = this.f22094a.mo20643u() + m2;
                do {
                    list.add(Long.valueOf(this.f22094a.mo20648p()));
                } while (this.f22094a.mo20643u() < u2);
                return;
            default:
                throw zzfo.m19186f();
        }
        do {
            list.add(Long.valueOf(this.f22094a.mo20648p()));
            if (!this.f22094a.mo20644t()) {
                a = this.f22094a.mo20668a();
            } else {
                return;
            }
        } while (a == this.f22095b);
        this.f22097d = a;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3609gc
    /* renamed from: p */
    public final void mo20366p(List<Integer> list) throws IOException {
        int a;
        int a2;
        if (list instanceof C3559eg) {
            C3559eg egVar = (C3559eg) list;
            int i = this.f22095b & 7;
            if (i == 0) {
                do {
                    egVar.m20534d(this.f22094a.mo20647q());
                    if (!this.f22094a.mo20644t()) {
                        a2 = this.f22094a.mo20668a();
                    } else {
                        return;
                    }
                } while (a2 == this.f22095b);
                this.f22097d = a2;
            } else if (i == 2) {
                int u = this.f22094a.mo20643u() + this.f22094a.mo20651m();
                do {
                    egVar.m20534d(this.f22094a.mo20647q());
                } while (this.f22094a.mo20643u() < u);
                m20630d(u);
            } else {
                throw zzfo.m19186f();
            }
        } else {
            int i2 = this.f22095b & 7;
            if (i2 == 0) {
                do {
                    list.add(Integer.valueOf(this.f22094a.mo20647q()));
                    if (!this.f22094a.mo20644t()) {
                        a = this.f22094a.mo20668a();
                    } else {
                        return;
                    }
                } while (a == this.f22095b);
                this.f22097d = a;
            } else if (i2 == 2) {
                int u2 = this.f22094a.mo20643u() + this.f22094a.mo20651m();
                do {
                    list.add(Integer.valueOf(this.f22094a.mo20647q()));
                } while (this.f22094a.mo20643u() < u2);
                m20630d(u2);
            } else {
                throw zzfo.m19186f();
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3609gc
    /* renamed from: q */
    public final void mo20364q(List<Long> list) throws IOException {
        int a;
        int a2;
        if (list instanceof C3580fa) {
            C3580fa faVar = (C3580fa) list;
            int i = this.f22095b & 7;
            if (i == 0) {
                do {
                    faVar.mo20509a(this.f22094a.mo20646r());
                    if (!this.f22094a.mo20644t()) {
                        a2 = this.f22094a.mo20668a();
                    } else {
                        return;
                    }
                } while (a2 == this.f22095b);
                this.f22097d = a2;
            } else if (i == 2) {
                int u = this.f22094a.mo20643u() + this.f22094a.mo20651m();
                do {
                    faVar.mo20509a(this.f22094a.mo20646r());
                } while (this.f22094a.mo20643u() < u);
                m20630d(u);
            } else {
                throw zzfo.m19186f();
            }
        } else {
            int i2 = this.f22095b & 7;
            if (i2 == 0) {
                do {
                    list.add(Long.valueOf(this.f22094a.mo20646r()));
                    if (!this.f22094a.mo20644t()) {
                        a = this.f22094a.mo20668a();
                    } else {
                        return;
                    }
                } while (a == this.f22095b);
                this.f22097d = a;
            } else if (i2 == 2) {
                int u2 = this.f22094a.mo20643u() + this.f22094a.mo20651m();
                do {
                    list.add(Long.valueOf(this.f22094a.mo20646r()));
                } while (this.f22094a.mo20643u() < u2);
                m20630d(u2);
            } else {
                throw zzfo.m19186f();
            }
        }
    }

    /* renamed from: b */
    private static void m20633b(int i) throws IOException {
        if ((i & 7) != 0) {
            throw zzfo.m19185g();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.AbstractC3609gc
    /* renamed from: a */
    public final <K, V> void mo20398a(Map<K, V> map, C3583fd<K, V> fdVar, C3535dq dqVar) throws IOException {
        m20637a(2);
        int c = this.f22094a.mo20663c(this.f22094a.mo20651m());
        Object obj = fdVar.f22183b;
        Object obj2 = fdVar.f22185d;
        while (true) {
            try {
                int a = mo20402a();
                if (a != Integer.MAX_VALUE && !this.f22094a.mo20644t()) {
                    switch (a) {
                        case 1:
                            obj = m20635a(fdVar.f22182a, (Class<?>) null, (C3535dq) null);
                            break;
                        case 2:
                            obj2 = m20635a(fdVar.f22184c, fdVar.f22185d.getClass(), dqVar);
                            break;
                        default:
                            try {
                                if (!mo20393c()) {
                                    throw new zzfo("Unable to parse map entry.");
                                    break;
                                } else {
                                    break;
                                }
                            } catch (zzfn unused) {
                                if (mo20393c()) {
                                    break;
                                } else {
                                    throw new zzfo("Unable to parse map entry.");
                                }
                            }
                    }
                }
            } finally {
                this.f22094a.mo20661d(c);
            }
        }
        map.put(obj, obj2);
    }

    /* renamed from: a */
    private final Object m20635a(zzim zzimVar, Class<?> cls, C3535dq dqVar) throws IOException {
        switch (C3530dl.f22093a[zzimVar.ordinal()]) {
            case 1:
                return Boolean.valueOf(mo20377k());
            case 2:
                return mo20371n();
            case 3:
                return Double.valueOf(mo20391d());
            case 4:
                return Integer.valueOf(mo20367p());
            case 5:
                return Integer.valueOf(mo20379j());
            case 6:
                return Long.valueOf(mo20381i());
            case 7:
                return Float.valueOf(mo20389e());
            case 8:
                return Integer.valueOf(mo20383h());
            case 9:
                return Long.valueOf(mo20385g());
            case 10:
                m20637a(2);
                return m20631c(C3602fw.m20426a().m20425a((Class) cls), dqVar);
            case 11:
                return Integer.valueOf(mo20365q());
            case 12:
                return Long.valueOf(mo20363r());
            case 13:
                return Integer.valueOf(mo20362s());
            case 14:
                return Long.valueOf(mo20361t());
            case 15:
                return mo20373m();
            case 16:
                return Integer.valueOf(mo20369o());
            case 17:
                return Long.valueOf(mo20387f());
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    /* renamed from: c */
    private static void m20632c(int i) throws IOException {
        if ((i & 3) != 0) {
            throw zzfo.m19185g();
        }
    }

    /* renamed from: d */
    private final void m20630d(int i) throws IOException {
        if (this.f22094a.mo20643u() != i) {
            throw zzfo.m19191a();
        }
    }
}
