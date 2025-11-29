package tencent.p465o7;

import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.r2 */
/* loaded from: classes.dex */
public final class C3924r2 extends AbstractC3974u7 implements AbstractC4020x8 {
    private static final C3924r2 zza;
    private int zze;
    private int zzf;
    private AbstractC4047z7 zzg;
    private AbstractC4047z7 zzh;
    private boolean zzi;
    private boolean zzj;

    static {
        C3924r2 r2Var = new C3924r2();
        zza = r2Var;
        AbstractC3974u7.m5662p(C3924r2.class, r2Var);
    }

    public C3924r2() {
        C3736e9 e9Var = C3736e9.f15630d;
        this.zzg = e9Var;
        this.zzh = e9Var;
    }

    /* renamed from: A */
    public static /* synthetic */ void m5777A(C3924r2 r2Var, int i, C3685b3 b3Var) {
        AbstractC4047z7 z7Var = r2Var.zzg;
        if (!z7Var.mo5461e()) {
            r2Var.zzg = AbstractC3974u7.m5664n(z7Var);
        }
        r2Var.zzg.set(i, b3Var);
    }

    /* renamed from: B */
    public static /* synthetic */ void m5776B(C3924r2 r2Var, int i, C3954t2 t2Var) {
        AbstractC4047z7 z7Var = r2Var.zzh;
        if (!z7Var.mo5461e()) {
            r2Var.zzh = AbstractC3974u7.m5664n(z7Var);
        }
        r2Var.zzh.set(i, t2Var);
    }

    /* renamed from: C */
    public final boolean m5775C() {
        return (this.zze & 1) != 0;
    }

    @Override // tencent.p465o7.AbstractC3974u7
    /* renamed from: r */
    public final Object mo5488r(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C3751f9(zza, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001\u0005ဇ\u0002", new Object[]{"zze", "zzf", "zzg", C3685b3.class, "zzh", C3954t2.class, "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new C3924r2();
        }
        if (i2 == 4) {
            return new C3909q2(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* renamed from: s */
    public final int m5774s() {
        return this.zzf;
    }

    /* renamed from: t */
    public final int m5773t() {
        return this.zzh.size();
    }

    /* renamed from: u */
    public final int m5772u() {
        return this.zzg.size();
    }

    /* renamed from: w */
    public final C3954t2 m5770w(int i) {
        return (C3954t2) this.zzh.get(i);
    }

    /* renamed from: x */
    public final C3685b3 m5769x(int i) {
        return (C3685b3) this.zzg.get(i);
    }

    /* renamed from: y */
    public final List m5768y() {
        return this.zzh;
    }

    /* renamed from: z */
    public final List m5767z() {
        return this.zzg;
    }
}
