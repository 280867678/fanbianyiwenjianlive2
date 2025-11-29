package tencent.p465o7;

import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.b5 */
/* loaded from: classes.dex */
public final class C3687b5 extends AbstractC3974u7 implements AbstractC4020x8 {
    private static final C3687b5 zza;
    private int zze;
    private AbstractC4047z7 zzf = C3736e9.f15630d;
    private C4016x4 zzg;

    static {
        C3687b5 b5Var = new C3687b5();
        zza = b5Var;
        AbstractC3974u7.m5662p(C3687b5.class, b5Var);
    }

    @Override // tencent.p465o7.AbstractC3974u7
    /* renamed from: r */
    public final Object mo5488r(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C3751f9(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zze", "zzf", C3747f5.class, "zzg"});
        }
        if (i2 == 3) {
            return new C3687b5();
        }
        if (i2 == 4) {
            return new C3672a5();
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* renamed from: s */
    public final C4016x4 m6364s() {
        C4016x4 x4Var = this.zzg;
        return x4Var == null ? C4016x4.m5567u() : x4Var;
    }

    /* renamed from: u */
    public final List m6362u() {
        return this.zzf;
    }
}
