package tencent.p465o7;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.v2 */
/* loaded from: classes.dex */
public final class C3984v2 extends AbstractC3974u7 implements AbstractC4020x8 {
    private static final C3984v2 zza;
    private int zze;
    private C3745f3 zzf;
    private C4042z2 zzg;
    private boolean zzh;
    private String zzi = "";

    static {
        C3984v2 v2Var = new C3984v2();
        zza = v2Var;
        AbstractC3974u7.m5662p(C3984v2.class, v2Var);
    }

    /* renamed from: t */
    public static C3984v2 m5648t() {
        return zza;
    }

    /* renamed from: x */
    public static /* synthetic */ void m5644x(C3984v2 v2Var, String str) {
        v2Var.zze |= 8;
        v2Var.zzi = str;
    }

    /* renamed from: A */
    public final boolean m5652A() {
        return (this.zze & 2) != 0;
    }

    /* renamed from: B */
    public final boolean m5651B() {
        return (this.zze & 8) != 0;
    }

    /* renamed from: C */
    public final boolean m5650C() {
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
            return new C3751f9(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဇ\u0002\u0004ဈ\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new C3984v2();
        }
        if (i2 == 4) {
            return new C3969u2(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* renamed from: u */
    public final C4042z2 m5647u() {
        C4042z2 z2Var = this.zzg;
        return z2Var == null ? C4042z2.m5503t() : z2Var;
    }

    /* renamed from: v */
    public final C3745f3 m5646v() {
        C3745f3 f3Var = this.zzf;
        return f3Var == null ? C3745f3.m6233u() : f3Var;
    }

    /* renamed from: w */
    public final String m5645w() {
        return this.zzi;
    }

    /* renamed from: y */
    public final boolean m5643y() {
        return this.zzh;
    }

    /* renamed from: z */
    public final boolean m5642z() {
        return (this.zze & 4) != 0;
    }
}
