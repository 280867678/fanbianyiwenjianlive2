package tencent.p465o7;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.d4 */
/* loaded from: classes.dex */
public final class C3716d4 extends AbstractC3974u7 implements AbstractC4020x8 {
    private static final C3716d4 zza;
    private int zze;
    private String zzf = "";
    private long zzg;

    static {
        C3716d4 d4Var = new C3716d4();
        zza = d4Var;
        AbstractC3974u7.m5662p(C3716d4.class, d4Var);
    }

    @Override // tencent.p465o7.AbstractC3974u7
    /* renamed from: r */
    public final Object mo5488r(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C3751f9(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new C3716d4();
        }
        if (i2 == 4) {
            return new C3701c4(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
