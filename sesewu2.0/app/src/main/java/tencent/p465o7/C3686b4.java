package tencent.p465o7;

import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.b4 */
/* loaded from: classes.dex */
public final class C3686b4 extends AbstractC3974u7 implements AbstractC4020x8 {
    private static final C3686b4 zza;
    private int zze;
    private AbstractC4047z7 zzf = C3736e9.f15630d;
    private String zzg = "";
    private long zzh;
    private long zzi;
    private int zzj;

    static {
        C3686b4 b4Var = new C3686b4();
        zza = b4Var;
        AbstractC3974u7.m5662p(C3686b4.class, b4Var);
    }

    /* renamed from: B */
    public static /* synthetic */ void m6384B(C3686b4 b4Var, int i, C3746f4 f4Var) {
        f4Var.getClass();
        b4Var.m6373M();
        b4Var.zzf.set(i, f4Var);
    }

    /* renamed from: C */
    public static /* synthetic */ void m6383C(C3686b4 b4Var, C3746f4 f4Var) {
        f4Var.getClass();
        b4Var.m6373M();
        b4Var.zzf.add(f4Var);
    }

    /* renamed from: D */
    public static /* synthetic */ void m6382D(C3686b4 b4Var, Iterable iterable) {
        b4Var.m6373M();
        AbstractC3838l6.m5992g(iterable, b4Var.zzf);
    }

    /* renamed from: E */
    public static void m6381E(C3686b4 b4Var) {
        b4Var.zzf = C3736e9.f15630d;
    }

    /* renamed from: F */
    public static /* synthetic */ void m6380F(C3686b4 b4Var, int i) {
        b4Var.m6373M();
        b4Var.zzf.remove(i);
    }

    /* renamed from: G */
    public static /* synthetic */ void m6379G(C3686b4 b4Var, String str) {
        str.getClass();
        b4Var.zze |= 1;
        b4Var.zzg = str;
    }

    /* renamed from: H */
    public static /* synthetic */ void m6378H(C3686b4 b4Var, long j) {
        b4Var.zze |= 2;
        b4Var.zzh = j;
    }

    /* renamed from: I */
    public static /* synthetic */ void m6377I(C3686b4 b4Var, long j) {
        b4Var.zze |= 4;
        b4Var.zzi = j;
    }

    /* renamed from: w */
    public static C3671a4 m6368w() {
        return (C3671a4) zza.m5668j();
    }

    /* renamed from: A */
    public final List m6385A() {
        return this.zzf;
    }

    /* renamed from: J */
    public final boolean m6376J() {
        return (this.zze & 8) != 0;
    }

    /* renamed from: K */
    public final boolean m6375K() {
        return (this.zze & 4) != 0;
    }

    /* renamed from: L */
    public final boolean m6374L() {
        return (this.zze & 2) != 0;
    }

    /* renamed from: M */
    public final void m6373M() {
        AbstractC4047z7 z7Var = this.zzf;
        if (!z7Var.mo5461e()) {
            this.zzf = AbstractC3974u7.m5664n(z7Var);
        }
    }

    @Override // tencent.p465o7.AbstractC3974u7
    /* renamed from: r */
    public final Object mo5488r(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C3751f9(zza, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဂ\u0001\u0004ဂ\u0002\u0005င\u0003", new Object[]{"zze", "zzf", C3746f4.class, "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new C3686b4();
        }
        if (i2 == 4) {
            return new C3671a4(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* renamed from: s */
    public final int m6372s() {
        return this.zzj;
    }

    /* renamed from: t */
    public final int m6371t() {
        return this.zzf.size();
    }

    /* renamed from: u */
    public final long m6370u() {
        return this.zzi;
    }

    /* renamed from: v */
    public final long m6369v() {
        return this.zzh;
    }

    /* renamed from: y */
    public final C3746f4 m6366y(int i) {
        return (C3746f4) this.zzf.get(i);
    }

    /* renamed from: z */
    public final String m6365z() {
        return this.zzg;
    }
}
