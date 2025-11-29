package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.dm */
/* loaded from: classes.dex */
public final class C3168dm implements AbstractC3246gc {

    /* renamed from: a */
    private final AbstractC3163dh f20068a;

    /* renamed from: b */
    private int f20069b;

    /* renamed from: c */
    private int f20070c;

    /* renamed from: d */
    private int f20071d = 0;

    /* renamed from: a */
    public static C3168dm m18051a(AbstractC3163dh dhVar) {
        if (dhVar.f20056c != null) {
            return dhVar.f20056c;
        }
        return new C3168dm(dhVar);
    }

    private C3168dm(AbstractC3163dh dhVar) {
        this.f20068a = (AbstractC3163dh) C3195ef.m17956a(dhVar, "input");
        this.f20068a.f20056c = this;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3246gc
    /* renamed from: a */
    public final int mo17817a() throws IOException {
        int i = this.f20071d;
        if (i != 0) {
            this.f20069b = i;
            this.f20071d = 0;
        } else {
            this.f20069b = this.f20068a.mo18083a();
        }
        int i2 = this.f20069b;
        if (i2 == 0 || i2 == this.f20070c) {
            return Integer.MAX_VALUE;
        }
        return i2 >>> 3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3246gc
    /* renamed from: b */
    public final int mo17812b() {
        return this.f20069b;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3246gc
    /* renamed from: c */
    public final boolean mo17808c() throws IOException {
        int i;
        if (this.f20068a.mo18059t() || (i = this.f20069b) == this.f20070c) {
            return false;
        }
        return this.f20068a.mo18080b(i);
    }

    /* renamed from: a */
    private final void m18052a(int i) throws IOException {
        if ((this.f20069b & 7) != i) {
            throw zzfo.m16601f();
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3246gc
    /* renamed from: d */
    public final double mo17806d() throws IOException {
        m18052a(1);
        return this.f20068a.mo18081b();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3246gc
    /* renamed from: e */
    public final float mo17804e() throws IOException {
        m18052a(5);
        return this.f20068a.mo18079c();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3246gc
    /* renamed from: f */
    public final long mo17802f() throws IOException {
        m18052a(0);
        return this.f20068a.mo18077d();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3246gc
    /* renamed from: g */
    public final long mo17800g() throws IOException {
        m18052a(0);
        return this.f20068a.mo18075e();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3246gc
    /* renamed from: h */
    public final int mo17798h() throws IOException {
        m18052a(0);
        return this.f20068a.mo18074f();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3246gc
    /* renamed from: i */
    public final long mo17796i() throws IOException {
        m18052a(1);
        return this.f20068a.mo18072g();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3246gc
    /* renamed from: j */
    public final int mo17794j() throws IOException {
        m18052a(5);
        return this.f20068a.mo18071h();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3246gc
    /* renamed from: k */
    public final boolean mo17792k() throws IOException {
        m18052a(0);
        return this.f20068a.mo18070i();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3246gc
    /* renamed from: l */
    public final String mo17790l() throws IOException {
        m18052a(2);
        return this.f20068a.mo18069j();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3246gc
    /* renamed from: m */
    public final String mo17788m() throws IOException {
        m18052a(2);
        return this.f20068a.mo18068k();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3246gc
    /* renamed from: a */
    public final <T> T mo17816a(AbstractC3245gb<T> gbVar, C3172dq dqVar) throws IOException {
        m18052a(2);
        return (T) m18046c(gbVar, dqVar);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3246gc
    /* renamed from: b */
    public final <T> T mo17811b(AbstractC3245gb<T> gbVar, C3172dq dqVar) throws IOException {
        m18052a(3);
        return (T) m18044d(gbVar, dqVar);
    }

    /* renamed from: c */
    private final <T> T m18046c(AbstractC3245gb<T> gbVar, C3172dq dqVar) throws IOException {
        int m = this.f20068a.mo18066m();
        if (this.f20068a.f20054a < this.f20068a.f20055b) {
            int c = this.f20068a.mo18078c(m);
            T a = gbVar.mo17827a();
            this.f20068a.f20054a++;
            gbVar.mo17825a(a, this, dqVar);
            gbVar.mo17819c(a);
            this.f20068a.mo18082a(0);
            AbstractC3163dh dhVar = this.f20068a;
            dhVar.f20054a--;
            this.f20068a.mo18076d(c);
            return a;
        }
        throw new zzfo("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
    }

    /* renamed from: d */
    private final <T> T m18044d(AbstractC3245gb<T> gbVar, C3172dq dqVar) throws IOException {
        int i = this.f20070c;
        this.f20070c = ((this.f20069b >>> 3) << 3) | 4;
        try {
            T a = gbVar.mo17827a();
            gbVar.mo17825a(a, this, dqVar);
            gbVar.mo17819c(a);
            if (this.f20069b == this.f20070c) {
                return a;
            }
            throw zzfo.m16600g();
        } finally {
            this.f20070c = i;
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3246gc
    /* renamed from: n */
    public final zzdu mo17786n() throws IOException {
        m18052a(2);
        return this.f20068a.mo18067l();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3246gc
    /* renamed from: o */
    public final int mo17784o() throws IOException {
        m18052a(0);
        return this.f20068a.mo18066m();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3246gc
    /* renamed from: p */
    public final int mo17782p() throws IOException {
        m18052a(0);
        return this.f20068a.mo18065n();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3246gc
    /* renamed from: q */
    public final int mo17780q() throws IOException {
        m18052a(5);
        return this.f20068a.mo18064o();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3246gc
    /* renamed from: r */
    public final long mo17778r() throws IOException {
        m18052a(1);
        return this.f20068a.mo18063p();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3246gc
    /* renamed from: s */
    public final int mo17777s() throws IOException {
        m18052a(0);
        return this.f20068a.mo18062q();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3246gc
    /* renamed from: t */
    public final long mo17776t() throws IOException {
        m18052a(0);
        return this.f20068a.mo18061r();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3246gc
    /* renamed from: a */
    public final void mo17815a(List<Double> list) throws IOException {
        int a;
        int a2;
        if (list instanceof C3170do) {
            C3170do doVar = (C3170do) list;
            switch (this.f20069b & 7) {
                case 1:
                    break;
                case 2:
                    int m = this.f20068a.mo18066m();
                    m18048b(m);
                    int u = this.f20068a.mo18058u() + m;
                    do {
                        doVar.m18043a(this.f20068a.mo18081b());
                    } while (this.f20068a.mo18058u() < u);
                    return;
                default:
                    throw zzfo.m16601f();
            }
            do {
                doVar.m18043a(this.f20068a.mo18081b());
                if (!this.f20068a.mo18059t()) {
                    a2 = this.f20068a.mo18083a();
                } else {
                    return;
                }
            } while (a2 == this.f20069b);
            this.f20071d = a2;
            return;
        }
        switch (this.f20069b & 7) {
            case 1:
                break;
            case 2:
                int m2 = this.f20068a.mo18066m();
                m18048b(m2);
                int u2 = this.f20068a.mo18058u() + m2;
                do {
                    list.add(Double.valueOf(this.f20068a.mo18081b()));
                } while (this.f20068a.mo18058u() < u2);
                return;
            default:
                throw zzfo.m16601f();
        }
        do {
            list.add(Double.valueOf(this.f20068a.mo18081b()));
            if (!this.f20068a.mo18059t()) {
                a = this.f20068a.mo18083a();
            } else {
                return;
            }
        } while (a == this.f20069b);
        this.f20071d = a;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3246gc
    /* renamed from: b */
    public final void mo17810b(List<Float> list) throws IOException {
        int a;
        int a2;
        if (list instanceof C3186ec) {
            C3186ec ecVar = (C3186ec) list;
            int i = this.f20069b & 7;
            if (i == 2) {
                int m = this.f20068a.mo18066m();
                m18047c(m);
                int u = this.f20068a.mo18058u() + m;
                do {
                    ecVar.m18000a(this.f20068a.mo18079c());
                } while (this.f20068a.mo18058u() < u);
            } else if (i == 5) {
                do {
                    ecVar.m18000a(this.f20068a.mo18079c());
                    if (!this.f20068a.mo18059t()) {
                        a2 = this.f20068a.mo18083a();
                    } else {
                        return;
                    }
                } while (a2 == this.f20069b);
                this.f20071d = a2;
            } else {
                throw zzfo.m16601f();
            }
        } else {
            int i2 = this.f20069b & 7;
            if (i2 == 2) {
                int m2 = this.f20068a.mo18066m();
                m18047c(m2);
                int u2 = this.f20068a.mo18058u() + m2;
                do {
                    list.add(Float.valueOf(this.f20068a.mo18079c()));
                } while (this.f20068a.mo18058u() < u2);
            } else if (i2 == 5) {
                do {
                    list.add(Float.valueOf(this.f20068a.mo18079c()));
                    if (!this.f20068a.mo18059t()) {
                        a = this.f20068a.mo18083a();
                    } else {
                        return;
                    }
                } while (a == this.f20069b);
                this.f20071d = a;
            } else {
                throw zzfo.m16601f();
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3246gc
    /* renamed from: c */
    public final void mo17807c(List<Long> list) throws IOException {
        int a;
        int a2;
        if (list instanceof C3217fa) {
            C3217fa faVar = (C3217fa) list;
            int i = this.f20069b & 7;
            if (i == 0) {
                do {
                    faVar.mo17924a(this.f20068a.mo18077d());
                    if (!this.f20068a.mo18059t()) {
                        a2 = this.f20068a.mo18083a();
                    } else {
                        return;
                    }
                } while (a2 == this.f20069b);
                this.f20071d = a2;
            } else if (i == 2) {
                int u = this.f20068a.mo18058u() + this.f20068a.mo18066m();
                do {
                    faVar.mo17924a(this.f20068a.mo18077d());
                } while (this.f20068a.mo18058u() < u);
                m18045d(u);
            } else {
                throw zzfo.m16601f();
            }
        } else {
            int i2 = this.f20069b & 7;
            if (i2 == 0) {
                do {
                    list.add(Long.valueOf(this.f20068a.mo18077d()));
                    if (!this.f20068a.mo18059t()) {
                        a = this.f20068a.mo18083a();
                    } else {
                        return;
                    }
                } while (a == this.f20069b);
                this.f20071d = a;
            } else if (i2 == 2) {
                int u2 = this.f20068a.mo18058u() + this.f20068a.mo18066m();
                do {
                    list.add(Long.valueOf(this.f20068a.mo18077d()));
                } while (this.f20068a.mo18058u() < u2);
                m18045d(u2);
            } else {
                throw zzfo.m16601f();
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3246gc
    /* renamed from: d */
    public final void mo17805d(List<Long> list) throws IOException {
        int a;
        int a2;
        if (list instanceof C3217fa) {
            C3217fa faVar = (C3217fa) list;
            int i = this.f20069b & 7;
            if (i == 0) {
                do {
                    faVar.mo17924a(this.f20068a.mo18075e());
                    if (!this.f20068a.mo18059t()) {
                        a2 = this.f20068a.mo18083a();
                    } else {
                        return;
                    }
                } while (a2 == this.f20069b);
                this.f20071d = a2;
            } else if (i == 2) {
                int u = this.f20068a.mo18058u() + this.f20068a.mo18066m();
                do {
                    faVar.mo17924a(this.f20068a.mo18075e());
                } while (this.f20068a.mo18058u() < u);
                m18045d(u);
            } else {
                throw zzfo.m16601f();
            }
        } else {
            int i2 = this.f20069b & 7;
            if (i2 == 0) {
                do {
                    list.add(Long.valueOf(this.f20068a.mo18075e()));
                    if (!this.f20068a.mo18059t()) {
                        a = this.f20068a.mo18083a();
                    } else {
                        return;
                    }
                } while (a == this.f20069b);
                this.f20071d = a;
            } else if (i2 == 2) {
                int u2 = this.f20068a.mo18058u() + this.f20068a.mo18066m();
                do {
                    list.add(Long.valueOf(this.f20068a.mo18075e()));
                } while (this.f20068a.mo18058u() < u2);
                m18045d(u2);
            } else {
                throw zzfo.m16601f();
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3246gc
    /* renamed from: e */
    public final void mo17803e(List<Integer> list) throws IOException {
        int a;
        int a2;
        if (list instanceof C3196eg) {
            C3196eg egVar = (C3196eg) list;
            int i = this.f20069b & 7;
            if (i == 0) {
                do {
                    egVar.m17949d(this.f20068a.mo18074f());
                    if (!this.f20068a.mo18059t()) {
                        a2 = this.f20068a.mo18083a();
                    } else {
                        return;
                    }
                } while (a2 == this.f20069b);
                this.f20071d = a2;
            } else if (i == 2) {
                int u = this.f20068a.mo18058u() + this.f20068a.mo18066m();
                do {
                    egVar.m17949d(this.f20068a.mo18074f());
                } while (this.f20068a.mo18058u() < u);
                m18045d(u);
            } else {
                throw zzfo.m16601f();
            }
        } else {
            int i2 = this.f20069b & 7;
            if (i2 == 0) {
                do {
                    list.add(Integer.valueOf(this.f20068a.mo18074f()));
                    if (!this.f20068a.mo18059t()) {
                        a = this.f20068a.mo18083a();
                    } else {
                        return;
                    }
                } while (a == this.f20069b);
                this.f20071d = a;
            } else if (i2 == 2) {
                int u2 = this.f20068a.mo18058u() + this.f20068a.mo18066m();
                do {
                    list.add(Integer.valueOf(this.f20068a.mo18074f()));
                } while (this.f20068a.mo18058u() < u2);
                m18045d(u2);
            } else {
                throw zzfo.m16601f();
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3246gc
    /* renamed from: f */
    public final void mo17801f(List<Long> list) throws IOException {
        int a;
        int a2;
        if (list instanceof C3217fa) {
            C3217fa faVar = (C3217fa) list;
            switch (this.f20069b & 7) {
                case 1:
                    break;
                case 2:
                    int m = this.f20068a.mo18066m();
                    m18048b(m);
                    int u = this.f20068a.mo18058u() + m;
                    do {
                        faVar.mo17924a(this.f20068a.mo18072g());
                    } while (this.f20068a.mo18058u() < u);
                    return;
                default:
                    throw zzfo.m16601f();
            }
            do {
                faVar.mo17924a(this.f20068a.mo18072g());
                if (!this.f20068a.mo18059t()) {
                    a2 = this.f20068a.mo18083a();
                } else {
                    return;
                }
            } while (a2 == this.f20069b);
            this.f20071d = a2;
            return;
        }
        switch (this.f20069b & 7) {
            case 1:
                break;
            case 2:
                int m2 = this.f20068a.mo18066m();
                m18048b(m2);
                int u2 = this.f20068a.mo18058u() + m2;
                do {
                    list.add(Long.valueOf(this.f20068a.mo18072g()));
                } while (this.f20068a.mo18058u() < u2);
                return;
            default:
                throw zzfo.m16601f();
        }
        do {
            list.add(Long.valueOf(this.f20068a.mo18072g()));
            if (!this.f20068a.mo18059t()) {
                a = this.f20068a.mo18083a();
            } else {
                return;
            }
        } while (a == this.f20069b);
        this.f20071d = a;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3246gc
    /* renamed from: g */
    public final void mo17799g(List<Integer> list) throws IOException {
        int a;
        int a2;
        if (list instanceof C3196eg) {
            C3196eg egVar = (C3196eg) list;
            int i = this.f20069b & 7;
            if (i == 2) {
                int m = this.f20068a.mo18066m();
                m18047c(m);
                int u = this.f20068a.mo18058u() + m;
                do {
                    egVar.m17949d(this.f20068a.mo18071h());
                } while (this.f20068a.mo18058u() < u);
            } else if (i == 5) {
                do {
                    egVar.m17949d(this.f20068a.mo18071h());
                    if (!this.f20068a.mo18059t()) {
                        a2 = this.f20068a.mo18083a();
                    } else {
                        return;
                    }
                } while (a2 == this.f20069b);
                this.f20071d = a2;
            } else {
                throw zzfo.m16601f();
            }
        } else {
            int i2 = this.f20069b & 7;
            if (i2 == 2) {
                int m2 = this.f20068a.mo18066m();
                m18047c(m2);
                int u2 = this.f20068a.mo18058u() + m2;
                do {
                    list.add(Integer.valueOf(this.f20068a.mo18071h()));
                } while (this.f20068a.mo18058u() < u2);
            } else if (i2 == 5) {
                do {
                    list.add(Integer.valueOf(this.f20068a.mo18071h()));
                    if (!this.f20068a.mo18059t()) {
                        a = this.f20068a.mo18083a();
                    } else {
                        return;
                    }
                } while (a == this.f20069b);
                this.f20071d = a;
            } else {
                throw zzfo.m16601f();
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3246gc
    /* renamed from: h */
    public final void mo17797h(List<Boolean> list) throws IOException {
        int a;
        int a2;
        if (list instanceof C3148ct) {
            C3148ct ctVar = (C3148ct) list;
            int i = this.f20069b & 7;
            if (i == 0) {
                do {
                    ctVar.m18096a(this.f20068a.mo18070i());
                    if (!this.f20068a.mo18059t()) {
                        a2 = this.f20068a.mo18083a();
                    } else {
                        return;
                    }
                } while (a2 == this.f20069b);
                this.f20071d = a2;
            } else if (i == 2) {
                int u = this.f20068a.mo18058u() + this.f20068a.mo18066m();
                do {
                    ctVar.m18096a(this.f20068a.mo18070i());
                } while (this.f20068a.mo18058u() < u);
                m18045d(u);
            } else {
                throw zzfo.m16601f();
            }
        } else {
            int i2 = this.f20069b & 7;
            if (i2 == 0) {
                do {
                    list.add(Boolean.valueOf(this.f20068a.mo18070i()));
                    if (!this.f20068a.mo18059t()) {
                        a = this.f20068a.mo18083a();
                    } else {
                        return;
                    }
                } while (a == this.f20069b);
                this.f20071d = a;
            } else if (i2 == 2) {
                int u2 = this.f20068a.mo18058u() + this.f20068a.mo18066m();
                do {
                    list.add(Boolean.valueOf(this.f20068a.mo18070i()));
                } while (this.f20068a.mo18058u() < u2);
                m18045d(u2);
            } else {
                throw zzfo.m16601f();
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3246gc
    /* renamed from: i */
    public final void mo17795i(List<String> list) throws IOException {
        m18049a(list, false);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3246gc
    /* renamed from: j */
    public final void mo17793j(List<String> list) throws IOException {
        m18049a(list, true);
    }

    /* renamed from: a */
    private final void m18049a(List<String> list, boolean z) throws IOException {
        int a;
        int a2;
        if ((this.f20069b & 7) != 2) {
            throw zzfo.m16601f();
        } else if (!(list instanceof AbstractC3208es) || z) {
            do {
                list.add(z ? mo17788m() : mo17790l());
                if (!this.f20068a.mo18059t()) {
                    a = this.f20068a.mo18083a();
                } else {
                    return;
                }
            } while (a == this.f20069b);
            this.f20071d = a;
        } else {
            AbstractC3208es esVar = (AbstractC3208es) list;
            do {
                esVar.mo17658a(mo17786n());
                if (!this.f20068a.mo18059t()) {
                    a2 = this.f20068a.mo18083a();
                } else {
                    return;
                }
            } while (a2 == this.f20069b);
            this.f20071d = a2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.AbstractC3246gc
    /* renamed from: a */
    public final <T> void mo17814a(List<T> list, AbstractC3245gb<T> gbVar, C3172dq dqVar) throws IOException {
        int a;
        int i = this.f20069b;
        if ((i & 7) == 2) {
            do {
                list.add(m18046c(gbVar, dqVar));
                if (!this.f20068a.mo18059t() && this.f20071d == 0) {
                    a = this.f20068a.mo18083a();
                } else {
                    return;
                }
            } while (a == i);
            this.f20071d = a;
            return;
        }
        throw zzfo.m16601f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.AbstractC3246gc
    /* renamed from: b */
    public final <T> void mo17809b(List<T> list, AbstractC3245gb<T> gbVar, C3172dq dqVar) throws IOException {
        int a;
        int i = this.f20069b;
        if ((i & 7) == 3) {
            do {
                list.add(m18044d(gbVar, dqVar));
                if (!this.f20068a.mo18059t() && this.f20071d == 0) {
                    a = this.f20068a.mo18083a();
                } else {
                    return;
                }
            } while (a == i);
            this.f20071d = a;
            return;
        }
        throw zzfo.m16601f();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3246gc
    /* renamed from: k */
    public final void mo17791k(List<zzdu> list) throws IOException {
        int a;
        if ((this.f20069b & 7) == 2) {
            do {
                list.add(mo17786n());
                if (!this.f20068a.mo18059t()) {
                    a = this.f20068a.mo18083a();
                } else {
                    return;
                }
            } while (a == this.f20069b);
            this.f20071d = a;
            return;
        }
        throw zzfo.m16601f();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3246gc
    /* renamed from: l */
    public final void mo17789l(List<Integer> list) throws IOException {
        int a;
        int a2;
        if (list instanceof C3196eg) {
            C3196eg egVar = (C3196eg) list;
            int i = this.f20069b & 7;
            if (i == 0) {
                do {
                    egVar.m17949d(this.f20068a.mo18066m());
                    if (!this.f20068a.mo18059t()) {
                        a2 = this.f20068a.mo18083a();
                    } else {
                        return;
                    }
                } while (a2 == this.f20069b);
                this.f20071d = a2;
            } else if (i == 2) {
                int u = this.f20068a.mo18058u() + this.f20068a.mo18066m();
                do {
                    egVar.m17949d(this.f20068a.mo18066m());
                } while (this.f20068a.mo18058u() < u);
                m18045d(u);
            } else {
                throw zzfo.m16601f();
            }
        } else {
            int i2 = this.f20069b & 7;
            if (i2 == 0) {
                do {
                    list.add(Integer.valueOf(this.f20068a.mo18066m()));
                    if (!this.f20068a.mo18059t()) {
                        a = this.f20068a.mo18083a();
                    } else {
                        return;
                    }
                } while (a == this.f20069b);
                this.f20071d = a;
            } else if (i2 == 2) {
                int u2 = this.f20068a.mo18058u() + this.f20068a.mo18066m();
                do {
                    list.add(Integer.valueOf(this.f20068a.mo18066m()));
                } while (this.f20068a.mo18058u() < u2);
                m18045d(u2);
            } else {
                throw zzfo.m16601f();
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3246gc
    /* renamed from: m */
    public final void mo17787m(List<Integer> list) throws IOException {
        int a;
        int a2;
        if (list instanceof C3196eg) {
            C3196eg egVar = (C3196eg) list;
            int i = this.f20069b & 7;
            if (i == 0) {
                do {
                    egVar.m17949d(this.f20068a.mo18065n());
                    if (!this.f20068a.mo18059t()) {
                        a2 = this.f20068a.mo18083a();
                    } else {
                        return;
                    }
                } while (a2 == this.f20069b);
                this.f20071d = a2;
            } else if (i == 2) {
                int u = this.f20068a.mo18058u() + this.f20068a.mo18066m();
                do {
                    egVar.m17949d(this.f20068a.mo18065n());
                } while (this.f20068a.mo18058u() < u);
                m18045d(u);
            } else {
                throw zzfo.m16601f();
            }
        } else {
            int i2 = this.f20069b & 7;
            if (i2 == 0) {
                do {
                    list.add(Integer.valueOf(this.f20068a.mo18065n()));
                    if (!this.f20068a.mo18059t()) {
                        a = this.f20068a.mo18083a();
                    } else {
                        return;
                    }
                } while (a == this.f20069b);
                this.f20071d = a;
            } else if (i2 == 2) {
                int u2 = this.f20068a.mo18058u() + this.f20068a.mo18066m();
                do {
                    list.add(Integer.valueOf(this.f20068a.mo18065n()));
                } while (this.f20068a.mo18058u() < u2);
                m18045d(u2);
            } else {
                throw zzfo.m16601f();
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3246gc
    /* renamed from: n */
    public final void mo17785n(List<Integer> list) throws IOException {
        int a;
        int a2;
        if (list instanceof C3196eg) {
            C3196eg egVar = (C3196eg) list;
            int i = this.f20069b & 7;
            if (i == 2) {
                int m = this.f20068a.mo18066m();
                m18047c(m);
                int u = this.f20068a.mo18058u() + m;
                do {
                    egVar.m17949d(this.f20068a.mo18064o());
                } while (this.f20068a.mo18058u() < u);
            } else if (i == 5) {
                do {
                    egVar.m17949d(this.f20068a.mo18064o());
                    if (!this.f20068a.mo18059t()) {
                        a2 = this.f20068a.mo18083a();
                    } else {
                        return;
                    }
                } while (a2 == this.f20069b);
                this.f20071d = a2;
            } else {
                throw zzfo.m16601f();
            }
        } else {
            int i2 = this.f20069b & 7;
            if (i2 == 2) {
                int m2 = this.f20068a.mo18066m();
                m18047c(m2);
                int u2 = this.f20068a.mo18058u() + m2;
                do {
                    list.add(Integer.valueOf(this.f20068a.mo18064o()));
                } while (this.f20068a.mo18058u() < u2);
            } else if (i2 == 5) {
                do {
                    list.add(Integer.valueOf(this.f20068a.mo18064o()));
                    if (!this.f20068a.mo18059t()) {
                        a = this.f20068a.mo18083a();
                    } else {
                        return;
                    }
                } while (a == this.f20069b);
                this.f20071d = a;
            } else {
                throw zzfo.m16601f();
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3246gc
    /* renamed from: o */
    public final void mo17783o(List<Long> list) throws IOException {
        int a;
        int a2;
        if (list instanceof C3217fa) {
            C3217fa faVar = (C3217fa) list;
            switch (this.f20069b & 7) {
                case 1:
                    break;
                case 2:
                    int m = this.f20068a.mo18066m();
                    m18048b(m);
                    int u = this.f20068a.mo18058u() + m;
                    do {
                        faVar.mo17924a(this.f20068a.mo18063p());
                    } while (this.f20068a.mo18058u() < u);
                    return;
                default:
                    throw zzfo.m16601f();
            }
            do {
                faVar.mo17924a(this.f20068a.mo18063p());
                if (!this.f20068a.mo18059t()) {
                    a2 = this.f20068a.mo18083a();
                } else {
                    return;
                }
            } while (a2 == this.f20069b);
            this.f20071d = a2;
            return;
        }
        switch (this.f20069b & 7) {
            case 1:
                break;
            case 2:
                int m2 = this.f20068a.mo18066m();
                m18048b(m2);
                int u2 = this.f20068a.mo18058u() + m2;
                do {
                    list.add(Long.valueOf(this.f20068a.mo18063p()));
                } while (this.f20068a.mo18058u() < u2);
                return;
            default:
                throw zzfo.m16601f();
        }
        do {
            list.add(Long.valueOf(this.f20068a.mo18063p()));
            if (!this.f20068a.mo18059t()) {
                a = this.f20068a.mo18083a();
            } else {
                return;
            }
        } while (a == this.f20069b);
        this.f20071d = a;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3246gc
    /* renamed from: p */
    public final void mo17781p(List<Integer> list) throws IOException {
        int a;
        int a2;
        if (list instanceof C3196eg) {
            C3196eg egVar = (C3196eg) list;
            int i = this.f20069b & 7;
            if (i == 0) {
                do {
                    egVar.m17949d(this.f20068a.mo18062q());
                    if (!this.f20068a.mo18059t()) {
                        a2 = this.f20068a.mo18083a();
                    } else {
                        return;
                    }
                } while (a2 == this.f20069b);
                this.f20071d = a2;
            } else if (i == 2) {
                int u = this.f20068a.mo18058u() + this.f20068a.mo18066m();
                do {
                    egVar.m17949d(this.f20068a.mo18062q());
                } while (this.f20068a.mo18058u() < u);
                m18045d(u);
            } else {
                throw zzfo.m16601f();
            }
        } else {
            int i2 = this.f20069b & 7;
            if (i2 == 0) {
                do {
                    list.add(Integer.valueOf(this.f20068a.mo18062q()));
                    if (!this.f20068a.mo18059t()) {
                        a = this.f20068a.mo18083a();
                    } else {
                        return;
                    }
                } while (a == this.f20069b);
                this.f20071d = a;
            } else if (i2 == 2) {
                int u2 = this.f20068a.mo18058u() + this.f20068a.mo18066m();
                do {
                    list.add(Integer.valueOf(this.f20068a.mo18062q()));
                } while (this.f20068a.mo18058u() < u2);
                m18045d(u2);
            } else {
                throw zzfo.m16601f();
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3246gc
    /* renamed from: q */
    public final void mo17779q(List<Long> list) throws IOException {
        int a;
        int a2;
        if (list instanceof C3217fa) {
            C3217fa faVar = (C3217fa) list;
            int i = this.f20069b & 7;
            if (i == 0) {
                do {
                    faVar.mo17924a(this.f20068a.mo18061r());
                    if (!this.f20068a.mo18059t()) {
                        a2 = this.f20068a.mo18083a();
                    } else {
                        return;
                    }
                } while (a2 == this.f20069b);
                this.f20071d = a2;
            } else if (i == 2) {
                int u = this.f20068a.mo18058u() + this.f20068a.mo18066m();
                do {
                    faVar.mo17924a(this.f20068a.mo18061r());
                } while (this.f20068a.mo18058u() < u);
                m18045d(u);
            } else {
                throw zzfo.m16601f();
            }
        } else {
            int i2 = this.f20069b & 7;
            if (i2 == 0) {
                do {
                    list.add(Long.valueOf(this.f20068a.mo18061r()));
                    if (!this.f20068a.mo18059t()) {
                        a = this.f20068a.mo18083a();
                    } else {
                        return;
                    }
                } while (a == this.f20069b);
                this.f20071d = a;
            } else if (i2 == 2) {
                int u2 = this.f20068a.mo18058u() + this.f20068a.mo18066m();
                do {
                    list.add(Long.valueOf(this.f20068a.mo18061r()));
                } while (this.f20068a.mo18058u() < u2);
                m18045d(u2);
            } else {
                throw zzfo.m16601f();
            }
        }
    }

    /* renamed from: b */
    private static void m18048b(int i) throws IOException {
        if ((i & 7) != 0) {
            throw zzfo.m16600g();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.AbstractC3246gc
    /* renamed from: a */
    public final <K, V> void mo17813a(Map<K, V> map, C3220fd<K, V> fdVar, C3172dq dqVar) throws IOException {
        m18052a(2);
        int c = this.f20068a.mo18078c(this.f20068a.mo18066m());
        Object obj = fdVar.f20157b;
        Object obj2 = fdVar.f20159d;
        while (true) {
            try {
                int a = mo17817a();
                if (a != Integer.MAX_VALUE && !this.f20068a.mo18059t()) {
                    switch (a) {
                        case 1:
                            obj = m18050a(fdVar.f20156a, (Class<?>) null, (C3172dq) null);
                            break;
                        case 2:
                            obj2 = m18050a(fdVar.f20158c, fdVar.f20159d.getClass(), dqVar);
                            break;
                        default:
                            try {
                                if (!mo17808c()) {
                                    throw new zzfo("Unable to parse map entry.");
                                    break;
                                } else {
                                    break;
                                }
                            } catch (zzfn unused) {
                                if (mo17808c()) {
                                    break;
                                } else {
                                    throw new zzfo("Unable to parse map entry.");
                                }
                            }
                    }
                }
            } finally {
                this.f20068a.mo18076d(c);
            }
        }
        map.put(obj, obj2);
    }

    /* renamed from: a */
    private final Object m18050a(zzim zzimVar, Class<?> cls, C3172dq dqVar) throws IOException {
        switch (C3167dl.f20067a[zzimVar.ordinal()]) {
            case 1:
                return Boolean.valueOf(mo17792k());
            case 2:
                return mo17786n();
            case 3:
                return Double.valueOf(mo17806d());
            case 4:
                return Integer.valueOf(mo17782p());
            case 5:
                return Integer.valueOf(mo17794j());
            case 6:
                return Long.valueOf(mo17796i());
            case 7:
                return Float.valueOf(mo17804e());
            case 8:
                return Integer.valueOf(mo17798h());
            case 9:
                return Long.valueOf(mo17800g());
            case 10:
                m18052a(2);
                return m18046c(C3239fw.m17841a().m17840a((Class) cls), dqVar);
            case 11:
                return Integer.valueOf(mo17780q());
            case 12:
                return Long.valueOf(mo17778r());
            case 13:
                return Integer.valueOf(mo17777s());
            case 14:
                return Long.valueOf(mo17776t());
            case 15:
                return mo17788m();
            case 16:
                return Integer.valueOf(mo17784o());
            case 17:
                return Long.valueOf(mo17802f());
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    /* renamed from: c */
    private static void m18047c(int i) throws IOException {
        if ((i & 3) != 0) {
            throw zzfo.m16600g();
        }
    }

    /* renamed from: d */
    private final void m18045d(int i) throws IOException {
        if (this.f20068a.mo18058u() != i) {
            throw zzfo.m16606a();
        }
    }
}
