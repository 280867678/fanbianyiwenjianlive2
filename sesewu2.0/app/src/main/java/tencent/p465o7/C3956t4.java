package tencent.p465o7;

import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.t4 */
/* loaded from: classes.dex */
public final class C3956t4 extends AbstractC3974u7 implements AbstractC4020x8 {
    private static final C3956t4 zza;
    private int zze;
    private int zzf;
    private AbstractC4033y7 zzg = C3825k8.f15748d;

    static {
        C3956t4 t4Var = new C3956t4();
        zza = t4Var;
        AbstractC3974u7.m5662p(C3956t4.class, t4Var);
    }

    /* renamed from: v */
    public static C3941s4 m5692v() {
        return (C3941s4) zza.m5668j();
    }

    /* renamed from: y */
    public static /* synthetic */ void m5689y(C3956t4 t4Var, int i) {
        t4Var.zze |= 1;
        t4Var.zzf = i;
    }

    /* renamed from: z */
    public static void m5688z(C3956t4 t4Var, Iterable iterable) {
        AbstractC4033y7 y7Var = t4Var.zzg;
        if (!((AbstractC3853m6) y7Var).f15883a) {
            t4Var.zzg = AbstractC3974u7.m5665m(y7Var);
        }
        AbstractC3838l6.m5992g(iterable, t4Var.zzg);
    }

    /* renamed from: A */
    public final boolean m5696A() {
        return (this.zze & 1) != 0;
    }

    @Override // tencent.p465o7.AbstractC3974u7
    /* renamed from: r */
    public final Object mo5488r(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C3751f9(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001င\u0000\u0002\u0014", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new C3956t4();
        }
        if (i2 == 4) {
            return new C3941s4(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* renamed from: s */
    public final int m5695s() {
        return ((C3825k8) this.zzg).size();
    }

    /* renamed from: t */
    public final int m5694t() {
        return this.zzf;
    }

    /* renamed from: u */
    public final long m5693u(int i) {
        C3825k8 k8Var = (C3825k8) this.zzg;
        k8Var.m6081l(i);
        return k8Var.f15749b[i];
    }

    /* renamed from: x */
    public final List m5690x() {
        return this.zzg;
    }
}
