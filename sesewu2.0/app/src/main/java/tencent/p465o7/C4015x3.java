package tencent.p465o7;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.x3 */
/* loaded from: classes.dex */
public final class C4015x3 extends AbstractC3974u7 implements AbstractC4020x8 {
    private static final C4015x3 zza;
    private int zze;
    private int zzf;
    private C3926r4 zzg;
    private C3926r4 zzh;
    private boolean zzi;

    static {
        C4015x3 x3Var = new C4015x3();
        zza = x3Var;
        AbstractC3974u7.m5662p(C4015x3.class, x3Var);
    }

    /* renamed from: A */
    public static /* synthetic */ void m5582A(C4015x3 x3Var, boolean z) {
        x3Var.zze |= 8;
        x3Var.zzi = z;
    }

    /* renamed from: t */
    public static C4000w3 m5576t() {
        return (C4000w3) zza.m5668j();
    }

    /* renamed from: x */
    public static /* synthetic */ void m5572x(C4015x3 x3Var, int i) {
        x3Var.zze |= 1;
        x3Var.zzf = i;
    }

    /* renamed from: y */
    public static /* synthetic */ void m5571y(C4015x3 x3Var, C3926r4 r4Var) {
        x3Var.zzg = r4Var;
        x3Var.zze |= 2;
    }

    /* renamed from: z */
    public static /* synthetic */ void m5570z(C4015x3 x3Var, C3926r4 r4Var) {
        x3Var.zzh = r4Var;
        x3Var.zze |= 4;
    }

    /* renamed from: B */
    public final boolean m5581B() {
        return this.zzi;
    }

    /* renamed from: C */
    public final boolean m5580C() {
        return (this.zze & 1) != 0;
    }

    /* renamed from: D */
    public final boolean m5579D() {
        return (this.zze & 8) != 0;
    }

    /* renamed from: E */
    public final boolean m5578E() {
        return (this.zze & 4) != 0;
    }

    @Override // tencent.p465o7.AbstractC3974u7
    /* renamed from: r */
    public final Object mo5488r(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C3751f9(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဇ\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new C4015x3();
        }
        if (i2 == 4) {
            return new C4000w3(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* renamed from: s */
    public final int m5577s() {
        return this.zzf;
    }

    /* renamed from: v */
    public final C3926r4 m5574v() {
        C3926r4 r4Var = this.zzg;
        return r4Var == null ? C3926r4.m5743z() : r4Var;
    }

    /* renamed from: w */
    public final C3926r4 m5573w() {
        C3926r4 r4Var = this.zzh;
        return r4Var == null ? C3926r4.m5743z() : r4Var;
    }
}
