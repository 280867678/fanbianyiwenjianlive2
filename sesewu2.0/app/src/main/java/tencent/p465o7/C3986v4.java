package tencent.p465o7;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.v4 */
/* loaded from: classes.dex */
public final class C3986v4 extends AbstractC3974u7 implements AbstractC4020x8 {
    private static final C3986v4 zza;
    private int zze;
    private long zzf;
    private String zzg = "";
    private String zzh = "";
    private long zzi;
    private float zzj;
    private double zzk;

    static {
        C3986v4 v4Var = new C3986v4();
        zza = v4Var;
        AbstractC3974u7.m5662p(C3986v4.class, v4Var);
    }

    /* renamed from: A */
    public static /* synthetic */ void m5640A(C3986v4 v4Var, String str) {
        str.getClass();
        v4Var.zze |= 2;
        v4Var.zzg = str;
    }

    /* renamed from: B */
    public static /* synthetic */ void m5639B(C3986v4 v4Var, String str) {
        str.getClass();
        v4Var.zze |= 4;
        v4Var.zzh = str;
    }

    /* renamed from: C */
    public static /* synthetic */ void m5638C(C3986v4 v4Var) {
        v4Var.zze &= -5;
        v4Var.zzh = zza.zzh;
    }

    /* renamed from: D */
    public static /* synthetic */ void m5637D(C3986v4 v4Var, long j) {
        v4Var.zze |= 8;
        v4Var.zzi = j;
    }

    /* renamed from: E */
    public static /* synthetic */ void m5636E(C3986v4 v4Var) {
        v4Var.zze &= -9;
        v4Var.zzi = 0L;
    }

    /* renamed from: F */
    public static /* synthetic */ void m5635F(C3986v4 v4Var, double d) {
        v4Var.zze |= 32;
        v4Var.zzk = d;
    }

    /* renamed from: G */
    public static /* synthetic */ void m5634G(C3986v4 v4Var) {
        v4Var.zze &= -33;
        v4Var.zzk = 0.0d;
    }

    /* renamed from: v */
    public static C3971u4 m5626v() {
        return (C3971u4) zza.m5668j();
    }

    /* renamed from: z */
    public static /* synthetic */ void m5622z(C3986v4 v4Var, long j) {
        v4Var.zze |= 1;
        v4Var.zzf = j;
    }

    /* renamed from: H */
    public final boolean m5633H() {
        return (this.zze & 32) != 0;
    }

    /* renamed from: I */
    public final boolean m5632I() {
        return (this.zze & 8) != 0;
    }

    /* renamed from: J */
    public final boolean m5631J() {
        return (this.zze & 1) != 0;
    }

    /* renamed from: K */
    public final boolean m5630K() {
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
            return new C3751f9(zza, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ခ\u0004\u0006က\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new C3986v4();
        }
        if (i2 == 4) {
            return new C3971u4(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* renamed from: s */
    public final double m5629s() {
        return this.zzk;
    }

    /* renamed from: t */
    public final long m5628t() {
        return this.zzi;
    }

    /* renamed from: u */
    public final long m5627u() {
        return this.zzf;
    }

    /* renamed from: x */
    public final String m5624x() {
        return this.zzg;
    }

    /* renamed from: y */
    public final String m5623y() {
        return this.zzh;
    }
}
