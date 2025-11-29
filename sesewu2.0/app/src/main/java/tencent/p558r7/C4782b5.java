package tencent.p558r7;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.r7.b5 */
/* loaded from: classes.dex */
public final class C4782b5 {

    /* renamed from: A */
    public long f18688A;

    /* renamed from: B */
    public long f18689B;

    /* renamed from: C */
    public String f18690C;

    /* renamed from: D */
    public boolean f18691D;

    /* renamed from: E */
    public long f18692E;

    /* renamed from: F */
    public long f18693F;

    /* renamed from: a */
    public final C4866i5 f18694a;

    /* renamed from: b */
    public final String f18695b;

    /* renamed from: c */
    public String f18696c;

    /* renamed from: d */
    public String f18697d;

    /* renamed from: e */
    public String f18698e;

    /* renamed from: f */
    public String f18699f;

    /* renamed from: g */
    public long f18700g;

    /* renamed from: h */
    public long f18701h;

    /* renamed from: i */
    public long f18702i;

    /* renamed from: j */
    public String f18703j;

    /* renamed from: k */
    public long f18704k;

    /* renamed from: l */
    public String f18705l;

    /* renamed from: m */
    public long f18706m;

    /* renamed from: n */
    public long f18707n;

    /* renamed from: o */
    public boolean f18708o;

    /* renamed from: p */
    public long f18709p;

    /* renamed from: q */
    public boolean f18710q;

    /* renamed from: r */
    public String f18711r;

    /* renamed from: s */
    public Boolean f18712s;

    /* renamed from: t */
    public long f18713t;

    /* renamed from: u */
    public List f18714u;

    /* renamed from: v */
    public String f18715v;

    /* renamed from: w */
    public long f18716w;

    /* renamed from: x */
    public long f18717x;

    /* renamed from: y */
    public long f18718y;

    /* renamed from: z */
    public long f18719z;

    public C4782b5(C4866i5 i5Var, String str) {
        Objects.requireNonNull(i5Var, "null reference");
        C5817h0.m2436n(str);
        this.f18694a = i5Var;
        this.f18695b = str;
        i5Var.mo4177a().mo4266h();
    }

    /* renamed from: A */
    public final boolean m4332A() {
        this.f18694a.mo4177a().mo4266h();
        return this.f18708o;
    }

    /* renamed from: B */
    public final long m4331B() {
        this.f18694a.mo4177a().mo4266h();
        return this.f18704k;
    }

    /* renamed from: C */
    public final long m4330C() {
        this.f18694a.mo4177a().mo4266h();
        return this.f18692E;
    }

    /* renamed from: D */
    public final long m4329D() {
        this.f18694a.mo4177a().mo4266h();
        return this.f18707n;
    }

    /* renamed from: E */
    public final long m4328E() {
        this.f18694a.mo4177a().mo4266h();
        return this.f18713t;
    }

    /* renamed from: F */
    public final long m4327F() {
        this.f18694a.mo4177a().mo4266h();
        return this.f18693F;
    }

    /* renamed from: G */
    public final long m4326G() {
        this.f18694a.mo4177a().mo4266h();
        return this.f18706m;
    }

    /* renamed from: H */
    public final long m4325H() {
        this.f18694a.mo4177a().mo4266h();
        return this.f18702i;
    }

    /* renamed from: I */
    public final long m4324I() {
        this.f18694a.mo4177a().mo4266h();
        return this.f18700g;
    }

    /* renamed from: J */
    public final long m4323J() {
        this.f18694a.mo4177a().mo4266h();
        return this.f18701h;
    }

    /* renamed from: K */
    public final String m4322K() {
        this.f18694a.mo4177a().mo4266h();
        return this.f18711r;
    }

    /* renamed from: L */
    public final String m4321L() {
        this.f18694a.mo4177a().mo4266h();
        String str = this.f18690C;
        m4298q(null);
        return str;
    }

    /* renamed from: M */
    public final String m4320M() {
        this.f18694a.mo4177a().mo4266h();
        return this.f18695b;
    }

    /* renamed from: N */
    public final String m4319N() {
        this.f18694a.mo4177a().mo4266h();
        return this.f18696c;
    }

    /* renamed from: O */
    public final String m4318O() {
        this.f18694a.mo4177a().mo4266h();
        return this.f18705l;
    }

    /* renamed from: P */
    public final String m4317P() {
        this.f18694a.mo4177a().mo4266h();
        return this.f18703j;
    }

    /* renamed from: Q */
    public final String m4316Q() {
        this.f18694a.mo4177a().mo4266h();
        return this.f18699f;
    }

    /* renamed from: R */
    public final String m4315R() {
        this.f18694a.mo4177a().mo4266h();
        return this.f18697d;
    }

    /* renamed from: a */
    public final List m4314a() {
        this.f18694a.mo4177a().mo4266h();
        return this.f18714u;
    }

    /* renamed from: b */
    public final void m4313b() {
        this.f18694a.mo4177a().mo4266h();
        long j = this.f18700g + 1;
        if (j > 2147483647L) {
            this.f18694a.mo4174d().f19581i.m3908b("Bundle index overflow. appId", C5068z3.m3890t(this.f18695b));
            j = 0;
        }
        this.f18691D = true;
        this.f18700g = j;
    }

    /* renamed from: c */
    public final void m4312c(String str) {
        this.f18694a.mo4177a().mo4266h();
        if (true == TextUtils.isEmpty(str)) {
            str = null;
        }
        this.f18691D |= true ^ C4943oa.m4013Z(this.f18711r, str);
        this.f18711r = str;
    }

    /* renamed from: d */
    public final void m4311d(boolean z) {
        this.f18694a.mo4177a().mo4266h();
        this.f18691D |= this.f18710q != z;
        this.f18710q = z;
    }

    /* renamed from: e */
    public final void m4310e(long j) {
        this.f18694a.mo4177a().mo4266h();
        this.f18691D |= this.f18709p != j;
        this.f18709p = j;
    }

    /* renamed from: f */
    public final void m4309f(String str) {
        this.f18694a.mo4177a().mo4266h();
        this.f18691D |= !C4943oa.m4013Z(this.f18696c, str);
        this.f18696c = str;
    }

    /* renamed from: g */
    public final void m4308g(String str) {
        this.f18694a.mo4177a().mo4266h();
        this.f18691D |= !C4943oa.m4013Z(this.f18705l, str);
        this.f18705l = str;
    }

    /* renamed from: h */
    public final void m4307h(String str) {
        this.f18694a.mo4177a().mo4266h();
        this.f18691D |= !C4943oa.m4013Z(this.f18703j, str);
        this.f18703j = str;
    }

    /* renamed from: i */
    public final void m4306i(long j) {
        this.f18694a.mo4177a().mo4266h();
        this.f18691D |= this.f18704k != j;
        this.f18704k = j;
    }

    /* renamed from: j */
    public final void m4305j(long j) {
        this.f18694a.mo4177a().mo4266h();
        this.f18691D |= this.f18692E != j;
        this.f18692E = j;
    }

    /* renamed from: k */
    public final void m4304k(long j) {
        this.f18694a.mo4177a().mo4266h();
        this.f18691D |= this.f18707n != j;
        this.f18707n = j;
    }

    /* renamed from: l */
    public final void m4303l(long j) {
        this.f18694a.mo4177a().mo4266h();
        this.f18691D |= this.f18713t != j;
        this.f18713t = j;
    }

    /* renamed from: m */
    public final void m4302m(long j) {
        this.f18694a.mo4177a().mo4266h();
        this.f18691D |= this.f18693F != j;
        this.f18693F = j;
    }

    /* renamed from: n */
    public final void m4301n(String str) {
        this.f18694a.mo4177a().mo4266h();
        this.f18691D |= !C4943oa.m4013Z(this.f18699f, str);
        this.f18699f = str;
    }

    /* renamed from: o */
    public final void m4300o(String str) {
        this.f18694a.mo4177a().mo4266h();
        if (true == TextUtils.isEmpty(str)) {
            str = null;
        }
        this.f18691D |= true ^ C4943oa.m4013Z(this.f18697d, str);
        this.f18697d = str;
    }

    /* renamed from: p */
    public final void m4299p(long j) {
        this.f18694a.mo4177a().mo4266h();
        this.f18691D |= this.f18706m != j;
        this.f18706m = j;
    }

    /* renamed from: q */
    public final void m4298q(String str) {
        this.f18694a.mo4177a().mo4266h();
        this.f18691D |= !C4943oa.m4013Z(this.f18690C, str);
        this.f18690C = str;
    }

    /* renamed from: r */
    public final long m4297r() {
        this.f18694a.mo4177a().mo4266h();
        return this.f18709p;
    }

    /* renamed from: s */
    public final void m4296s(long j) {
        this.f18694a.mo4177a().mo4266h();
        this.f18691D |= this.f18702i != j;
        this.f18702i = j;
    }

    /* renamed from: t */
    public final void m4295t(long j) {
        boolean z = true;
        C5817h0.m2454h(j >= 0);
        this.f18694a.mo4177a().mo4266h();
        boolean z2 = this.f18691D;
        if (this.f18700g == j) {
            z = false;
        }
        this.f18691D = z2 | z;
        this.f18700g = j;
    }

    /* renamed from: u */
    public final void m4294u(long j) {
        this.f18694a.mo4177a().mo4266h();
        this.f18691D |= this.f18701h != j;
        this.f18701h = j;
    }

    /* renamed from: v */
    public final void m4293v(boolean z) {
        this.f18694a.mo4177a().mo4266h();
        this.f18691D |= this.f18708o != z;
        this.f18708o = z;
    }

    /* renamed from: w */
    public final void m4292w(String str) {
        this.f18694a.mo4177a().mo4266h();
        this.f18691D |= !C4943oa.m4013Z(this.f18698e, str);
        this.f18698e = str;
    }

    /* renamed from: x */
    public final void m4291x(List list) {
        this.f18694a.mo4177a().mo4266h();
        List list2 = this.f18714u;
        if (list2 != null || list != null) {
            if (list2 == null || !list2.equals(list)) {
                this.f18691D = true;
                this.f18714u = list != null ? new ArrayList(list) : null;
            }
        }
    }

    /* renamed from: y */
    public final void m4290y(String str) {
        this.f18694a.mo4177a().mo4266h();
        this.f18691D |= !C4943oa.m4013Z(this.f18715v, str);
        this.f18715v = str;
    }

    /* renamed from: z */
    public final boolean m4289z() {
        this.f18694a.mo4177a().mo4266h();
        return this.f18710q;
    }
}
