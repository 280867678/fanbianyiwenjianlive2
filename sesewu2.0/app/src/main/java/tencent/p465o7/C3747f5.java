package tencent.p465o7;

import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.f5 */
/* loaded from: classes.dex */
public final class C3747f5 extends AbstractC3974u7 implements AbstractC4020x8 {
    private static final C3747f5 zza;
    private int zze;
    private int zzf;
    private AbstractC4047z7 zzg = C3736e9.f15630d;
    private String zzh = "";
    private String zzi = "";
    private boolean zzj;
    private double zzk;

    static {
        C3747f5 f5Var = new C3747f5();
        zza = f5Var;
        AbstractC3974u7.m5662p(C3747f5.class, f5Var);
    }

    /* renamed from: A */
    public final boolean m6203A() {
        return (this.zze & 4) != 0;
    }

    /* renamed from: B */
    public final int m6202B() {
        int a = C3732e5.m6277a(this.zzf);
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
            return new C3751f9(zza, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဌ\u0000\u0002\u001b\u0003ဈ\u0001\u0004ဈ\u0002\u0005ဇ\u0003\u0006က\u0004", new Object[]{"zze", "zzf", C3717d5.f15600a, "zzg", C3747f5.class, "zzh", "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new C3747f5();
        }
        if (i2 == 4) {
            return new C3702c5();
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* renamed from: s */
    public final double m6201s() {
        return this.zzk;
    }

    /* renamed from: u */
    public final String m6199u() {
        return this.zzh;
    }

    /* renamed from: v */
    public final String m6198v() {
        return this.zzi;
    }

    /* renamed from: w */
    public final List m6197w() {
        return this.zzg;
    }

    /* renamed from: x */
    public final boolean m6196x() {
        return this.zzj;
    }

    /* renamed from: y */
    public final boolean m6195y() {
        return (this.zze & 8) != 0;
    }

    /* renamed from: z */
    public final boolean m6194z() {
        return (this.zze & 16) != 0;
    }
}
