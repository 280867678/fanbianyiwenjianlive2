package tencent.p465o7;

import androidx.recyclerview.widget.RecyclerView;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.m4 */
/* loaded from: classes.dex */
public final class C3851m4 extends AbstractC3974u7 implements AbstractC4020x8 {
    public static final /* synthetic */ int zza = 0;
    private static final C3851m4 zze;
    private boolean zzA;
    private long zzC;
    private int zzD;
    private boolean zzG;
    private AbstractC4047z7 zzH;
    private int zzJ;
    private int zzK;
    private int zzL;
    private long zzN;
    private long zzO;
    private int zzR;
    private C3896p4 zzT;
    private long zzV;
    private long zzW;
    private int zzZ;
    private boolean zzaa;
    private boolean zzac;
    private C3776h4 zzad;
    private AbstractC4047z7 zzaf;
    private int zzf;
    private int zzg;
    private int zzh;
    private AbstractC4047z7 zzi;
    private AbstractC4047z7 zzj;
    private long zzk;
    private long zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private int zzt;
    private long zzx;
    private long zzy;
    private String zzp = "";
    private String zzq = "";
    private String zzr = "";
    private String zzs = "";
    private String zzu = "";
    private String zzv = "";
    private String zzw = "";
    private String zzz = "";
    private String zzB = "";
    private String zzE = "";
    private String zzF = "";
    private String zzI = "";
    private String zzM = "";
    private String zzP = "";
    private String zzQ = "";
    private String zzS = "";
    private AbstractC4019x7 zzU = C3989v7.f16106d;
    private String zzX = "";
    private String zzY = "";
    private String zzab = "";
    private String zzae = "";
    private String zzag = "";

    static {
        C3851m4 m4Var = new C3851m4();
        zze = m4Var;
        AbstractC3974u7.m5662p(C3851m4.class, m4Var);
    }

    public C3851m4() {
        C3736e9 e9Var = C3736e9.f15630d;
        this.zzi = e9Var;
        this.zzj = e9Var;
        this.zzH = e9Var;
        this.zzaf = e9Var;
    }

    /* renamed from: A0 */
    public static /* synthetic */ void m5978A0(C3851m4 m4Var, int i, C3986v4 v4Var) {
        v4Var.getClass();
        m4Var.m5929T0();
        m4Var.zzj.set(i, v4Var);
    }

    /* renamed from: B0 */
    public static /* synthetic */ void m5975B0(C3851m4 m4Var, C3986v4 v4Var) {
        v4Var.getClass();
        m4Var.m5929T0();
        m4Var.zzj.add(v4Var);
    }

    /* renamed from: C0 */
    public static /* synthetic */ void m5972C0(C3851m4 m4Var, int i) {
        m4Var.m5929T0();
        m4Var.zzj.remove(i);
    }

    /* renamed from: D0 */
    public static /* synthetic */ void m5969D0(C3851m4 m4Var, long j) {
        m4Var.zzf |= 2;
        m4Var.zzk = j;
    }

    /* renamed from: E0 */
    public static /* synthetic */ void m5966E0(C3851m4 m4Var, long j) {
        m4Var.zzf |= 4;
        m4Var.zzl = j;
    }

    /* renamed from: F0 */
    public static /* synthetic */ void m5963F0(C3851m4 m4Var, long j) {
        m4Var.zzf |= 8;
        m4Var.zzm = j;
    }

    /* renamed from: F1 */
    public static C3836l4 m5962F1() {
        return (C3836l4) zze.m5668j();
    }

    /* renamed from: G0 */
    public static /* synthetic */ void m5960G0(C3851m4 m4Var, long j) {
        m4Var.zzf |= 16;
        m4Var.zzn = j;
    }

    /* renamed from: H0 */
    public static /* synthetic */ void m5957H0(C3851m4 m4Var) {
        m4Var.zzf &= -17;
        m4Var.zzn = 0L;
    }

    /* renamed from: I */
    public static /* synthetic */ void m5955I(C3851m4 m4Var, long j) {
        m4Var.zzf |= 1073741824;
        m4Var.zzO = j;
    }

    /* renamed from: I0 */
    public static /* synthetic */ void m5954I0(C3851m4 m4Var, long j) {
        m4Var.zzf |= 32;
        m4Var.zzo = j;
    }

    /* renamed from: J */
    public static /* synthetic */ void m5952J(C3851m4 m4Var) {
        m4Var.zzf &= Integer.MAX_VALUE;
        m4Var.zzP = zze.zzP;
    }

    /* renamed from: J0 */
    public static /* synthetic */ void m5951J0(C3851m4 m4Var) {
        m4Var.zzf &= -33;
        m4Var.zzo = 0L;
    }

    /* renamed from: K */
    public static /* synthetic */ void m5949K(C3851m4 m4Var, int i) {
        m4Var.zzg |= 2;
        m4Var.zzR = i;
    }

    /* renamed from: K0 */
    public static /* synthetic */ void m5948K0(C3851m4 m4Var) {
        m4Var.zzf |= 64;
        m4Var.zzp = "android";
    }

    /* renamed from: L */
    public static /* synthetic */ void m5946L(C3851m4 m4Var, int i, C3686b4 b4Var) {
        m4Var.m5931S0();
        m4Var.zzi.set(i, b4Var);
    }

    /* renamed from: L0 */
    public static /* synthetic */ void m5945L0(C3851m4 m4Var, String str) {
        str.getClass();
        m4Var.zzf |= RecyclerView.AbstractC0155d0.FLAG_IGNORE;
        m4Var.zzq = str;
    }

    /* renamed from: M */
    public static /* synthetic */ void m5944M(C3851m4 m4Var, String str) {
        str.getClass();
        m4Var.zzg |= 4;
        m4Var.zzS = str;
    }

    /* renamed from: M0 */
    public static /* synthetic */ void m5943M0(C3851m4 m4Var) {
        m4Var.zzf &= -129;
        m4Var.zzq = zze.zzq;
    }

    /* renamed from: N */
    public static void m5942N(C3851m4 m4Var, Iterable iterable) {
        AbstractC4019x7 x7Var = m4Var.zzU;
        if (!((AbstractC3853m6) x7Var).f15883a) {
            C3989v7 v7Var = (C3989v7) x7Var;
            int i = v7Var.f16108c;
            m4Var.zzU = v7Var.mo5463c(i == 0 ? 10 : i + i);
        }
        AbstractC3838l6.m5992g(iterable, m4Var.zzU);
    }

    /* renamed from: N0 */
    public static /* synthetic */ void m5941N0(C3851m4 m4Var, String str) {
        str.getClass();
        m4Var.zzf |= 256;
        m4Var.zzr = str;
    }

    /* renamed from: O */
    public static /* synthetic */ void m5940O(C3851m4 m4Var, C3686b4 b4Var) {
        m4Var.m5931S0();
        m4Var.zzi.add(b4Var);
    }

    /* renamed from: O0 */
    public static /* synthetic */ void m5939O0(C3851m4 m4Var) {
        m4Var.zzf &= -257;
        m4Var.zzr = zze.zzr;
    }

    /* renamed from: P */
    public static /* synthetic */ void m5938P(C3851m4 m4Var, long j) {
        m4Var.zzg |= 16;
        m4Var.zzV = j;
    }

    /* renamed from: P0 */
    public static /* synthetic */ void m5937P0(C3851m4 m4Var, String str) {
        str.getClass();
        m4Var.zzf |= 512;
        m4Var.zzs = str;
    }

    /* renamed from: Q */
    public static /* synthetic */ void m5936Q(C3851m4 m4Var, long j) {
        m4Var.zzg |= 32;
        m4Var.zzW = j;
    }

    /* renamed from: Q0 */
    public static /* synthetic */ void m5935Q0(C3851m4 m4Var, int i) {
        m4Var.zzf |= 1024;
        m4Var.zzt = i;
    }

    /* renamed from: S */
    public static /* synthetic */ void m5932S(C3851m4 m4Var, String str) {
        str.getClass();
        m4Var.zzf |= 2048;
        m4Var.zzu = str;
    }

    /* renamed from: T */
    public static /* synthetic */ void m5930T(C3851m4 m4Var, String str) {
        str.getClass();
        m4Var.zzf |= RecyclerView.AbstractC0155d0.FLAG_APPEARED_IN_PRE_LAYOUT;
        m4Var.zzv = str;
    }

    /* renamed from: U */
    public static /* synthetic */ void m5928U(C3851m4 m4Var, String str) {
        str.getClass();
        m4Var.zzf |= RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST;
        m4Var.zzw = str;
    }

    /* renamed from: V */
    public static /* synthetic */ void m5926V(C3851m4 m4Var, long j) {
        m4Var.zzf |= 16384;
        m4Var.zzx = j;
    }

    /* renamed from: W */
    public static /* synthetic */ void m5924W(C3851m4 m4Var) {
        m4Var.zzf |= 32768;
        m4Var.zzy = 61000L;
    }

    /* renamed from: X */
    public static /* synthetic */ void m5922X(C3851m4 m4Var, String str) {
        str.getClass();
        m4Var.zzf |= 65536;
        m4Var.zzz = str;
    }

    /* renamed from: Y */
    public static /* synthetic */ void m5920Y(C3851m4 m4Var) {
        m4Var.zzf &= -65537;
        m4Var.zzz = zze.zzz;
    }

    /* renamed from: Z */
    public static /* synthetic */ void m5918Z(C3851m4 m4Var, boolean z) {
        m4Var.zzf |= 131072;
        m4Var.zzA = z;
    }

    /* renamed from: a0 */
    public static /* synthetic */ void m5916a0(C3851m4 m4Var) {
        m4Var.zzf &= -131073;
        m4Var.zzA = false;
    }

    /* renamed from: b0 */
    public static /* synthetic */ void m5914b0(C3851m4 m4Var, String str) {
        str.getClass();
        m4Var.zzf |= NeuQuant.alpharadbias;
        m4Var.zzB = str;
    }

    /* renamed from: c0 */
    public static /* synthetic */ void m5912c0(C3851m4 m4Var) {
        m4Var.zzf &= -262145;
        m4Var.zzB = zze.zzB;
    }

    /* renamed from: d0 */
    public static /* synthetic */ void m5910d0(C3851m4 m4Var, long j) {
        m4Var.zzf |= 524288;
        m4Var.zzC = j;
    }

    /* renamed from: e0 */
    public static /* synthetic */ void m5908e0(C3851m4 m4Var, int i) {
        m4Var.zzf |= 1048576;
        m4Var.zzD = i;
    }

    /* renamed from: f0 */
    public static /* synthetic */ void m5906f0(C3851m4 m4Var, String str) {
        m4Var.zzf |= 2097152;
        m4Var.zzE = str;
    }

    /* renamed from: g0 */
    public static /* synthetic */ void m5904g0(C3851m4 m4Var) {
        m4Var.zzf &= -2097153;
        m4Var.zzE = zze.zzE;
    }

    /* renamed from: h0 */
    public static /* synthetic */ void m5902h0(C3851m4 m4Var, String str) {
        str.getClass();
        m4Var.zzf |= 4194304;
        m4Var.zzF = str;
    }

    /* renamed from: i0 */
    public static /* synthetic */ void m5900i0(C3851m4 m4Var, boolean z) {
        m4Var.zzf |= 8388608;
        m4Var.zzG = z;
    }

    /* renamed from: j0 */
    public static /* synthetic */ void m5898j0(C3851m4 m4Var, Iterable iterable) {
        AbstractC4047z7 z7Var = m4Var.zzH;
        if (!z7Var.mo5461e()) {
            m4Var.zzH = AbstractC3974u7.m5664n(z7Var);
        }
        AbstractC3838l6.m5992g(iterable, m4Var.zzH);
    }

    /* renamed from: k0 */
    public static void m5896k0(C3851m4 m4Var) {
        m4Var.zzH = C3736e9.f15630d;
    }

    /* renamed from: l0 */
    public static /* synthetic */ void m5894l0(C3851m4 m4Var, String str) {
        str.getClass();
        m4Var.zzf |= 16777216;
        m4Var.zzI = str;
    }

    /* renamed from: m0 */
    public static /* synthetic */ void m5892m0(C3851m4 m4Var, int i) {
        m4Var.zzf |= 33554432;
        m4Var.zzJ = i;
    }

    /* renamed from: n0 */
    public static /* synthetic */ void m5890n0(C3851m4 m4Var) {
        m4Var.zzf |= 1;
        m4Var.zzh = 1;
    }

    /* renamed from: o0 */
    public static /* synthetic */ void m5888o0(C3851m4 m4Var) {
        m4Var.zzf &= -268435457;
        m4Var.zzM = zze.zzM;
    }

    /* renamed from: p0 */
    public static /* synthetic */ void m5886p0(C3851m4 m4Var, long j) {
        m4Var.zzf |= 536870912;
        m4Var.zzN = j;
    }

    /* renamed from: s0 */
    public static /* synthetic */ void m5879s0(C3851m4 m4Var, String str) {
        m4Var.zzg |= RecyclerView.AbstractC0155d0.FLAG_IGNORE;
        m4Var.zzY = str;
    }

    /* renamed from: t0 */
    public static /* synthetic */ void m5876t0(C3851m4 m4Var, Iterable iterable) {
        m4Var.m5931S0();
        AbstractC3838l6.m5992g(iterable, m4Var.zzi);
    }

    /* renamed from: u0 */
    public static /* synthetic */ void m5873u0(C3851m4 m4Var, String str) {
        str.getClass();
        m4Var.zzg |= RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST;
        m4Var.zzae = str;
    }

    /* renamed from: v0 */
    public static /* synthetic */ void m5870v0(C3851m4 m4Var) {
        m4Var.zzg &= -8193;
        m4Var.zzae = zze.zzae;
    }

    /* renamed from: w0 */
    public static /* synthetic */ void m5867w0(C3851m4 m4Var, Iterable iterable) {
        AbstractC4047z7 z7Var = m4Var.zzaf;
        if (!z7Var.mo5461e()) {
            m4Var.zzaf = AbstractC3974u7.m5664n(z7Var);
        }
        AbstractC3838l6.m5992g(iterable, m4Var.zzaf);
    }

    /* renamed from: x0 */
    public static void m5864x0(C3851m4 m4Var) {
        m4Var.zzi = C3736e9.f15630d;
    }

    /* renamed from: y0 */
    public static /* synthetic */ void m5861y0(C3851m4 m4Var, String str) {
        str.getClass();
        m4Var.zzg |= 16384;
        m4Var.zzag = str;
    }

    /* renamed from: z0 */
    public static /* synthetic */ void m5858z0(C3851m4 m4Var, int i) {
        m4Var.m5931S0();
        m4Var.zzi.remove(i);
    }

    /* renamed from: A */
    public final String m5979A() {
        return this.zzq;
    }

    /* renamed from: A1 */
    public final long m5977A1() {
        return this.zzn;
    }

    /* renamed from: B */
    public final String m5976B() {
        return this.zzp;
    }

    /* renamed from: B1 */
    public final long m5974B1() {
        return this.zzl;
    }

    /* renamed from: C */
    public final String m5973C() {
        return this.zzz;
    }

    /* renamed from: C1 */
    public final long m5971C1() {
        return this.zzk;
    }

    /* renamed from: D */
    public final String m5970D() {
        return this.zzae;
    }

    /* renamed from: D1 */
    public final long m5968D1() {
        return this.zzy;
    }

    /* renamed from: E */
    public final String m5967E() {
        return this.zzs;
    }

    /* renamed from: E1 */
    public final C3686b4 m5965E1(int i) {
        return (C3686b4) this.zzi.get(i);
    }

    /* renamed from: F */
    public final List m5964F() {
        return this.zzH;
    }

    /* renamed from: G */
    public final List m5961G() {
        return this.zzi;
    }

    /* renamed from: H */
    public final List m5958H() {
        return this.zzj;
    }

    /* renamed from: H1 */
    public final C3986v4 m5956H1(int i) {
        return (C3986v4) this.zzj.get(i);
    }

    /* renamed from: I1 */
    public final String m5953I1() {
        return this.zzS;
    }

    /* renamed from: J1 */
    public final String m5950J1() {
        return this.zzv;
    }

    /* renamed from: K1 */
    public final String m5947K1() {
        return this.zzB;
    }

    /* renamed from: R */
    public final int m5934R() {
        return this.zzJ;
    }

    /* renamed from: R0 */
    public final int m5933R0() {
        return this.zzD;
    }

    /* renamed from: S0 */
    public final void m5931S0() {
        AbstractC4047z7 z7Var = this.zzi;
        if (!z7Var.mo5461e()) {
            this.zzi = AbstractC3974u7.m5664n(z7Var);
        }
    }

    /* renamed from: T0 */
    public final void m5929T0() {
        AbstractC4047z7 z7Var = this.zzj;
        if (!z7Var.mo5461e()) {
            this.zzj = AbstractC3974u7.m5664n(z7Var);
        }
    }

    /* renamed from: U0 */
    public final boolean m5927U0() {
        return (this.zzf & 1073741824) != 0;
    }

    /* renamed from: V0 */
    public final boolean m5925V0() {
        return (this.zzf & 33554432) != 0;
    }

    /* renamed from: W0 */
    public final boolean m5923W0() {
        return (this.zzf & 1048576) != 0;
    }

    /* renamed from: X0 */
    public final boolean m5921X0() {
        return (this.zzf & 536870912) != 0;
    }

    /* renamed from: Y0 */
    public final boolean m5919Y0() {
        return (this.zzg & RecyclerView.AbstractC0155d0.FLAG_IGNORE) != 0;
    }

    /* renamed from: Z0 */
    public final boolean m5917Z0() {
        return (this.zzf & 524288) != 0;
    }

    /* renamed from: a1 */
    public final boolean m5915a1() {
        return (this.zzg & 16) != 0;
    }

    /* renamed from: b1 */
    public final boolean m5913b1() {
        return (this.zzf & 8) != 0;
    }

    /* renamed from: c1 */
    public final boolean m5911c1() {
        return (this.zzf & 16384) != 0;
    }

    /* renamed from: d1 */
    public final boolean m5909d1() {
        return (this.zzf & 131072) != 0;
    }

    /* renamed from: e1 */
    public final boolean m5907e1() {
        return (this.zzf & 32) != 0;
    }

    /* renamed from: f1 */
    public final boolean m5905f1() {
        return (this.zzf & 16) != 0;
    }

    /* renamed from: g1 */
    public final boolean m5903g1() {
        return (this.zzf & 1) != 0;
    }

    /* renamed from: h1 */
    public final boolean m5901h1() {
        return (this.zzg & 2) != 0;
    }

    /* renamed from: i1 */
    public final boolean m5899i1() {
        return (this.zzf & 8388608) != 0;
    }

    /* renamed from: j1 */
    public final boolean m5897j1() {
        return (this.zzg & RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST) != 0;
    }

    /* renamed from: k1 */
    public final boolean m5895k1() {
        return (this.zzf & 4) != 0;
    }

    /* renamed from: l1 */
    public final boolean m5893l1() {
        return (this.zzf & 1024) != 0;
    }

    /* renamed from: m1 */
    public final boolean m5891m1() {
        return (this.zzf & 2) != 0;
    }

    /* renamed from: n1 */
    public final boolean m5889n1() {
        return (this.zzf & 32768) != 0;
    }

    /* renamed from: o1 */
    public final int m5887o1() {
        return this.zzi.size();
    }

    /* renamed from: p1 */
    public final int m5885p1() {
        return this.zzh;
    }

    /* renamed from: q0 */
    public final boolean m5884q0() {
        return this.zzA;
    }

    /* renamed from: q1 */
    public final int m5883q1() {
        return this.zzR;
    }

    @Override // tencent.p465o7.AbstractC3974u7
    /* renamed from: r */
    public final Object mo5488r(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C3751f9(zze, "\u00014\u0000\u0002\u0001A4\u0000\u0005\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဂ\u0001\u0005ဂ\u0002\u0006ဂ\u0003\u0007ဂ\u0005\bဈ\u0006\tဈ\u0007\nဈ\b\u000bဈ\t\fင\n\rဈ\u000b\u000eဈ\f\u0010ဈ\r\u0011ဂ\u000e\u0012ဂ\u000f\u0013ဈ\u0010\u0014ဇ\u0011\u0015ဈ\u0012\u0016ဂ\u0013\u0017င\u0014\u0018ဈ\u0015\u0019ဈ\u0016\u001aဂ\u0004\u001cဇ\u0017\u001d\u001b\u001eဈ\u0018\u001fင\u0019 င\u001a!င\u001b\"ဈ\u001c#ဂ\u001d$ဂ\u001e%ဈ\u001f&ဈ 'င!)ဈ\",ဉ#-\u001d.ဂ$/ဂ%2ဈ&4ဈ'5ဌ(7ဇ)9ဈ*:ဇ+;ဉ,?ဈ-@\u001aAဈ.", new Object[]{"zzf", "zzg", "zzh", "zzi", C3686b4.class, "zzj", C3986v4.class, "zzk", "zzl", "zzm", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", "zzB", "zzC", "zzD", "zzE", "zzF", "zzn", "zzG", "zzH", C4015x3.class, "zzI", "zzJ", "zzK", "zzL", "zzM", "zzN", "zzO", "zzP", "zzQ", "zzR", "zzS", "zzT", "zzU", "zzV", "zzW", "zzX", "zzY", "zzZ", C3955t3.f16086a, "zzaa", "zzab", "zzac", "zzad", "zzae", "zzaf", "zzag"});
        }
        if (i2 == 3) {
            return new C3851m4();
        }
        if (i2 == 4) {
            return new C3836l4(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zze;
    }

    /* renamed from: r0 */
    public final boolean m5882r0() {
        return this.zzG;
    }

    /* renamed from: r1 */
    public final int m5881r1() {
        return this.zzt;
    }

    /* renamed from: s */
    public final String m5880s() {
        return this.zzu;
    }

    /* renamed from: s1 */
    public final int m5878s1() {
        return this.zzj.size();
    }

    /* renamed from: t */
    public final String m5877t() {
        return this.zzw;
    }

    /* renamed from: t1 */
    public final long m5875t1() {
        return this.zzO;
    }

    /* renamed from: u */
    public final String m5874u() {
        return this.zzY;
    }

    /* renamed from: u1 */
    public final long m5872u1() {
        return this.zzN;
    }

    /* renamed from: v */
    public final String m5871v() {
        return this.zzr;
    }

    /* renamed from: v1 */
    public final long m5869v1() {
        return this.zzC;
    }

    /* renamed from: w */
    public final String m5868w() {
        return this.zzP;
    }

    /* renamed from: w1 */
    public final long m5866w1() {
        return this.zzV;
    }

    /* renamed from: x */
    public final String m5865x() {
        return this.zzI;
    }

    /* renamed from: x1 */
    public final long m5863x1() {
        return this.zzm;
    }

    /* renamed from: y */
    public final String m5862y() {
        return this.zzF;
    }

    /* renamed from: y1 */
    public final long m5860y1() {
        return this.zzx;
    }

    /* renamed from: z */
    public final String m5859z() {
        return this.zzE;
    }

    /* renamed from: z1 */
    public final long m5857z1() {
        return this.zzo;
    }
}
