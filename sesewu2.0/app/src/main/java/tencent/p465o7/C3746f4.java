package tencent.p465o7;

import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.f4 */
/* loaded from: classes.dex */
public final class C3746f4 extends AbstractC3974u7 implements AbstractC4020x8 {
    private static final C3746f4 zza;
    private int zze;
    private long zzh;
    private float zzi;
    private double zzj;
    private String zzf = "";
    private String zzg = "";
    private AbstractC4047z7 zzk = C3736e9.f15630d;

    static {
        C3746f4 f4Var = new C3746f4();
        zza = f4Var;
        AbstractC3974u7.m5662p(C3746f4.class, f4Var);
    }

    /* renamed from: B */
    public static /* synthetic */ void m6226B(C3746f4 f4Var, String str) {
        str.getClass();
        f4Var.zze |= 1;
        f4Var.zzf = str;
    }

    /* renamed from: C */
    public static /* synthetic */ void m6225C(C3746f4 f4Var, String str) {
        str.getClass();
        f4Var.zze |= 2;
        f4Var.zzg = str;
    }

    /* renamed from: D */
    public static /* synthetic */ void m6224D(C3746f4 f4Var) {
        f4Var.zze &= -3;
        f4Var.zzg = zza.zzg;
    }

    /* renamed from: E */
    public static /* synthetic */ void m6223E(C3746f4 f4Var, long j) {
        f4Var.zze |= 4;
        f4Var.zzh = j;
    }

    /* renamed from: F */
    public static /* synthetic */ void m6222F(C3746f4 f4Var) {
        f4Var.zze &= -5;
        f4Var.zzh = 0L;
    }

    /* renamed from: G */
    public static /* synthetic */ void m6221G(C3746f4 f4Var, double d) {
        f4Var.zze |= 16;
        f4Var.zzj = d;
    }

    /* renamed from: H */
    public static /* synthetic */ void m6220H(C3746f4 f4Var) {
        f4Var.zze &= -17;
        f4Var.zzj = 0.0d;
    }

    /* renamed from: I */
    public static void m6219I(C3746f4 f4Var, C3746f4 f4Var2) {
        AbstractC4047z7 z7Var = f4Var.zzk;
        if (!z7Var.mo5461e()) {
            f4Var.zzk = AbstractC3974u7.m5664n(z7Var);
        }
        f4Var.zzk.add(f4Var2);
    }

    /* renamed from: J */
    public static void m6218J(C3746f4 f4Var, Iterable iterable) {
        AbstractC4047z7 z7Var = f4Var.zzk;
        if (!z7Var.mo5461e()) {
            f4Var.zzk = AbstractC3974u7.m5664n(z7Var);
        }
        AbstractC3838l6.m5992g(iterable, f4Var.zzk);
    }

    /* renamed from: K */
    public static void m6217K(C3746f4 f4Var) {
        f4Var.zzk = C3736e9.f15630d;
    }

    /* renamed from: w */
    public static C3731e4 m6207w() {
        return (C3731e4) zza.m5668j();
    }

    /* renamed from: A */
    public final List m6227A() {
        return this.zzk;
    }

    /* renamed from: L */
    public final boolean m6216L() {
        return (this.zze & 16) != 0;
    }

    /* renamed from: M */
    public final boolean m6215M() {
        return (this.zze & 8) != 0;
    }

    /* renamed from: N */
    public final boolean m6214N() {
        return (this.zze & 4) != 0;
    }

    /* renamed from: O */
    public final boolean m6213O() {
        return (this.zze & 1) != 0;
    }

    /* renamed from: P */
    public final boolean m6212P() {
        return (this.zze & 2) != 0;
    }

    @Override // tencent.p465o7.AbstractC3974u7
    /* renamed from: r */
    public final Object mo5488r(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C3751f9(zza, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ခ\u0003\u0005က\u0004\u0006\u001b", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", C3746f4.class});
        }
        if (i2 == 3) {
            return new C3746f4();
        }
        if (i2 == 4) {
            return new C3731e4(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* renamed from: s */
    public final double m6211s() {
        return this.zzj;
    }

    /* renamed from: t */
    public final float m6210t() {
        return this.zzi;
    }

    /* renamed from: u */
    public final int m6209u() {
        return this.zzk.size();
    }

    /* renamed from: v */
    public final long m6208v() {
        return this.zzh;
    }

    /* renamed from: y */
    public final String m6205y() {
        return this.zzf;
    }

    /* renamed from: z */
    public final String m6204z() {
        return this.zzg;
    }
}
