package tencent.p465o7;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.z2 */
/* loaded from: classes.dex */
public final class C4042z2 extends AbstractC3974u7 implements AbstractC4020x8 {
    private static final C4042z2 zza;
    private int zze;
    private int zzf;
    private boolean zzg;
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";

    static {
        C4042z2 z2Var = new C4042z2();
        zza = z2Var;
        AbstractC3974u7.m5662p(C4042z2.class, z2Var);
    }

    /* renamed from: t */
    public static C4042z2 m5503t() {
        return zza;
    }

    /* renamed from: A */
    public final boolean m5508A() {
        return (this.zze & 2) != 0;
    }

    /* renamed from: B */
    public final boolean m5507B() {
        return (this.zze & 16) != 0;
    }

    /* renamed from: C */
    public final boolean m5506C() {
        return (this.zze & 8) != 0;
    }

    /* renamed from: D */
    public final int m5505D() {
        int a = C4028y2.m5549a(this.zzf);
        if (a == 0) {
            return 1;
        }
        return a;
    }

    @Override // tencent.p465o7.AbstractC3974u7
    /* renamed from: r */
    public final Object mo5488r(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C3751f9(zza, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004", new Object[]{"zze", "zzf", C4014x2.f16139a, "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new C4042z2();
        }
        if (i2 == 4) {
            return new C3999w2();
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* renamed from: u */
    public final String m5502u() {
        return this.zzh;
    }

    /* renamed from: v */
    public final String m5501v() {
        return this.zzj;
    }

    /* renamed from: w */
    public final String m5500w() {
        return this.zzi;
    }

    /* renamed from: x */
    public final boolean m5499x() {
        return this.zzg;
    }

    /* renamed from: y */
    public final boolean m5498y() {
        return (this.zze & 1) != 0;
    }

    /* renamed from: z */
    public final boolean m5497z() {
        return (this.zze & 4) != 0;
    }
}
