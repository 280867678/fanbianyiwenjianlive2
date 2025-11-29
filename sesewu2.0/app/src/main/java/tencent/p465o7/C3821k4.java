package tencent.p465o7;

import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.k4 */
/* loaded from: classes.dex */
public final class C3821k4 extends AbstractC3974u7 implements AbstractC4020x8 {
    private static final C3821k4 zza;
    private AbstractC4047z7 zze = C3736e9.f15630d;

    static {
        C3821k4 k4Var = new C3821k4();
        zza = k4Var;
        AbstractC3974u7.m5662p(C3821k4.class, k4Var);
    }

    /* renamed from: s */
    public static C3791i4 m6093s() {
        return (C3791i4) zza.m5668j();
    }

    /* renamed from: w */
    public static /* synthetic */ void m6089w(C3821k4 k4Var, C3851m4 m4Var) {
        AbstractC4047z7 z7Var = k4Var.zze;
        if (!z7Var.mo5461e()) {
            k4Var.zze = AbstractC3974u7.m5664n(z7Var);
        }
        k4Var.zze.add(m4Var);
    }

    @Override // tencent.p465o7.AbstractC3974u7
    /* renamed from: r */
    public final Object mo5488r(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C3751f9(zza, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zze", C3851m4.class});
        }
        if (i2 == 3) {
            return new C3821k4();
        }
        if (i2 == 4) {
            return new C3791i4(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* renamed from: u */
    public final C3851m4 m6091u() {
        return (C3851m4) this.zze.get(0);
    }

    /* renamed from: v */
    public final List m6090v() {
        return this.zze;
    }
}
