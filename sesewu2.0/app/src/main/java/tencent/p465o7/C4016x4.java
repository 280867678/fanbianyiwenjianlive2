package tencent.p465o7;

import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.x4 */
/* loaded from: classes.dex */
public final class C4016x4 extends AbstractC3974u7 implements AbstractC4020x8 {
    private static final C4016x4 zza;
    private AbstractC4047z7 zze = C3736e9.f15630d;

    static {
        C4016x4 x4Var = new C4016x4();
        zza = x4Var;
        AbstractC3974u7.m5662p(C4016x4.class, x4Var);
    }

    /* renamed from: u */
    public static C4016x4 m5567u() {
        return zza;
    }

    @Override // tencent.p465o7.AbstractC3974u7
    /* renamed from: r */
    public final Object mo5488r(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C3751f9(zza, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zze", C4044z4.class});
        }
        if (i2 == 3) {
            return new C4016x4();
        }
        if (i2 == 4) {
            return new C4001w4();
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* renamed from: s */
    public final int m5569s() {
        return this.zze.size();
    }

    /* renamed from: v */
    public final List m5566v() {
        return this.zze;
    }
}
