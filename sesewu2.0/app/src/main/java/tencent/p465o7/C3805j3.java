package tencent.p465o7;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.j3 */
/* loaded from: classes.dex */
public final class C3805j3 extends AbstractC3974u7 implements AbstractC4020x8 {
    private static final C3805j3 zza;
    private int zze;
    private String zzf = "";
    private AbstractC4047z7 zzg = C3736e9.f15630d;
    private boolean zzh;

    static {
        C3805j3 j3Var = new C3805j3();
        zza = j3Var;
        AbstractC3974u7.m5662p(C3805j3.class, j3Var);
    }

    @Override // tencent.p465o7.AbstractC3974u7
    /* renamed from: r */
    public final Object mo5488r(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C3751f9(zza, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003ဇ\u0001", new Object[]{"zze", "zzf", "zzg", C3895p3.class, "zzh"});
        }
        if (i2 == 3) {
            return new C3805j3();
        }
        if (i2 == 4) {
            return new C3775h3();
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* renamed from: t */
    public final String m6109t() {
        return this.zzf;
    }
}
