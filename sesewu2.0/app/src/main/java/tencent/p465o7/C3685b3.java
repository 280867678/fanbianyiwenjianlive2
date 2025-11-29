package tencent.p465o7;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.b3 */
/* loaded from: classes.dex */
public final class C3685b3 extends AbstractC3974u7 implements AbstractC4020x8 {
    private static final C3685b3 zza;
    private int zze;
    private int zzf;
    private String zzg = "";
    private C3984v2 zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;

    static {
        C3685b3 b3Var = new C3685b3();
        zza = b3Var;
        AbstractC3974u7.m5662p(C3685b3.class, b3Var);
    }

    /* renamed from: u */
    public static C3670a3 m6391u() {
        return (C3670a3) zza.m5668j();
    }

    /* renamed from: x */
    public static /* synthetic */ void m6388x(C3685b3 b3Var, String str) {
        b3Var.zze |= 2;
        b3Var.zzg = str;
    }

    /* renamed from: A */
    public final boolean m6396A() {
        return this.zzk;
    }

    /* renamed from: B */
    public final boolean m6395B() {
        return (this.zze & 1) != 0;
    }

    /* renamed from: C */
    public final boolean m6394C() {
        return (this.zze & 32) != 0;
    }

    @Override // tencent.p465o7.AbstractC3974u7
    /* renamed from: r */
    public final Object mo5488r(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C3751f9(zza, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new C3685b3();
        }
        if (i2 == 4) {
            return new C3670a3(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* renamed from: s */
    public final int m6393s() {
        return this.zzf;
    }

    /* renamed from: t */
    public final C3984v2 m6392t() {
        C3984v2 v2Var = this.zzh;
        return v2Var == null ? C3984v2.m5648t() : v2Var;
    }

    /* renamed from: w */
    public final String m6389w() {
        return this.zzg;
    }

    /* renamed from: y */
    public final boolean m6387y() {
        return this.zzi;
    }

    /* renamed from: z */
    public final boolean m6386z() {
        return this.zzj;
    }
}
