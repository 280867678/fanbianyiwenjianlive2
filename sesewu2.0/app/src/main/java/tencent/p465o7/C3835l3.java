package tencent.p465o7;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.l3 */
/* loaded from: classes.dex */
public final class C3835l3 extends AbstractC3974u7 implements AbstractC4020x8 {
    private static final C3835l3 zza;
    private int zze;
    private String zzf = "";
    private boolean zzg;
    private boolean zzh;
    private int zzi;

    static {
        C3835l3 l3Var = new C3835l3();
        zza = l3Var;
        AbstractC3974u7.m5662p(C3835l3.class, l3Var);
    }

    /* renamed from: v */
    public static /* synthetic */ void m6070v(C3835l3 l3Var, String str) {
        str.getClass();
        l3Var.zze |= 1;
        l3Var.zzf = str;
    }

    /* renamed from: A */
    public final boolean m6074A() {
        return (this.zze & 8) != 0;
    }

    @Override // tencent.p465o7.AbstractC3974u7
    /* renamed from: r */
    public final Object mo5488r(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C3751f9(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004င\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new C3835l3();
        }
        if (i2 == 4) {
            return new C3820k3(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* renamed from: s */
    public final int m6073s() {
        return this.zzi;
    }

    /* renamed from: u */
    public final String m6071u() {
        return this.zzf;
    }

    /* renamed from: w */
    public final boolean m6069w() {
        return this.zzg;
    }

    /* renamed from: x */
    public final boolean m6068x() {
        return this.zzh;
    }

    /* renamed from: y */
    public final boolean m6067y() {
        return (this.zze & 2) != 0;
    }

    /* renamed from: z */
    public final boolean m6066z() {
        return (this.zze & 4) != 0;
    }
}
