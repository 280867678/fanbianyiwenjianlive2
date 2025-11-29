package tencent.p465o7;

import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.t2 */
/* loaded from: classes.dex */
public final class C3954t2 extends AbstractC3974u7 implements AbstractC4020x8 {
    private static final C3954t2 zza;
    private int zze;
    private int zzf;
    private String zzg = "";
    private AbstractC4047z7 zzh = C3736e9.f15630d;
    private boolean zzi;
    private C4042z2 zzj;
    private boolean zzk;
    private boolean zzl;
    private boolean zzm;

    static {
        C3954t2 t2Var = new C3954t2();
        zza = t2Var;
        AbstractC3974u7.m5662p(C3954t2.class, t2Var);
    }

    /* renamed from: A */
    public static /* synthetic */ void m5712A(C3954t2 t2Var, String str) {
        t2Var.zze |= 2;
        t2Var.zzg = str;
    }

    /* renamed from: B */
    public static /* synthetic */ void m5711B(C3954t2 t2Var, int i, C3984v2 v2Var) {
        v2Var.getClass();
        AbstractC4047z7 z7Var = t2Var.zzh;
        if (!z7Var.mo5461e()) {
            t2Var.zzh = AbstractC3974u7.m5664n(z7Var);
        }
        t2Var.zzh.set(i, v2Var);
    }

    /* renamed from: u */
    public static C3939s2 m5702u() {
        return (C3939s2) zza.m5668j();
    }

    /* renamed from: C */
    public final boolean m5710C() {
        return this.zzk;
    }

    /* renamed from: D */
    public final boolean m5709D() {
        return this.zzl;
    }

    /* renamed from: E */
    public final boolean m5708E() {
        return this.zzm;
    }

    /* renamed from: F */
    public final boolean m5707F() {
        return (this.zze & 8) != 0;
    }

    /* renamed from: G */
    public final boolean m5706G() {
        return (this.zze & 1) != 0;
    }

    /* renamed from: H */
    public final boolean m5705H() {
        return (this.zze & 64) != 0;
    }

    @Override // tencent.p465o7.AbstractC3974u7
    /* renamed from: r */
    public final Object mo5488r(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C3751f9(zza, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u001b\u0004ဇ\u0002\u0005ဉ\u0003\u0006ဇ\u0004\u0007ဇ\u0005\bဇ\u0006", new Object[]{"zze", "zzf", "zzg", "zzh", C3984v2.class, "zzi", "zzj", "zzk", "zzl", "zzm"});
        }
        if (i2 == 3) {
            return new C3954t2();
        }
        if (i2 == 4) {
            return new C3939s2(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* renamed from: s */
    public final int m5704s() {
        return this.zzh.size();
    }

    /* renamed from: t */
    public final int m5703t() {
        return this.zzf;
    }

    /* renamed from: w */
    public final C3984v2 m5700w(int i) {
        return (C3984v2) this.zzh.get(i);
    }

    /* renamed from: x */
    public final C4042z2 m5699x() {
        C4042z2 z2Var = this.zzj;
        return z2Var == null ? C4042z2.m5503t() : z2Var;
    }

    /* renamed from: y */
    public final String m5698y() {
        return this.zzg;
    }

    /* renamed from: z */
    public final List m5697z() {
        return this.zzh;
    }
}
