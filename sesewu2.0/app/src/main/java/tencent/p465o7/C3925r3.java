package tencent.p465o7;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.r3 */
/* loaded from: classes.dex */
public final class C3925r3 extends AbstractC3974u7 implements AbstractC4020x8 {
    private static final C3925r3 zza;
    private int zze;
    private String zzf = "";
    private String zzg = "";

    static {
        C3925r3 r3Var = new C3925r3();
        zza = r3Var;
        AbstractC3974u7.m5662p(C3925r3.class, r3Var);
    }

    @Override // tencent.p465o7.AbstractC3974u7
    /* renamed from: r */
    public final Object mo5488r(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C3751f9(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new C3925r3();
        }
        if (i2 == 4) {
            return new C3910q3();
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* renamed from: t */
    public final String m5765t() {
        return this.zzf;
    }

    /* renamed from: u */
    public final String m5764u() {
        return this.zzg;
    }
}
