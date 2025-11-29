package com.xiaomi.push;

import com.amazonaws.services.p092s3.internal.Constants;
import java.io.Serializable;
import java.util.BitSet;

/* renamed from: com.xiaomi.push.hr */
/* loaded from: classes3.dex */
public class C17034hr implements AbstractC17060iq<C17034hr, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public long f53878a;

    /* renamed from: a */
    public C17035hs f53879a;

    /* renamed from: a */
    public C17037hu f53880a;

    /* renamed from: a */
    public String f53881a;

    /* renamed from: a */
    private BitSet f53882a = new BitSet(4);

    /* renamed from: a */
    public boolean f53883a = false;

    /* renamed from: b */
    public long f53884b;

    /* renamed from: b */
    public String f53885b;

    /* renamed from: c */
    public long f53886c;

    /* renamed from: c */
    public String f53887c;

    /* renamed from: d */
    public String f53888d;

    /* renamed from: e */
    public String f53889e;

    /* renamed from: f */
    public String f53890f;

    /* renamed from: g */
    public String f53891g;

    /* renamed from: h */
    public String f53892h;

    /* renamed from: i */
    public String f53893i;

    /* renamed from: j */
    public String f53894j;

    /* renamed from: k */
    public String f53895k;

    /* renamed from: l */
    public String f53896l;

    /* renamed from: m */
    private static final C17019hc f53864m = new C17019hc("PushMessage");

    /* renamed from: n */
    private static final C17008gv f53865n = new C17008gv("", (byte) 12, 1);

    /* renamed from: o */
    private static final C17008gv f53866o = new C17008gv("", (byte) 11, 2);

    /* renamed from: p */
    private static final C17008gv f53867p = new C17008gv("", (byte) 11, 3);

    /* renamed from: q */
    private static final C17008gv f53868q = new C17008gv("", (byte) 11, 4);

    /* renamed from: r */
    private static final C17008gv f53869r = new C17008gv("", (byte) 10, 5);

    /* renamed from: s */
    private static final C17008gv f53870s = new C17008gv("", (byte) 10, 6);

    /* renamed from: t */
    private static final C17008gv f53871t = new C17008gv("", (byte) 11, 7);

    /* renamed from: u */
    private static final C17008gv f53872u = new C17008gv("", (byte) 11, 8);

    /* renamed from: v */
    private static final C17008gv f53873v = new C17008gv("", (byte) 11, 9);

    /* renamed from: w */
    private static final C17008gv f53874w = new C17008gv("", (byte) 11, 10);

    /* renamed from: x */
    private static final C17008gv f53875x = new C17008gv("", (byte) 11, 11);

    /* renamed from: y */
    private static final C17008gv f53876y = new C17008gv("", (byte) 12, 12);

    /* renamed from: z */
    private static final C17008gv f53877z = new C17008gv("", (byte) 11, 13);

    /* renamed from: A */
    private static final C17008gv f53859A = new C17008gv("", (byte) 2, 14);

    /* renamed from: B */
    private static final C17008gv f53860B = new C17008gv("", (byte) 11, 15);

    /* renamed from: C */
    private static final C17008gv f53861C = new C17008gv("", (byte) 10, 16);

    /* renamed from: D */
    private static final C17008gv f53862D = new C17008gv("", (byte) 11, 20);

    /* renamed from: E */
    private static final C17008gv f53863E = new C17008gv("", (byte) 11, 21);

    /* renamed from: a */
    public int compareTo(C17034hr hrVar) {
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
        if (!getClass().equals(hrVar.getClass())) {
            return getClass().getName().compareTo(hrVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m20213a()).compareTo(Boolean.valueOf(hrVar.m20213a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m20213a() && (a18 = C17002gq.m20335a(this.f53880a, hrVar.f53880a)) != 0) {
            return a18;
        }
        int compareTo2 = Boolean.valueOf(m20208b()).compareTo(Boolean.valueOf(hrVar.m20208b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m20208b() && (a17 = C17002gq.m20334a(this.f53881a, hrVar.f53881a)) != 0) {
            return a17;
        }
        int compareTo3 = Boolean.valueOf(m20205c()).compareTo(Boolean.valueOf(hrVar.m20205c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m20205c() && (a16 = C17002gq.m20334a(this.f53885b, hrVar.f53885b)) != 0) {
            return a16;
        }
        int compareTo4 = Boolean.valueOf(m20203d()).compareTo(Boolean.valueOf(hrVar.m20203d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (m20203d() && (a15 = C17002gq.m20334a(this.f53887c, hrVar.f53887c)) != 0) {
            return a15;
        }
        int compareTo5 = Boolean.valueOf(m20201e()).compareTo(Boolean.valueOf(hrVar.m20201e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (m20201e() && (a14 = C17002gq.m20336a(this.f53878a, hrVar.f53878a)) != 0) {
            return a14;
        }
        int compareTo6 = Boolean.valueOf(m20200f()).compareTo(Boolean.valueOf(hrVar.m20200f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (m20200f() && (a13 = C17002gq.m20336a(this.f53884b, hrVar.f53884b)) != 0) {
            return a13;
        }
        int compareTo7 = Boolean.valueOf(m20199g()).compareTo(Boolean.valueOf(hrVar.m20199g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (m20199g() && (a12 = C17002gq.m20334a(this.f53888d, hrVar.f53888d)) != 0) {
            return a12;
        }
        int compareTo8 = Boolean.valueOf(m20198h()).compareTo(Boolean.valueOf(hrVar.m20198h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (m20198h() && (a11 = C17002gq.m20334a(this.f53889e, hrVar.f53889e)) != 0) {
            return a11;
        }
        int compareTo9 = Boolean.valueOf(m20197i()).compareTo(Boolean.valueOf(hrVar.m20197i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (m20197i() && (a10 = C17002gq.m20334a(this.f53890f, hrVar.f53890f)) != 0) {
            return a10;
        }
        int compareTo10 = Boolean.valueOf(m20196j()).compareTo(Boolean.valueOf(hrVar.m20196j()));
        if (compareTo10 != 0) {
            return compareTo10;
        }
        if (m20196j() && (a9 = C17002gq.m20334a(this.f53891g, hrVar.f53891g)) != 0) {
            return a9;
        }
        int compareTo11 = Boolean.valueOf(m20195k()).compareTo(Boolean.valueOf(hrVar.m20195k()));
        if (compareTo11 != 0) {
            return compareTo11;
        }
        if (m20195k() && (a8 = C17002gq.m20334a(this.f53892h, hrVar.f53892h)) != 0) {
            return a8;
        }
        int compareTo12 = Boolean.valueOf(m20194l()).compareTo(Boolean.valueOf(hrVar.m20194l()));
        if (compareTo12 != 0) {
            return compareTo12;
        }
        if (m20194l() && (a7 = C17002gq.m20335a(this.f53879a, hrVar.f53879a)) != 0) {
            return a7;
        }
        int compareTo13 = Boolean.valueOf(m20193m()).compareTo(Boolean.valueOf(hrVar.m20193m()));
        if (compareTo13 != 0) {
            return compareTo13;
        }
        if (m20193m() && (a6 = C17002gq.m20334a(this.f53893i, hrVar.f53893i)) != 0) {
            return a6;
        }
        int compareTo14 = Boolean.valueOf(m20192n()).compareTo(Boolean.valueOf(hrVar.m20192n()));
        if (compareTo14 != 0) {
            return compareTo14;
        }
        if (m20192n() && (a5 = C17002gq.m20326a(this.f53883a, hrVar.f53883a)) != 0) {
            return a5;
        }
        int compareTo15 = Boolean.valueOf(m20191o()).compareTo(Boolean.valueOf(hrVar.m20191o()));
        if (compareTo15 != 0) {
            return compareTo15;
        }
        if (m20191o() && (a4 = C17002gq.m20334a(this.f53894j, hrVar.f53894j)) != 0) {
            return a4;
        }
        int compareTo16 = Boolean.valueOf(m20190p()).compareTo(Boolean.valueOf(hrVar.m20190p()));
        if (compareTo16 != 0) {
            return compareTo16;
        }
        if (m20190p() && (a3 = C17002gq.m20336a(this.f53886c, hrVar.f53886c)) != 0) {
            return a3;
        }
        int compareTo17 = Boolean.valueOf(m20189q()).compareTo(Boolean.valueOf(hrVar.m20189q()));
        if (compareTo17 != 0) {
            return compareTo17;
        }
        if (m20189q() && (a2 = C17002gq.m20334a(this.f53895k, hrVar.f53895k)) != 0) {
            return a2;
        }
        int compareTo18 = Boolean.valueOf(m20188r()).compareTo(Boolean.valueOf(hrVar.m20188r()));
        if (compareTo18 != 0) {
            return compareTo18;
        }
        if (!m20188r() || (a = C17002gq.m20334a(this.f53896l, hrVar.f53896l)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public long m20216a() {
        return this.f53878a;
    }

    /* renamed from: a */
    public String m20215a() {
        return this.f53881a;
    }

    /* renamed from: a */
    public void m20214a() {
        if (this.f53881a == null) {
            throw new C17074jc("Required field 'id' was not present! Struct: " + toString());
        } else if (this.f53885b == null) {
            throw new C17074jc("Required field 'appId' was not present! Struct: " + toString());
        } else if (this.f53887c == null) {
            throw new C17074jc("Required field 'payload' was not present! Struct: " + toString());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.xiaomi.push.AbstractC17060iq
    /* renamed from: a */
    public void mo19720a(AbstractC17015gz gzVar) {
        gzVar.mo19672f();
        while (true) {
            C17008gv h = gzVar.mo19670h();
            if (h.f53527b == 0) {
                gzVar.mo19671g();
                m20214a();
                return;
            }
            short s = h.f53528c;
            if (s == 20) {
                if (h.f53527b == 11) {
                    this.f53895k = gzVar.mo19631v();
                    gzVar.mo19669i();
                }
                C17017ha.m20312a(gzVar, h.f53527b);
                gzVar.mo19669i();
            } else if (s != 21) {
                switch (s) {
                    case 1:
                        if (h.f53527b == 12) {
                            this.f53880a = new C17037hu();
                            this.f53880a.mo19720a(gzVar);
                            break;
                        }
                        C17017ha.m20312a(gzVar, h.f53527b);
                        break;
                    case 2:
                        if (h.f53527b == 11) {
                            this.f53881a = gzVar.mo19631v();
                            break;
                        }
                        C17017ha.m20312a(gzVar, h.f53527b);
                        break;
                    case 3:
                        if (h.f53527b == 11) {
                            this.f53885b = gzVar.mo19631v();
                            break;
                        }
                        C17017ha.m20312a(gzVar, h.f53527b);
                        break;
                    case 4:
                        if (h.f53527b == 11) {
                            this.f53887c = gzVar.mo19631v();
                            break;
                        }
                        C17017ha.m20312a(gzVar, h.f53527b);
                        break;
                    case 5:
                        if (h.f53527b == 10) {
                            this.f53878a = gzVar.mo19661t();
                            m20210a(true);
                            break;
                        }
                        C17017ha.m20312a(gzVar, h.f53527b);
                        break;
                    case 6:
                        if (h.f53527b == 10) {
                            this.f53884b = gzVar.mo19661t();
                            m20207b(true);
                            break;
                        }
                        C17017ha.m20312a(gzVar, h.f53527b);
                        break;
                    case 7:
                        if (h.f53527b == 11) {
                            this.f53888d = gzVar.mo19631v();
                            break;
                        }
                        C17017ha.m20312a(gzVar, h.f53527b);
                        break;
                    case 8:
                        if (h.f53527b == 11) {
                            this.f53889e = gzVar.mo19631v();
                            break;
                        }
                        C17017ha.m20312a(gzVar, h.f53527b);
                        break;
                    case 9:
                        if (h.f53527b == 11) {
                            this.f53890f = gzVar.mo19631v();
                            break;
                        }
                        C17017ha.m20312a(gzVar, h.f53527b);
                        break;
                    case 10:
                        if (h.f53527b == 11) {
                            this.f53891g = gzVar.mo19631v();
                            break;
                        }
                        C17017ha.m20312a(gzVar, h.f53527b);
                        break;
                    case 11:
                        if (h.f53527b == 11) {
                            this.f53892h = gzVar.mo19631v();
                            break;
                        }
                        C17017ha.m20312a(gzVar, h.f53527b);
                        break;
                    case 12:
                        if (h.f53527b == 12) {
                            this.f53879a = new C17035hs();
                            this.f53879a.mo19720a(gzVar);
                            break;
                        }
                        C17017ha.m20312a(gzVar, h.f53527b);
                        break;
                    case 13:
                        if (h.f53527b == 11) {
                            this.f53893i = gzVar.mo19631v();
                            break;
                        }
                        C17017ha.m20312a(gzVar, h.f53527b);
                        break;
                    case 14:
                        if (h.f53527b == 2) {
                            this.f53883a = gzVar.mo19665p();
                            m20204c(true);
                            break;
                        }
                        C17017ha.m20312a(gzVar, h.f53527b);
                        break;
                    case 15:
                        if (h.f53527b == 11) {
                            this.f53894j = gzVar.mo19631v();
                            break;
                        }
                        C17017ha.m20312a(gzVar, h.f53527b);
                        break;
                    case 16:
                        if (h.f53527b == 10) {
                            this.f53886c = gzVar.mo19661t();
                            m20202d(true);
                            break;
                        }
                        C17017ha.m20312a(gzVar, h.f53527b);
                        break;
                    default:
                        C17017ha.m20312a(gzVar, h.f53527b);
                        break;
                }
                gzVar.mo19669i();
            } else {
                if (h.f53527b == 11) {
                    this.f53896l = gzVar.mo19631v();
                    gzVar.mo19669i();
                }
                C17017ha.m20312a(gzVar, h.f53527b);
                gzVar.mo19669i();
            }
        }
    }

    /* renamed from: a */
    public void m20210a(boolean z) {
        this.f53882a.set(0, z);
    }

    /* renamed from: a */
    public boolean m20213a() {
        return this.f53880a != null;
    }

    /* renamed from: a */
    public boolean m20211a(C17034hr hrVar) {
        if (hrVar == null) {
            return false;
        }
        boolean a = m20213a();
        boolean a2 = hrVar.m20213a();
        if ((a || a2) && (!a || !a2 || !this.f53880a.m20139a(hrVar.f53880a))) {
            return false;
        }
        boolean b = m20208b();
        boolean b2 = hrVar.m20208b();
        if ((b || b2) && (!b || !b2 || !this.f53881a.equals(hrVar.f53881a))) {
            return false;
        }
        boolean c = m20205c();
        boolean c2 = hrVar.m20205c();
        if ((c || c2) && (!c || !c2 || !this.f53885b.equals(hrVar.f53885b))) {
            return false;
        }
        boolean d = m20203d();
        boolean d2 = hrVar.m20203d();
        if ((d || d2) && (!d || !d2 || !this.f53887c.equals(hrVar.f53887c))) {
            return false;
        }
        boolean e = m20201e();
        boolean e2 = hrVar.m20201e();
        if ((e || e2) && (!e || !e2 || this.f53878a != hrVar.f53878a)) {
            return false;
        }
        boolean f = m20200f();
        boolean f2 = hrVar.m20200f();
        if ((f || f2) && (!f || !f2 || this.f53884b != hrVar.f53884b)) {
            return false;
        }
        boolean g = m20199g();
        boolean g2 = hrVar.m20199g();
        if ((g || g2) && (!g || !g2 || !this.f53888d.equals(hrVar.f53888d))) {
            return false;
        }
        boolean h = m20198h();
        boolean h2 = hrVar.m20198h();
        if ((h || h2) && (!h || !h2 || !this.f53889e.equals(hrVar.f53889e))) {
            return false;
        }
        boolean i = m20197i();
        boolean i2 = hrVar.m20197i();
        if ((i || i2) && (!i || !i2 || !this.f53890f.equals(hrVar.f53890f))) {
            return false;
        }
        boolean j = m20196j();
        boolean j2 = hrVar.m20196j();
        if ((j || j2) && (!j || !j2 || !this.f53891g.equals(hrVar.f53891g))) {
            return false;
        }
        boolean k = m20195k();
        boolean k2 = hrVar.m20195k();
        if ((k || k2) && (!k || !k2 || !this.f53892h.equals(hrVar.f53892h))) {
            return false;
        }
        boolean l = m20194l();
        boolean l2 = hrVar.m20194l();
        if ((l || l2) && (!l || !l2 || !this.f53879a.m20178a(hrVar.f53879a))) {
            return false;
        }
        boolean m = m20193m();
        boolean m2 = hrVar.m20193m();
        if ((m || m2) && (!m || !m2 || !this.f53893i.equals(hrVar.f53893i))) {
            return false;
        }
        boolean n = m20192n();
        boolean n2 = hrVar.m20192n();
        if ((n || n2) && (!n || !n2 || this.f53883a != hrVar.f53883a)) {
            return false;
        }
        boolean o = m20191o();
        boolean o2 = hrVar.m20191o();
        if ((o || o2) && (!o || !o2 || !this.f53894j.equals(hrVar.f53894j))) {
            return false;
        }
        boolean p = m20190p();
        boolean p2 = hrVar.m20190p();
        if ((p || p2) && (!p || !p2 || this.f53886c != hrVar.f53886c)) {
            return false;
        }
        boolean q = m20189q();
        boolean q2 = hrVar.m20189q();
        if ((q || q2) && (!q || !q2 || !this.f53895k.equals(hrVar.f53895k))) {
            return false;
        }
        boolean r = m20188r();
        boolean r2 = hrVar.m20188r();
        if (r || r2) {
            return r && r2 && this.f53896l.equals(hrVar.f53896l);
        }
        return true;
    }

    /* renamed from: b */
    public String m20209b() {
        return this.f53885b;
    }

    @Override // com.xiaomi.push.AbstractC17060iq
    /* renamed from: b */
    public void mo19719b(AbstractC17015gz gzVar) {
        m20214a();
        gzVar.mo19685a(f53864m);
        if (this.f53880a != null && m20213a()) {
            gzVar.mo19688a(f53865n);
            this.f53880a.mo19719b(gzVar);
            gzVar.mo19679b();
        }
        if (this.f53881a != null) {
            gzVar.mo19688a(f53866o);
            gzVar.mo19684a(this.f53881a);
            gzVar.mo19679b();
        }
        if (this.f53885b != null) {
            gzVar.mo19688a(f53867p);
            gzVar.mo19684a(this.f53885b);
            gzVar.mo19679b();
        }
        if (this.f53887c != null) {
            gzVar.mo19688a(f53868q);
            gzVar.mo19684a(this.f53887c);
            gzVar.mo19679b();
        }
        if (m20201e()) {
            gzVar.mo19688a(f53869r);
            gzVar.mo19689a(this.f53878a);
            gzVar.mo19679b();
        }
        if (m20200f()) {
            gzVar.mo19688a(f53870s);
            gzVar.mo19689a(this.f53884b);
            gzVar.mo19679b();
        }
        if (this.f53888d != null && m20199g()) {
            gzVar.mo19688a(f53871t);
            gzVar.mo19684a(this.f53888d);
            gzVar.mo19679b();
        }
        if (this.f53889e != null && m20198h()) {
            gzVar.mo19688a(f53872u);
            gzVar.mo19684a(this.f53889e);
            gzVar.mo19679b();
        }
        if (this.f53890f != null && m20197i()) {
            gzVar.mo19688a(f53873v);
            gzVar.mo19684a(this.f53890f);
            gzVar.mo19679b();
        }
        if (this.f53891g != null && m20196j()) {
            gzVar.mo19688a(f53874w);
            gzVar.mo19684a(this.f53891g);
            gzVar.mo19679b();
        }
        if (this.f53892h != null && m20195k()) {
            gzVar.mo19688a(f53875x);
            gzVar.mo19684a(this.f53892h);
            gzVar.mo19679b();
        }
        if (this.f53879a != null && m20194l()) {
            gzVar.mo19688a(f53876y);
            this.f53879a.mo19719b(gzVar);
            gzVar.mo19679b();
        }
        if (this.f53893i != null && m20193m()) {
            gzVar.mo19688a(f53877z);
            gzVar.mo19684a(this.f53893i);
            gzVar.mo19679b();
        }
        if (m20192n()) {
            gzVar.mo19688a(f53859A);
            gzVar.mo19681a(this.f53883a);
            gzVar.mo19679b();
        }
        if (this.f53894j != null && m20191o()) {
            gzVar.mo19688a(f53860B);
            gzVar.mo19684a(this.f53894j);
            gzVar.mo19679b();
        }
        if (m20190p()) {
            gzVar.mo19688a(f53861C);
            gzVar.mo19689a(this.f53886c);
            gzVar.mo19679b();
        }
        if (this.f53895k != null && m20189q()) {
            gzVar.mo19688a(f53862D);
            gzVar.mo19684a(this.f53895k);
            gzVar.mo19679b();
        }
        if (this.f53896l != null && m20188r()) {
            gzVar.mo19688a(f53863E);
            gzVar.mo19684a(this.f53896l);
            gzVar.mo19679b();
        }
        gzVar.mo19677c();
        gzVar.mo19692a();
    }

    /* renamed from: b */
    public void m20207b(boolean z) {
        this.f53882a.set(1, z);
    }

    /* renamed from: b */
    public boolean m20208b() {
        return this.f53881a != null;
    }

    /* renamed from: c */
    public String m20206c() {
        return this.f53887c;
    }

    /* renamed from: c */
    public void m20204c(boolean z) {
        this.f53882a.set(2, z);
    }

    /* renamed from: c */
    public boolean m20205c() {
        return this.f53885b != null;
    }

    /* renamed from: d */
    public void m20202d(boolean z) {
        this.f53882a.set(3, z);
    }

    /* renamed from: d */
    public boolean m20203d() {
        return this.f53887c != null;
    }

    /* renamed from: e */
    public boolean m20201e() {
        return this.f53882a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C17034hr)) {
            return m20211a((C17034hr) obj);
        }
        return false;
    }

    /* renamed from: f */
    public boolean m20200f() {
        return this.f53882a.get(1);
    }

    /* renamed from: g */
    public boolean m20199g() {
        return this.f53888d != null;
    }

    /* renamed from: h */
    public boolean m20198h() {
        return this.f53889e != null;
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: i */
    public boolean m20197i() {
        return this.f53890f != null;
    }

    /* renamed from: j */
    public boolean m20196j() {
        return this.f53891g != null;
    }

    /* renamed from: k */
    public boolean m20195k() {
        return this.f53892h != null;
    }

    /* renamed from: l */
    public boolean m20194l() {
        return this.f53879a != null;
    }

    /* renamed from: m */
    public boolean m20193m() {
        return this.f53893i != null;
    }

    /* renamed from: n */
    public boolean m20192n() {
        return this.f53882a.get(2);
    }

    /* renamed from: o */
    public boolean m20191o() {
        return this.f53894j != null;
    }

    /* renamed from: p */
    public boolean m20190p() {
        return this.f53882a.get(3);
    }

    /* renamed from: q */
    public boolean m20189q() {
        return this.f53895k != null;
    }

    /* renamed from: r */
    public boolean m20188r() {
        return this.f53896l != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("PushMessage(");
        if (m20213a()) {
            sb.append("to:");
            C17037hu huVar = this.f53880a;
            if (huVar == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(huVar);
            }
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            sb.append(", ");
        }
        sb.append("id:");
        String str = this.f53881a;
        if (str == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("appId:");
        String str2 = this.f53885b;
        if (str2 == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("payload:");
        String str3 = this.f53887c;
        if (str3 == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str3);
        }
        if (m20201e()) {
            sb.append(", ");
            sb.append("createAt:");
            sb.append(this.f53878a);
        }
        if (m20200f()) {
            sb.append(", ");
            sb.append("ttl:");
            sb.append(this.f53884b);
        }
        if (m20199g()) {
            sb.append(", ");
            sb.append("collapseKey:");
            String str4 = this.f53888d;
            if (str4 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str4);
            }
        }
        if (m20198h()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f53889e;
            if (str5 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str5);
            }
        }
        if (m20197i()) {
            sb.append(", ");
            sb.append("regId:");
            String str6 = this.f53890f;
            if (str6 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str6);
            }
        }
        if (m20196j()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f53891g;
            if (str7 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str7);
            }
        }
        if (m20195k()) {
            sb.append(", ");
            sb.append("topic:");
            String str8 = this.f53892h;
            if (str8 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str8);
            }
        }
        if (m20194l()) {
            sb.append(", ");
            sb.append("metaInfo:");
            C17035hs hsVar = this.f53879a;
            if (hsVar == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(hsVar);
            }
        }
        if (m20193m()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str9 = this.f53893i;
            if (str9 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str9);
            }
        }
        if (m20192n()) {
            sb.append(", ");
            sb.append("isOnline:");
            sb.append(this.f53883a);
        }
        if (m20191o()) {
            sb.append(", ");
            sb.append("userAccount:");
            String str10 = this.f53894j;
            if (str10 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str10);
            }
        }
        if (m20190p()) {
            sb.append(", ");
            sb.append("miid:");
            sb.append(this.f53886c);
        }
        if (m20189q()) {
            sb.append(", ");
            sb.append("imeiMd5:");
            String str11 = this.f53895k;
            if (str11 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str11);
            }
        }
        if (m20188r()) {
            sb.append(", ");
            sb.append("deviceId:");
            String str12 = this.f53896l;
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
