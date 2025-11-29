package tencent.p465o7;

import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.r4 */
/* loaded from: classes.dex */
public final class C3926r4 extends AbstractC3974u7 implements AbstractC4020x8 {
    private static final C3926r4 zza;
    private AbstractC4033y7 zze;
    private AbstractC4033y7 zzf;
    private AbstractC4047z7 zzg;
    private AbstractC4047z7 zzh;

    static {
        C3926r4 r4Var = new C3926r4();
        zza = r4Var;
        AbstractC3974u7.m5662p(C3926r4.class, r4Var);
    }

    public C3926r4() {
        C3825k8 k8Var = C3825k8.f15748d;
        this.zze = k8Var;
        this.zzf = k8Var;
        C3736e9 e9Var = C3736e9.f15630d;
        this.zzg = e9Var;
        this.zzh = e9Var;
    }

    /* renamed from: F */
    public static void m5758F(C3926r4 r4Var, Iterable iterable) {
        AbstractC4033y7 y7Var = r4Var.zze;
        if (!((AbstractC3853m6) y7Var).f15883a) {
            r4Var.zze = AbstractC3974u7.m5665m(y7Var);
        }
        AbstractC3838l6.m5992g(iterable, r4Var.zze);
    }

    /* renamed from: G */
    public static void m5757G(C3926r4 r4Var) {
        r4Var.zze = C3825k8.f15748d;
    }

    /* renamed from: H */
    public static void m5756H(C3926r4 r4Var, Iterable iterable) {
        AbstractC4033y7 y7Var = r4Var.zzf;
        if (!((AbstractC3853m6) y7Var).f15883a) {
            r4Var.zzf = AbstractC3974u7.m5665m(y7Var);
        }
        AbstractC3838l6.m5992g(iterable, r4Var.zzf);
    }

    /* renamed from: I */
    public static void m5755I(C3926r4 r4Var) {
        r4Var.zzf = C3825k8.f15748d;
    }

    /* renamed from: J */
    public static void m5754J(C3926r4 r4Var, Iterable iterable) {
        AbstractC4047z7 z7Var = r4Var.zzg;
        if (!z7Var.mo5461e()) {
            r4Var.zzg = AbstractC3974u7.m5664n(z7Var);
        }
        AbstractC3838l6.m5992g(iterable, r4Var.zzg);
    }

    /* renamed from: K */
    public static void m5753K(C3926r4 r4Var, int i) {
        AbstractC4047z7 z7Var = r4Var.zzg;
        if (!z7Var.mo5461e()) {
            r4Var.zzg = AbstractC3974u7.m5664n(z7Var);
        }
        r4Var.zzg.remove(i);
    }

    /* renamed from: L */
    public static void m5752L(C3926r4 r4Var, Iterable iterable) {
        AbstractC4047z7 z7Var = r4Var.zzh;
        if (!z7Var.mo5461e()) {
            r4Var.zzh = AbstractC3974u7.m5664n(z7Var);
        }
        AbstractC3838l6.m5992g(iterable, r4Var.zzh);
    }

    /* renamed from: M */
    public static void m5751M(C3926r4 r4Var, int i) {
        AbstractC4047z7 z7Var = r4Var.zzh;
        if (!z7Var.mo5461e()) {
            r4Var.zzh = AbstractC3974u7.m5664n(z7Var);
        }
        r4Var.zzh.remove(i);
    }

    /* renamed from: x */
    public static C3911q4 m5745x() {
        return (C3911q4) zza.m5668j();
    }

    /* renamed from: z */
    public static C3926r4 m5743z() {
        return zza;
    }

    /* renamed from: A */
    public final C3956t4 m5763A(int i) {
        return (C3956t4) this.zzh.get(i);
    }

    /* renamed from: B */
    public final List m5762B() {
        return this.zzg;
    }

    /* renamed from: C */
    public final List m5761C() {
        return this.zzf;
    }

    /* renamed from: D */
    public final List m5760D() {
        return this.zzh;
    }

    /* renamed from: E */
    public final List m5759E() {
        return this.zze;
    }

    @Override // tencent.p465o7.AbstractC3974u7
    /* renamed from: r */
    public final Object mo5488r(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C3751f9(zza, "\u0001\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u0015\u0002\u0015\u0003\u001b\u0004\u001b", new Object[]{"zze", "zzf", "zzg", C4043z3.class, "zzh", C3956t4.class});
        }
        if (i2 == 3) {
            return new C3926r4();
        }
        if (i2 == 4) {
            return new C3911q4(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* renamed from: s */
    public final int m5750s() {
        return this.zzg.size();
    }

    /* renamed from: t */
    public final int m5749t() {
        return ((C3825k8) this.zzf).size();
    }

    /* renamed from: u */
    public final int m5748u() {
        return this.zzh.size();
    }

    /* renamed from: v */
    public final int m5747v() {
        return ((C3825k8) this.zze).size();
    }

    /* renamed from: w */
    public final C4043z3 m5746w(int i) {
        return (C4043z3) this.zzg.get(i);
    }
}
