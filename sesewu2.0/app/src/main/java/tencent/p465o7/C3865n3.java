package tencent.p465o7;

import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.n3 */
/* loaded from: classes.dex */
public final class C3865n3 extends AbstractC3974u7 implements AbstractC4020x8 {
    private static final C3865n3 zza;
    private int zze;
    private long zzf;
    private int zzh;
    private AbstractC4047z7 zzi;
    private AbstractC4047z7 zzj;
    private AbstractC4047z7 zzk;
    private boolean zzm;
    private AbstractC4047z7 zzn;
    private AbstractC4047z7 zzo;
    private String zzg = "";
    private String zzl = "";
    private String zzp = "";

    static {
        C3865n3 n3Var = new C3865n3();
        zza = n3Var;
        AbstractC3974u7.m5662p(C3865n3.class, n3Var);
    }

    public C3865n3() {
        C3736e9 e9Var = C3736e9.f15630d;
        this.zzi = e9Var;
        this.zzj = e9Var;
        this.zzk = e9Var;
        this.zzn = e9Var;
        this.zzo = e9Var;
    }

    /* renamed from: F */
    public static /* synthetic */ void m5846F(C3865n3 n3Var, int i, C3835l3 l3Var) {
        AbstractC4047z7 z7Var = n3Var.zzj;
        if (!z7Var.mo5461e()) {
            n3Var.zzj = AbstractC3974u7.m5664n(z7Var);
        }
        n3Var.zzj.set(i, l3Var);
    }

    /* renamed from: G */
    public static void m5845G(C3865n3 n3Var) {
        n3Var.zzk = C3736e9.f15630d;
    }

    /* renamed from: w */
    public static C3850m3 m5837w() {
        return (C3850m3) zza.m5668j();
    }

    /* renamed from: y */
    public static C3865n3 m5835y() {
        return zza;
    }

    /* renamed from: A */
    public final String m5851A() {
        return this.zzp;
    }

    /* renamed from: B */
    public final List m5850B() {
        return this.zzk;
    }

    /* renamed from: C */
    public final List m5849C() {
        return this.zzo;
    }

    /* renamed from: D */
    public final List m5848D() {
        return this.zzn;
    }

    /* renamed from: E */
    public final List m5847E() {
        return this.zzi;
    }

    /* renamed from: H */
    public final boolean m5844H() {
        return this.zzm;
    }

    /* renamed from: I */
    public final boolean m5843I() {
        return (this.zze & 2) != 0;
    }

    /* renamed from: J */
    public final boolean m5842J() {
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
            return new C3751f9(zza, "\u0001\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0005\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007ဈ\u0003\bဇ\u0004\t\u001b\n\u001b\u000bဈ\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", C3925r3.class, "zzj", C3835l3.class, "zzk", C3924r2.class, "zzl", "zzm", "zzn", C3687b5.class, "zzo", C3805j3.class, "zzp"});
        }
        if (i2 == 3) {
            return new C3865n3();
        }
        if (i2 == 4) {
            return new C3850m3(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    /* renamed from: s */
    public final int m5841s() {
        return this.zzn.size();
    }

    /* renamed from: t */
    public final int m5840t() {
        return this.zzj.size();
    }

    /* renamed from: u */
    public final long m5839u() {
        return this.zzf;
    }

    /* renamed from: v */
    public final C3835l3 m5838v(int i) {
        return (C3835l3) this.zzj.get(i);
    }

    /* renamed from: z */
    public final String m5834z() {
        return this.zzg;
    }
}
