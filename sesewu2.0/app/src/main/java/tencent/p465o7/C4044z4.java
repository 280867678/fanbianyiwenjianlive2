package tencent.p465o7;

import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.z4 */
/* loaded from: classes.dex */
public final class C4044z4 extends AbstractC3974u7 implements AbstractC4020x8 {
    private static final C4044z4 zza;
    private int zze;
    private String zzf = "";
    private AbstractC4047z7 zzg = C3736e9.f15630d;

    static {
        C4044z4 z4Var = new C4044z4();
        zza = z4Var;
        AbstractC3974u7.m5662p(C4044z4.class, z4Var);
    }

    @Override // tencent.p465o7.AbstractC3974u7
    /* renamed from: r */
    public final Object mo5488r(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C3751f9(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b", new Object[]{"zze", "zzf", "zzg", C3747f5.class});
        }
        if (i2 == 3) {
            return new C4044z4();
        }
        if (i2 == 4) {
            return new C4030y4();
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* renamed from: t */
    public final String m5486t() {
        return this.zzf;
    }

    /* renamed from: u */
    public final List m5485u() {
        return this.zzg;
    }
}
