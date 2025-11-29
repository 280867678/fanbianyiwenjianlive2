package tencent.p465o7;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.z3 */
/* loaded from: classes.dex */
public final class C4043z3 extends AbstractC3974u7 implements AbstractC4020x8 {
    private static final C4043z3 zza;
    private int zze;
    private int zzf;
    private long zzg;

    static {
        C4043z3 z3Var = new C4043z3();
        zza = z3Var;
        AbstractC3974u7.m5662p(C4043z3.class, z3Var);
    }

    /* renamed from: u */
    public static C4029y3 m5494u() {
        return (C4029y3) zza.m5668j();
    }

    /* renamed from: w */
    public static /* synthetic */ void m5492w(C4043z3 z3Var, int i) {
        z3Var.zze |= 1;
        z3Var.zzf = i;
    }

    /* renamed from: x */
    public static /* synthetic */ void m5491x(C4043z3 z3Var, long j) {
        z3Var.zze |= 2;
        z3Var.zzg = j;
    }

    @Override // tencent.p465o7.AbstractC3974u7
    /* renamed from: r */
    public final Object mo5488r(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C3751f9(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဂ\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new C4043z3();
        }
        if (i2 == 4) {
            return new C4029y3(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* renamed from: s */
    public final int m5496s() {
        return this.zzf;
    }

    /* renamed from: t */
    public final long m5495t() {
        return this.zzg;
    }

    /* renamed from: y */
    public final boolean m5490y() {
        return (this.zze & 2) != 0;
    }

    /* renamed from: z */
    public final boolean m5489z() {
        return (this.zze & 1) != 0;
    }
}
