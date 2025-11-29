package tencent.p465o7;

import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.f3 */
/* loaded from: classes.dex */
public final class C3745f3 extends AbstractC3974u7 implements AbstractC4020x8 {
    private static final C3745f3 zza;
    private int zze;
    private int zzf;
    private boolean zzh;
    private String zzg = "";
    private AbstractC4047z7 zzi = C3736e9.f15630d;

    static {
        C3745f3 f3Var = new C3745f3();
        zza = f3Var;
        AbstractC3974u7.m5662p(C3745f3.class, f3Var);
    }

    /* renamed from: u */
    public static C3745f3 m6233u() {
        return zza;
    }

    /* renamed from: A */
    public final boolean m6237A() {
        return (this.zze & 1) != 0;
    }

    /* renamed from: B */
    public final int m6236B() {
        int a = C3730e3.m6281a(this.zzf);
        if (a == 0) {
            return 1;
        }
        return a;
    }

    @Override // tencent.p465o7.AbstractC3974u7
    /* renamed from: r */
    public final Object mo5488r(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C3751f9(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ဌ\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004\u001a", new Object[]{"zze", "zzf", C3715d3.f15599a, "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new C3745f3();
        }
        if (i2 == 4) {
            return new C3700c3();
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* renamed from: s */
    public final int m6235s() {
        return this.zzi.size();
    }

    /* renamed from: v */
    public final String m6232v() {
        return this.zzg;
    }

    /* renamed from: w */
    public final List m6231w() {
        return this.zzi;
    }

    /* renamed from: x */
    public final boolean m6230x() {
        return this.zzh;
    }

    /* renamed from: y */
    public final boolean m6229y() {
        return (this.zze & 4) != 0;
    }

    /* renamed from: z */
    public final boolean m6228z() {
        return (this.zze & 2) != 0;
    }
}
