package tencent.p465o7;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.p4 */
/* loaded from: classes.dex */
public final class C3896p4 extends AbstractC3974u7 implements AbstractC4020x8 {
    private static final C3896p4 zza;
    private int zze;
    private int zzf = 1;
    private AbstractC4047z7 zzg = C3736e9.f15630d;

    static {
        C3896p4 p4Var = new C3896p4();
        zza = p4Var;
        AbstractC3974u7.m5662p(C3896p4.class, p4Var);
    }

    @Override // tencent.p465o7.AbstractC3974u7
    /* renamed from: r */
    public final Object mo5488r(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C3751f9(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဌ\u0000\u0002\u001b", new Object[]{"zze", "zzf", C3881o4.f15978a, "zzg", C3716d4.class});
        }
        if (i2 == 3) {
            return new C3896p4();
        }
        if (i2 == 4) {
            return new C3866n4(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
