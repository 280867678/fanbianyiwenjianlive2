package com.xiaomi.push;

import com.amazonaws.services.p092s3.internal.Constants;
import java.io.Serializable;
import java.util.BitSet;

/* renamed from: com.xiaomi.push.ig */
/* loaded from: classes3.dex */
public class C17050ig implements AbstractC17060iq<C17050ig, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public int f54198a;

    /* renamed from: a */
    public long f54199a;

    /* renamed from: a */
    public C17037hu f54200a;

    /* renamed from: a */
    public String f54201a;

    /* renamed from: a */
    private BitSet f54202a = new BitSet(5);

    /* renamed from: b */
    public int f54203b;

    /* renamed from: b */
    public long f54204b;

    /* renamed from: b */
    public String f54205b;

    /* renamed from: c */
    public long f54206c;

    /* renamed from: c */
    public String f54207c;

    /* renamed from: d */
    public String f54208d;

    /* renamed from: e */
    public String f54209e;

    /* renamed from: f */
    public String f54210f;

    /* renamed from: g */
    public String f54211g;

    /* renamed from: h */
    public String f54212h;

    /* renamed from: i */
    public String f54213i;

    /* renamed from: j */
    public String f54214j;

    /* renamed from: k */
    public String f54215k;

    /* renamed from: l */
    public String f54216l;

    /* renamed from: m */
    private static final C17019hc f54184m = new C17019hc("XmPushActionRegistrationResult");

    /* renamed from: n */
    private static final C17008gv f54185n = new C17008gv("", (byte) 11, 1);

    /* renamed from: o */
    private static final C17008gv f54186o = new C17008gv("", (byte) 12, 2);

    /* renamed from: p */
    private static final C17008gv f54187p = new C17008gv("", (byte) 11, 3);

    /* renamed from: q */
    private static final C17008gv f54188q = new C17008gv("", (byte) 11, 4);

    /* renamed from: r */
    private static final C17008gv f54189r = new C17008gv("", (byte) 10, 6);

    /* renamed from: s */
    private static final C17008gv f54190s = new C17008gv("", (byte) 11, 7);

    /* renamed from: t */
    private static final C17008gv f54191t = new C17008gv("", (byte) 11, 8);

    /* renamed from: u */
    private static final C17008gv f54192u = new C17008gv("", (byte) 11, 9);

    /* renamed from: v */
    private static final C17008gv f54193v = new C17008gv("", (byte) 11, 10);

    /* renamed from: w */
    private static final C17008gv f54194w = new C17008gv("", (byte) 10, 11);

    /* renamed from: x */
    private static final C17008gv f54195x = new C17008gv("", (byte) 11, 12);

    /* renamed from: y */
    private static final C17008gv f54196y = new C17008gv("", (byte) 11, 13);

    /* renamed from: z */
    private static final C17008gv f54197z = new C17008gv("", (byte) 10, 14);

    /* renamed from: A */
    private static final C17008gv f54179A = new C17008gv("", (byte) 11, 15);

    /* renamed from: B */
    private static final C17008gv f54180B = new C17008gv("", (byte) 8, 16);

    /* renamed from: C */
    private static final C17008gv f54181C = new C17008gv("", (byte) 11, 17);

    /* renamed from: D */
    private static final C17008gv f54182D = new C17008gv("", (byte) 8, 18);

    /* renamed from: E */
    private static final C17008gv f54183E = new C17008gv("", (byte) 11, 19);

    /* renamed from: a */
    public int compareTo(C17050ig igVar) {
        int a;
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        int a8;
        int a9;
        int a10;
        int a11;
        int a12;
        int a13;
        int a14;
        int a15;
        int a16;
        int a17;
        int a18;
        if (!getClass().equals(igVar.getClass())) {
            return getClass().getName().compareTo(igVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m19884a()).compareTo(Boolean.valueOf(igVar.m19884a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m19884a() && (a18 = C17002gq.m20334a(this.f54201a, igVar.f54201a)) != 0) {
            return a18;
        }
        int compareTo2 = Boolean.valueOf(m19879b()).compareTo(Boolean.valueOf(igVar.m19879b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m19879b() && (a17 = C17002gq.m20335a(this.f54200a, igVar.f54200a)) != 0) {
            return a17;
        }
        int compareTo3 = Boolean.valueOf(m19877c()).compareTo(Boolean.valueOf(igVar.m19877c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m19877c() && (a16 = C17002gq.m20334a(this.f54205b, igVar.f54205b)) != 0) {
            return a16;
        }
        int compareTo4 = Boolean.valueOf(m19875d()).compareTo(Boolean.valueOf(igVar.m19875d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (m19875d() && (a15 = C17002gq.m20334a(this.f54207c, igVar.f54207c)) != 0) {
            return a15;
        }
        int compareTo5 = Boolean.valueOf(m19873e()).compareTo(Boolean.valueOf(igVar.m19873e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (m19873e() && (a14 = C17002gq.m20336a(this.f54199a, igVar.f54199a)) != 0) {
            return a14;
        }
        int compareTo6 = Boolean.valueOf(m19871f()).compareTo(Boolean.valueOf(igVar.m19871f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (m19871f() && (a13 = C17002gq.m20334a(this.f54208d, igVar.f54208d)) != 0) {
            return a13;
        }
        int compareTo7 = Boolean.valueOf(m19870g()).compareTo(Boolean.valueOf(igVar.m19870g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (m19870g() && (a12 = C17002gq.m20334a(this.f54209e, igVar.f54209e)) != 0) {
            return a12;
        }
        int compareTo8 = Boolean.valueOf(m19869h()).compareTo(Boolean.valueOf(igVar.m19869h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (m19869h() && (a11 = C17002gq.m20334a(this.f54210f, igVar.f54210f)) != 0) {
            return a11;
        }
        int compareTo9 = Boolean.valueOf(m19868i()).compareTo(Boolean.valueOf(igVar.m19868i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (m19868i() && (a10 = C17002gq.m20334a(this.f54211g, igVar.f54211g)) != 0) {
            return a10;
        }
        int compareTo10 = Boolean.valueOf(m19867j()).compareTo(Boolean.valueOf(igVar.m19867j()));
        if (compareTo10 != 0) {
            return compareTo10;
        }
        if (m19867j() && (a9 = C17002gq.m20336a(this.f54204b, igVar.f54204b)) != 0) {
            return a9;
        }
        int compareTo11 = Boolean.valueOf(m19866k()).compareTo(Boolean.valueOf(igVar.m19866k()));
        if (compareTo11 != 0) {
            return compareTo11;
        }
        if (m19866k() && (a8 = C17002gq.m20334a(this.f54212h, igVar.f54212h)) != 0) {
            return a8;
        }
        int compareTo12 = Boolean.valueOf(m19865l()).compareTo(Boolean.valueOf(igVar.m19865l()));
        if (compareTo12 != 0) {
            return compareTo12;
        }
        if (m19865l() && (a7 = C17002gq.m20334a(this.f54213i, igVar.f54213i)) != 0) {
            return a7;
        }
        int compareTo13 = Boolean.valueOf(m19864m()).compareTo(Boolean.valueOf(igVar.m19864m()));
        if (compareTo13 != 0) {
            return compareTo13;
        }
        if (m19864m() && (a6 = C17002gq.m20336a(this.f54206c, igVar.f54206c)) != 0) {
            return a6;
        }
        int compareTo14 = Boolean.valueOf(m19863n()).compareTo(Boolean.valueOf(igVar.m19863n()));
        if (compareTo14 != 0) {
            return compareTo14;
        }
        if (m19863n() && (a5 = C17002gq.m20334a(this.f54214j, igVar.f54214j)) != 0) {
            return a5;
        }
        int compareTo15 = Boolean.valueOf(m19862o()).compareTo(Boolean.valueOf(igVar.m19862o()));
        if (compareTo15 != 0) {
            return compareTo15;
        }
        if (m19862o() && (a4 = C17002gq.m20337a(this.f54198a, igVar.f54198a)) != 0) {
            return a4;
        }
        int compareTo16 = Boolean.valueOf(m19861p()).compareTo(Boolean.valueOf(igVar.m19861p()));
        if (compareTo16 != 0) {
            return compareTo16;
        }
        if (m19861p() && (a3 = C17002gq.m20334a(this.f54215k, igVar.f54215k)) != 0) {
            return a3;
        }
        int compareTo17 = Boolean.valueOf(m19860q()).compareTo(Boolean.valueOf(igVar.m19860q()));
        if (compareTo17 != 0) {
            return compareTo17;
        }
        if (m19860q() && (a2 = C17002gq.m20337a(this.f54203b, igVar.f54203b)) != 0) {
            return a2;
        }
        int compareTo18 = Boolean.valueOf(m19859r()).compareTo(Boolean.valueOf(igVar.m19859r()));
        if (compareTo18 != 0) {
            return compareTo18;
        }
        if (!m19859r() || (a = C17002gq.m20334a(this.f54216l, igVar.f54216l)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public long m19887a() {
        return this.f54199a;
    }

    /* renamed from: a */
    public String m19886a() {
        return this.f54205b;
    }

    /* renamed from: a */
    public void m19885a() {
        if (this.f54205b == null) {
            throw new C17074jc("Required field 'id' was not present! Struct: " + toString());
        } else if (this.f54207c == null) {
            throw new C17074jc("Required field 'appId' was not present! Struct: " + toString());
        }
    }

    @Override // com.xiaomi.push.AbstractC17060iq
    /* renamed from: a */
    public void mo19720a(AbstractC17015gz gzVar) {
        gzVar.mo19672f();
        while (true) {
            C17008gv h = gzVar.mo19670h();
            if (h.f53527b == 0) {
                gzVar.mo19671g();
                if (m19873e()) {
                    m19885a();
                    return;
                }
                throw new C17074jc("Required field 'errorCode' was not found in serialized data! Struct: " + toString());
            }
            switch (h.f53528c) {
                case 1:
                    if (h.f53527b == 11) {
                        this.f54201a = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 2:
                    if (h.f53527b == 12) {
                        this.f54200a = new C17037hu();
                        this.f54200a.mo19720a(gzVar);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 3:
                    if (h.f53527b == 11) {
                        this.f54205b = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 4:
                    if (h.f53527b == 11) {
                        this.f54207c = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 6:
                    if (h.f53527b == 10) {
                        this.f54199a = gzVar.mo19661t();
                        m19881a(true);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 7:
                    if (h.f53527b == 11) {
                        this.f54208d = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 8:
                    if (h.f53527b == 11) {
                        this.f54209e = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 9:
                    if (h.f53527b == 11) {
                        this.f54210f = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 10:
                    if (h.f53527b == 11) {
                        this.f54211g = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 11:
                    if (h.f53527b == 10) {
                        this.f54204b = gzVar.mo19661t();
                        m19878b(true);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 12:
                    if (h.f53527b == 11) {
                        this.f54212h = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 13:
                    if (h.f53527b == 11) {
                        this.f54213i = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 14:
                    if (h.f53527b == 10) {
                        this.f54206c = gzVar.mo19661t();
                        m19876c(true);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 15:
                    if (h.f53527b == 11) {
                        this.f54214j = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 16:
                    if (h.f53527b == 8) {
                        this.f54198a = gzVar.mo19662s();
                        m19874d(true);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 17:
                    if (h.f53527b == 11) {
                        this.f54215k = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 18:
                    if (h.f53527b == 8) {
                        this.f54203b = gzVar.mo19662s();
                        m19872e(true);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 19:
                    if (h.f53527b == 11) {
                        this.f54216l = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
            }
            C17017ha.m20312a(gzVar, h.f53527b);
            gzVar.mo19669i();
        }
    }

    /* renamed from: a */
    public void m19881a(boolean z) {
        this.f54202a.set(0, z);
    }

    /* renamed from: a */
    public boolean m19884a() {
        return this.f54201a != null;
    }

    /* renamed from: a */
    public boolean m19882a(C17050ig igVar) {
        if (igVar == null) {
            return false;
        }
        boolean a = m19884a();
        boolean a2 = igVar.m19884a();
        if ((a || a2) && (!a || !a2 || !this.f54201a.equals(igVar.f54201a))) {
            return false;
        }
        boolean b = m19879b();
        boolean b2 = igVar.m19879b();
        if ((b || b2) && (!b || !b2 || !this.f54200a.m20139a(igVar.f54200a))) {
            return false;
        }
        boolean c = m19877c();
        boolean c2 = igVar.m19877c();
        if ((c || c2) && (!c || !c2 || !this.f54205b.equals(igVar.f54205b))) {
            return false;
        }
        boolean d = m19875d();
        boolean d2 = igVar.m19875d();
        if (((d || d2) && (!d || !d2 || !this.f54207c.equals(igVar.f54207c))) || this.f54199a != igVar.f54199a) {
            return false;
        }
        boolean f = m19871f();
        boolean f2 = igVar.m19871f();
        if ((f || f2) && (!f || !f2 || !this.f54208d.equals(igVar.f54208d))) {
            return false;
        }
        boolean g = m19870g();
        boolean g2 = igVar.m19870g();
        if ((g || g2) && (!g || !g2 || !this.f54209e.equals(igVar.f54209e))) {
            return false;
        }
        boolean h = m19869h();
        boolean h2 = igVar.m19869h();
        if ((h || h2) && (!h || !h2 || !this.f54210f.equals(igVar.f54210f))) {
            return false;
        }
        boolean i = m19868i();
        boolean i2 = igVar.m19868i();
        if ((i || i2) && (!i || !i2 || !this.f54211g.equals(igVar.f54211g))) {
            return false;
        }
        boolean j = m19867j();
        boolean j2 = igVar.m19867j();
        if ((j || j2) && (!j || !j2 || this.f54204b != igVar.f54204b)) {
            return false;
        }
        boolean k = m19866k();
        boolean k2 = igVar.m19866k();
        if ((k || k2) && (!k || !k2 || !this.f54212h.equals(igVar.f54212h))) {
            return false;
        }
        boolean l = m19865l();
        boolean l2 = igVar.m19865l();
        if ((l || l2) && (!l || !l2 || !this.f54213i.equals(igVar.f54213i))) {
            return false;
        }
        boolean m = m19864m();
        boolean m2 = igVar.m19864m();
        if ((m || m2) && (!m || !m2 || this.f54206c != igVar.f54206c)) {
            return false;
        }
        boolean n = m19863n();
        boolean n2 = igVar.m19863n();
        if ((n || n2) && (!n || !n2 || !this.f54214j.equals(igVar.f54214j))) {
            return false;
        }
        boolean o = m19862o();
        boolean o2 = igVar.m19862o();
        if ((o || o2) && (!o || !o2 || this.f54198a != igVar.f54198a)) {
            return false;
        }
        boolean p = m19861p();
        boolean p2 = igVar.m19861p();
        if ((p || p2) && (!p || !p2 || !this.f54215k.equals(igVar.f54215k))) {
            return false;
        }
        boolean q = m19860q();
        boolean q2 = igVar.m19860q();
        if ((q || q2) && (!q || !q2 || this.f54203b != igVar.f54203b)) {
            return false;
        }
        boolean r = m19859r();
        boolean r2 = igVar.m19859r();
        if (r || r2) {
            return r && r2 && this.f54216l.equals(igVar.f54216l);
        }
        return true;
    }

    /* renamed from: b */
    public String m19880b() {
        return this.f54211g;
    }

    @Override // com.xiaomi.push.AbstractC17060iq
    /* renamed from: b */
    public void mo19719b(AbstractC17015gz gzVar) {
        m19885a();
        gzVar.mo19685a(f54184m);
        if (this.f54201a != null && m19884a()) {
            gzVar.mo19688a(f54185n);
            gzVar.mo19684a(this.f54201a);
            gzVar.mo19679b();
        }
        if (this.f54200a != null && m19879b()) {
            gzVar.mo19688a(f54186o);
            this.f54200a.mo19719b(gzVar);
            gzVar.mo19679b();
        }
        if (this.f54205b != null) {
            gzVar.mo19688a(f54187p);
            gzVar.mo19684a(this.f54205b);
            gzVar.mo19679b();
        }
        if (this.f54207c != null) {
            gzVar.mo19688a(f54188q);
            gzVar.mo19684a(this.f54207c);
            gzVar.mo19679b();
        }
        gzVar.mo19688a(f54189r);
        gzVar.mo19689a(this.f54199a);
        gzVar.mo19679b();
        if (this.f54208d != null && m19871f()) {
            gzVar.mo19688a(f54190s);
            gzVar.mo19684a(this.f54208d);
            gzVar.mo19679b();
        }
        if (this.f54209e != null && m19870g()) {
            gzVar.mo19688a(f54191t);
            gzVar.mo19684a(this.f54209e);
            gzVar.mo19679b();
        }
        if (this.f54210f != null && m19869h()) {
            gzVar.mo19688a(f54192u);
            gzVar.mo19684a(this.f54210f);
            gzVar.mo19679b();
        }
        if (this.f54211g != null && m19868i()) {
            gzVar.mo19688a(f54193v);
            gzVar.mo19684a(this.f54211g);
            gzVar.mo19679b();
        }
        if (m19867j()) {
            gzVar.mo19688a(f54194w);
            gzVar.mo19689a(this.f54204b);
            gzVar.mo19679b();
        }
        if (this.f54212h != null && m19866k()) {
            gzVar.mo19688a(f54195x);
            gzVar.mo19684a(this.f54212h);
            gzVar.mo19679b();
        }
        if (this.f54213i != null && m19865l()) {
            gzVar.mo19688a(f54196y);
            gzVar.mo19684a(this.f54213i);
            gzVar.mo19679b();
        }
        if (m19864m()) {
            gzVar.mo19688a(f54197z);
            gzVar.mo19689a(this.f54206c);
            gzVar.mo19679b();
        }
        if (this.f54214j != null && m19863n()) {
            gzVar.mo19688a(f54179A);
            gzVar.mo19684a(this.f54214j);
            gzVar.mo19679b();
        }
        if (m19862o()) {
            gzVar.mo19688a(f54180B);
            gzVar.mo19690a(this.f54198a);
            gzVar.mo19679b();
        }
        if (this.f54215k != null && m19861p()) {
            gzVar.mo19688a(f54181C);
            gzVar.mo19684a(this.f54215k);
            gzVar.mo19679b();
        }
        if (m19860q()) {
            gzVar.mo19688a(f54182D);
            gzVar.mo19690a(this.f54203b);
            gzVar.mo19679b();
        }
        if (this.f54216l != null && m19859r()) {
            gzVar.mo19688a(f54183E);
            gzVar.mo19684a(this.f54216l);
            gzVar.mo19679b();
        }
        gzVar.mo19677c();
        gzVar.mo19692a();
    }

    /* renamed from: b */
    public void m19878b(boolean z) {
        this.f54202a.set(1, z);
    }

    /* renamed from: b */
    public boolean m19879b() {
        return this.f54200a != null;
    }

    /* renamed from: c */
    public void m19876c(boolean z) {
        this.f54202a.set(2, z);
    }

    /* renamed from: c */
    public boolean m19877c() {
        return this.f54205b != null;
    }

    /* renamed from: d */
    public void m19874d(boolean z) {
        this.f54202a.set(3, z);
    }

    /* renamed from: d */
    public boolean m19875d() {
        return this.f54207c != null;
    }

    /* renamed from: e */
    public void m19872e(boolean z) {
        this.f54202a.set(4, z);
    }

    /* renamed from: e */
    public boolean m19873e() {
        return this.f54202a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C17050ig)) {
            return m19882a((C17050ig) obj);
        }
        return false;
    }

    /* renamed from: f */
    public boolean m19871f() {
        return this.f54208d != null;
    }

    /* renamed from: g */
    public boolean m19870g() {
        return this.f54209e != null;
    }

    /* renamed from: h */
    public boolean m19869h() {
        return this.f54210f != null;
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: i */
    public boolean m19868i() {
        return this.f54211g != null;
    }

    /* renamed from: j */
    public boolean m19867j() {
        return this.f54202a.get(1);
    }

    /* renamed from: k */
    public boolean m19866k() {
        return this.f54212h != null;
    }

    /* renamed from: l */
    public boolean m19865l() {
        return this.f54213i != null;
    }

    /* renamed from: m */
    public boolean m19864m() {
        return this.f54202a.get(2);
    }

    /* renamed from: n */
    public boolean m19863n() {
        return this.f54214j != null;
    }

    /* renamed from: o */
    public boolean m19862o() {
        return this.f54202a.get(3);
    }

    /* renamed from: p */
    public boolean m19861p() {
        return this.f54215k != null;
    }

    /* renamed from: q */
    public boolean m19860q() {
        return this.f54202a.get(4);
    }

    /* renamed from: r */
    public boolean m19859r() {
        return this.f54216l != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionRegistrationResult(");
        if (m19884a()) {
            sb.append("debug:");
            String str = this.f54201a;
            if (str == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m19879b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            C17037hu huVar = this.f54200a;
            if (huVar == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(huVar);
            }
            z = false;
        }
        if (!z) {
            sb.append(", ");
        }
        sb.append("id:");
        String str2 = this.f54205b;
        if (str2 == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f54207c;
        if (str3 == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("errorCode:");
        sb.append(this.f54199a);
        if (m19871f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f54208d;
            if (str4 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str4);
            }
        }
        if (m19870g()) {
            sb.append(", ");
            sb.append("regId:");
            String str5 = this.f54209e;
            if (str5 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str5);
            }
        }
        if (m19869h()) {
            sb.append(", ");
            sb.append("regSecret:");
            String str6 = this.f54210f;
            if (str6 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str6);
            }
        }
        if (m19868i()) {
            sb.append(", ");
            sb.append("packageName:");
            String str7 = this.f54211g;
            if (str7 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str7);
            }
        }
        if (m19867j()) {
            sb.append(", ");
            sb.append("registeredAt:");
            sb.append(this.f54204b);
        }
        if (m19866k()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str8 = this.f54212h;
            if (str8 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str8);
            }
        }
        if (m19865l()) {
            sb.append(", ");
            sb.append("clientId:");
            String str9 = this.f54213i;
            if (str9 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str9);
            }
        }
        if (m19864m()) {
            sb.append(", ");
            sb.append("costTime:");
            sb.append(this.f54206c);
        }
        if (m19863n()) {
            sb.append(", ");
            sb.append("appVersion:");
            String str10 = this.f54214j;
            if (str10 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str10);
            }
        }
        if (m19862o()) {
            sb.append(", ");
            sb.append("pushSdkVersionCode:");
            sb.append(this.f54198a);
        }
        if (m19861p()) {
            sb.append(", ");
            sb.append("hybridPushEndpoint:");
            String str11 = this.f54215k;
            if (str11 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str11);
            }
        }
        if (m19860q()) {
            sb.append(", ");
            sb.append("appVersionCode:");
            sb.append(this.f54203b);
        }
        if (m19859r()) {
            sb.append(", ");
            sb.append("region:");
            String str12 = this.f54216l;
            if (str12 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str12);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
