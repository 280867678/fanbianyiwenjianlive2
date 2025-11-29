package com.xiaomi.push;

import com.amazonaws.services.p092s3.internal.Constants;
import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.xiaomi.push.hv */
/* loaded from: classes3.dex */
public class C17038hv implements AbstractC17060iq<C17038hv, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public int f53965a;

    /* renamed from: a */
    public long f53966a;

    /* renamed from: a */
    public C17037hu f53967a;

    /* renamed from: a */
    public C17052ii f53968a;

    /* renamed from: a */
    public String f53969a;

    /* renamed from: a */
    public Map<String, String> f53971a;

    /* renamed from: a */
    public short f53972a;

    /* renamed from: b */
    public String f53974b;

    /* renamed from: b */
    public short f53975b;

    /* renamed from: c */
    public String f53976c;

    /* renamed from: d */
    public String f53977d;

    /* renamed from: e */
    public String f53978e;

    /* renamed from: f */
    public String f53979f;

    /* renamed from: g */
    public String f53980g;

    /* renamed from: h */
    public String f53981h;

    /* renamed from: i */
    public String f53982i;

    /* renamed from: j */
    public String f53983j;

    /* renamed from: k */
    public String f53984k;

    /* renamed from: l */
    public String f53985l;

    /* renamed from: m */
    private static final C17019hc f53951m = new C17019hc("XmPushActionAckMessage");

    /* renamed from: n */
    private static final C17008gv f53952n = new C17008gv("", (byte) 11, 1);

    /* renamed from: o */
    private static final C17008gv f53953o = new C17008gv("", (byte) 12, 2);

    /* renamed from: p */
    private static final C17008gv f53954p = new C17008gv("", (byte) 11, 3);

    /* renamed from: q */
    private static final C17008gv f53955q = new C17008gv("", (byte) 11, 4);

    /* renamed from: r */
    private static final C17008gv f53956r = new C17008gv("", (byte) 10, 5);

    /* renamed from: s */
    private static final C17008gv f53957s = new C17008gv("", (byte) 11, 6);

    /* renamed from: t */
    private static final C17008gv f53958t = new C17008gv("", (byte) 11, 7);

    /* renamed from: u */
    private static final C17008gv f53959u = new C17008gv("", (byte) 12, 8);

    /* renamed from: v */
    private static final C17008gv f53960v = new C17008gv("", (byte) 11, 9);

    /* renamed from: w */
    private static final C17008gv f53961w = new C17008gv("", (byte) 11, 10);

    /* renamed from: x */
    private static final C17008gv f53962x = new C17008gv("", (byte) 2, 11);

    /* renamed from: y */
    private static final C17008gv f53963y = new C17008gv("", (byte) 11, 12);

    /* renamed from: z */
    private static final C17008gv f53964z = new C17008gv("", (byte) 11, 13);

    /* renamed from: A */
    private static final C17008gv f53944A = new C17008gv("", (byte) 11, 14);

    /* renamed from: B */
    private static final C17008gv f53945B = new C17008gv("", (byte) 6, 15);

    /* renamed from: C */
    private static final C17008gv f53946C = new C17008gv("", (byte) 6, 16);

    /* renamed from: D */
    private static final C17008gv f53947D = new C17008gv("", (byte) 11, 20);

    /* renamed from: E */
    private static final C17008gv f53948E = new C17008gv("", (byte) 11, 21);

    /* renamed from: F */
    private static final C17008gv f53949F = new C17008gv("", (byte) 8, 22);

    /* renamed from: G */
    private static final C17008gv f53950G = new C17008gv("", (byte) 13, 23);

    /* renamed from: a */
    private BitSet f53970a = new BitSet(5);

    /* renamed from: a */
    public boolean f53973a = false;

    /* renamed from: a */
    public int compareTo(C17038hv hvVar) {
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
        int a19;
        int a20;
        if (!getClass().equals(hvVar.getClass())) {
            return getClass().getName().compareTo(hvVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m20130a()).compareTo(Boolean.valueOf(hvVar.m20130a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m20130a() && (a20 = C17002gq.m20334a(this.f53969a, hvVar.f53969a)) != 0) {
            return a20;
        }
        int compareTo2 = Boolean.valueOf(m20123b()).compareTo(Boolean.valueOf(hvVar.m20123b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m20123b() && (a19 = C17002gq.m20335a(this.f53967a, hvVar.f53967a)) != 0) {
            return a19;
        }
        int compareTo3 = Boolean.valueOf(m20120c()).compareTo(Boolean.valueOf(hvVar.m20120c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m20120c() && (a18 = C17002gq.m20334a(this.f53974b, hvVar.f53974b)) != 0) {
            return a18;
        }
        int compareTo4 = Boolean.valueOf(m20117d()).compareTo(Boolean.valueOf(hvVar.m20117d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (m20117d() && (a17 = C17002gq.m20334a(this.f53976c, hvVar.f53976c)) != 0) {
            return a17;
        }
        int compareTo5 = Boolean.valueOf(m20114e()).compareTo(Boolean.valueOf(hvVar.m20114e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (m20114e() && (a16 = C17002gq.m20336a(this.f53966a, hvVar.f53966a)) != 0) {
            return a16;
        }
        int compareTo6 = Boolean.valueOf(m20112f()).compareTo(Boolean.valueOf(hvVar.m20112f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (m20112f() && (a15 = C17002gq.m20334a(this.f53977d, hvVar.f53977d)) != 0) {
            return a15;
        }
        int compareTo7 = Boolean.valueOf(m20111g()).compareTo(Boolean.valueOf(hvVar.m20111g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (m20111g() && (a14 = C17002gq.m20334a(this.f53978e, hvVar.f53978e)) != 0) {
            return a14;
        }
        int compareTo8 = Boolean.valueOf(m20110h()).compareTo(Boolean.valueOf(hvVar.m20110h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (m20110h() && (a13 = C17002gq.m20335a(this.f53968a, hvVar.f53968a)) != 0) {
            return a13;
        }
        int compareTo9 = Boolean.valueOf(m20109i()).compareTo(Boolean.valueOf(hvVar.m20109i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (m20109i() && (a12 = C17002gq.m20334a(this.f53979f, hvVar.f53979f)) != 0) {
            return a12;
        }
        int compareTo10 = Boolean.valueOf(m20108j()).compareTo(Boolean.valueOf(hvVar.m20108j()));
        if (compareTo10 != 0) {
            return compareTo10;
        }
        if (m20108j() && (a11 = C17002gq.m20334a(this.f53980g, hvVar.f53980g)) != 0) {
            return a11;
        }
        int compareTo11 = Boolean.valueOf(m20107k()).compareTo(Boolean.valueOf(hvVar.m20107k()));
        if (compareTo11 != 0) {
            return compareTo11;
        }
        if (m20107k() && (a10 = C17002gq.m20326a(this.f53973a, hvVar.f53973a)) != 0) {
            return a10;
        }
        int compareTo12 = Boolean.valueOf(m20106l()).compareTo(Boolean.valueOf(hvVar.m20106l()));
        if (compareTo12 != 0) {
            return compareTo12;
        }
        if (m20106l() && (a9 = C17002gq.m20334a(this.f53981h, hvVar.f53981h)) != 0) {
            return a9;
        }
        int compareTo13 = Boolean.valueOf(m20105m()).compareTo(Boolean.valueOf(hvVar.m20105m()));
        if (compareTo13 != 0) {
            return compareTo13;
        }
        if (m20105m() && (a8 = C17002gq.m20334a(this.f53982i, hvVar.f53982i)) != 0) {
            return a8;
        }
        int compareTo14 = Boolean.valueOf(m20104n()).compareTo(Boolean.valueOf(hvVar.m20104n()));
        if (compareTo14 != 0) {
            return compareTo14;
        }
        if (m20104n() && (a7 = C17002gq.m20334a(this.f53983j, hvVar.f53983j)) != 0) {
            return a7;
        }
        int compareTo15 = Boolean.valueOf(m20103o()).compareTo(Boolean.valueOf(hvVar.m20103o()));
        if (compareTo15 != 0) {
            return compareTo15;
        }
        if (m20103o() && (a6 = C17002gq.m20327a(this.f53972a, hvVar.f53972a)) != 0) {
            return a6;
        }
        int compareTo16 = Boolean.valueOf(m20102p()).compareTo(Boolean.valueOf(hvVar.m20102p()));
        if (compareTo16 != 0) {
            return compareTo16;
        }
        if (m20102p() && (a5 = C17002gq.m20327a(this.f53975b, hvVar.f53975b)) != 0) {
            return a5;
        }
        int compareTo17 = Boolean.valueOf(m20101q()).compareTo(Boolean.valueOf(hvVar.m20101q()));
        if (compareTo17 != 0) {
            return compareTo17;
        }
        if (m20101q() && (a4 = C17002gq.m20334a(this.f53984k, hvVar.f53984k)) != 0) {
            return a4;
        }
        int compareTo18 = Boolean.valueOf(m20100r()).compareTo(Boolean.valueOf(hvVar.m20100r()));
        if (compareTo18 != 0) {
            return compareTo18;
        }
        if (m20100r() && (a3 = C17002gq.m20334a(this.f53985l, hvVar.f53985l)) != 0) {
            return a3;
        }
        int compareTo19 = Boolean.valueOf(m20099s()).compareTo(Boolean.valueOf(hvVar.m20099s()));
        if (compareTo19 != 0) {
            return compareTo19;
        }
        if (m20099s() && (a2 = C17002gq.m20337a(this.f53965a, hvVar.f53965a)) != 0) {
            return a2;
        }
        int compareTo20 = Boolean.valueOf(m20098t()).compareTo(Boolean.valueOf(hvVar.m20098t()));
        if (compareTo20 != 0) {
            return compareTo20;
        }
        if (!m20098t() || (a = C17002gq.m20329a(this.f53971a, hvVar.f53971a)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public C17038hv m20129a(long j) {
        this.f53966a = j;
        m20124a(true);
        return this;
    }

    /* renamed from: a */
    public C17038hv m20126a(String str) {
        this.f53974b = str;
        return this;
    }

    /* renamed from: a */
    public C17038hv m20125a(short s) {
        this.f53972a = s;
        m20118c(true);
        return this;
    }

    /* renamed from: a */
    public void m20131a() {
        if (this.f53974b == null) {
            throw new C17074jc("Required field 'id' was not present! Struct: " + toString());
        } else if (this.f53976c == null) {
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
                if (m20114e()) {
                    m20131a();
                    return;
                }
                throw new C17074jc("Required field 'messageTs' was not found in serialized data! Struct: " + toString());
            }
            switch (h.f53528c) {
                case 1:
                    if (h.f53527b == 11) {
                        this.f53969a = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 2:
                    if (h.f53527b == 12) {
                        this.f53967a = new C17037hu();
                        this.f53967a.mo19720a(gzVar);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 3:
                    if (h.f53527b == 11) {
                        this.f53974b = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 4:
                    if (h.f53527b == 11) {
                        this.f53976c = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 5:
                    if (h.f53527b == 10) {
                        this.f53966a = gzVar.mo19661t();
                        m20124a(true);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 6:
                    if (h.f53527b == 11) {
                        this.f53977d = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 7:
                    if (h.f53527b == 11) {
                        this.f53978e = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 8:
                    if (h.f53527b == 12) {
                        this.f53968a = new C17052ii();
                        this.f53968a.mo19720a(gzVar);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 9:
                    if (h.f53527b == 11) {
                        this.f53979f = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 10:
                    if (h.f53527b == 11) {
                        this.f53980g = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 11:
                    if (h.f53527b == 2) {
                        this.f53973a = gzVar.mo19665p();
                        m20121b(true);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 12:
                    if (h.f53527b == 11) {
                        this.f53981h = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 13:
                    if (h.f53527b == 11) {
                        this.f53982i = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 14:
                    if (h.f53527b == 11) {
                        this.f53983j = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 15:
                    if (h.f53527b == 6) {
                        this.f53972a = gzVar.mo19663r();
                        m20118c(true);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 16:
                    if (h.f53527b == 6) {
                        this.f53975b = gzVar.mo19663r();
                        m20115d(true);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 20:
                    if (h.f53527b == 11) {
                        this.f53984k = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 21:
                    if (h.f53527b == 11) {
                        this.f53985l = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 22:
                    if (h.f53527b == 8) {
                        this.f53965a = gzVar.mo19662s();
                        m20113e(true);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 23:
                    if (h.f53527b == 13) {
                        C17014gy j = gzVar.mo19634j();
                        this.f53971a = new HashMap(j.f53538c * 2);
                        for (int i = 0; i < j.f53538c; i++) {
                            this.f53971a.put(gzVar.mo19631v(), gzVar.mo19631v());
                        }
                        gzVar.mo19668k();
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
    public void m20124a(boolean z) {
        this.f53970a.set(0, z);
    }

    /* renamed from: a */
    public boolean m20130a() {
        return this.f53969a != null;
    }

    /* renamed from: a */
    public boolean m20127a(C17038hv hvVar) {
        if (hvVar == null) {
            return false;
        }
        boolean a = m20130a();
        boolean a2 = hvVar.m20130a();
        if ((a || a2) && (!a || !a2 || !this.f53969a.equals(hvVar.f53969a))) {
            return false;
        }
        boolean b = m20123b();
        boolean b2 = hvVar.m20123b();
        if ((b || b2) && (!b || !b2 || !this.f53967a.m20139a(hvVar.f53967a))) {
            return false;
        }
        boolean c = m20120c();
        boolean c2 = hvVar.m20120c();
        if ((c || c2) && (!c || !c2 || !this.f53974b.equals(hvVar.f53974b))) {
            return false;
        }
        boolean d = m20117d();
        boolean d2 = hvVar.m20117d();
        if (((d || d2) && (!d || !d2 || !this.f53976c.equals(hvVar.f53976c))) || this.f53966a != hvVar.f53966a) {
            return false;
        }
        boolean f = m20112f();
        boolean f2 = hvVar.m20112f();
        if ((f || f2) && (!f || !f2 || !this.f53977d.equals(hvVar.f53977d))) {
            return false;
        }
        boolean g = m20111g();
        boolean g2 = hvVar.m20111g();
        if ((g || g2) && (!g || !g2 || !this.f53978e.equals(hvVar.f53978e))) {
            return false;
        }
        boolean h = m20110h();
        boolean h2 = hvVar.m20110h();
        if ((h || h2) && (!h || !h2 || !this.f53968a.m19842a(hvVar.f53968a))) {
            return false;
        }
        boolean i = m20109i();
        boolean i2 = hvVar.m20109i();
        if ((i || i2) && (!i || !i2 || !this.f53979f.equals(hvVar.f53979f))) {
            return false;
        }
        boolean j = m20108j();
        boolean j2 = hvVar.m20108j();
        if ((j || j2) && (!j || !j2 || !this.f53980g.equals(hvVar.f53980g))) {
            return false;
        }
        boolean k = m20107k();
        boolean k2 = hvVar.m20107k();
        if ((k || k2) && (!k || !k2 || this.f53973a != hvVar.f53973a)) {
            return false;
        }
        boolean l = m20106l();
        boolean l2 = hvVar.m20106l();
        if ((l || l2) && (!l || !l2 || !this.f53981h.equals(hvVar.f53981h))) {
            return false;
        }
        boolean m = m20105m();
        boolean m2 = hvVar.m20105m();
        if ((m || m2) && (!m || !m2 || !this.f53982i.equals(hvVar.f53982i))) {
            return false;
        }
        boolean n = m20104n();
        boolean n2 = hvVar.m20104n();
        if ((n || n2) && (!n || !n2 || !this.f53983j.equals(hvVar.f53983j))) {
            return false;
        }
        boolean o = m20103o();
        boolean o2 = hvVar.m20103o();
        if ((o || o2) && (!o || !o2 || this.f53972a != hvVar.f53972a)) {
            return false;
        }
        boolean p = m20102p();
        boolean p2 = hvVar.m20102p();
        if ((p || p2) && (!p || !p2 || this.f53975b != hvVar.f53975b)) {
            return false;
        }
        boolean q = m20101q();
        boolean q2 = hvVar.m20101q();
        if ((q || q2) && (!q || !q2 || !this.f53984k.equals(hvVar.f53984k))) {
            return false;
        }
        boolean r = m20100r();
        boolean r2 = hvVar.m20100r();
        if ((r || r2) && (!r || !r2 || !this.f53985l.equals(hvVar.f53985l))) {
            return false;
        }
        boolean s = m20099s();
        boolean s2 = hvVar.m20099s();
        if ((s || s2) && (!s || !s2 || this.f53965a != hvVar.f53965a)) {
            return false;
        }
        boolean t = m20098t();
        boolean t2 = hvVar.m20098t();
        if (t || t2) {
            return t && t2 && this.f53971a.equals(hvVar.f53971a);
        }
        return true;
    }

    /* renamed from: b */
    public C17038hv m20122b(String str) {
        this.f53976c = str;
        return this;
    }

    @Override // com.xiaomi.push.AbstractC17060iq
    /* renamed from: b */
    public void mo19719b(AbstractC17015gz gzVar) {
        m20131a();
        gzVar.mo19685a(f53951m);
        if (this.f53969a != null && m20130a()) {
            gzVar.mo19688a(f53952n);
            gzVar.mo19684a(this.f53969a);
            gzVar.mo19679b();
        }
        if (this.f53967a != null && m20123b()) {
            gzVar.mo19688a(f53953o);
            this.f53967a.mo19719b(gzVar);
            gzVar.mo19679b();
        }
        if (this.f53974b != null) {
            gzVar.mo19688a(f53954p);
            gzVar.mo19684a(this.f53974b);
            gzVar.mo19679b();
        }
        if (this.f53976c != null) {
            gzVar.mo19688a(f53955q);
            gzVar.mo19684a(this.f53976c);
            gzVar.mo19679b();
        }
        gzVar.mo19688a(f53956r);
        gzVar.mo19689a(this.f53966a);
        gzVar.mo19679b();
        if (this.f53977d != null && m20112f()) {
            gzVar.mo19688a(f53957s);
            gzVar.mo19684a(this.f53977d);
            gzVar.mo19679b();
        }
        if (this.f53978e != null && m20111g()) {
            gzVar.mo19688a(f53958t);
            gzVar.mo19684a(this.f53978e);
            gzVar.mo19679b();
        }
        if (this.f53968a != null && m20110h()) {
            gzVar.mo19688a(f53959u);
            this.f53968a.mo19719b(gzVar);
            gzVar.mo19679b();
        }
        if (this.f53979f != null && m20109i()) {
            gzVar.mo19688a(f53960v);
            gzVar.mo19684a(this.f53979f);
            gzVar.mo19679b();
        }
        if (this.f53980g != null && m20108j()) {
            gzVar.mo19688a(f53961w);
            gzVar.mo19684a(this.f53980g);
            gzVar.mo19679b();
        }
        if (m20107k()) {
            gzVar.mo19688a(f53962x);
            gzVar.mo19681a(this.f53973a);
            gzVar.mo19679b();
        }
        if (this.f53981h != null && m20106l()) {
            gzVar.mo19688a(f53963y);
            gzVar.mo19684a(this.f53981h);
            gzVar.mo19679b();
        }
        if (this.f53982i != null && m20105m()) {
            gzVar.mo19688a(f53964z);
            gzVar.mo19684a(this.f53982i);
            gzVar.mo19679b();
        }
        if (this.f53983j != null && m20104n()) {
            gzVar.mo19688a(f53944A);
            gzVar.mo19684a(this.f53983j);
            gzVar.mo19679b();
        }
        if (m20103o()) {
            gzVar.mo19688a(f53945B);
            gzVar.mo19682a(this.f53972a);
            gzVar.mo19679b();
        }
        if (m20102p()) {
            gzVar.mo19688a(f53946C);
            gzVar.mo19682a(this.f53975b);
            gzVar.mo19679b();
        }
        if (this.f53984k != null && m20101q()) {
            gzVar.mo19688a(f53947D);
            gzVar.mo19684a(this.f53984k);
            gzVar.mo19679b();
        }
        if (this.f53985l != null && m20100r()) {
            gzVar.mo19688a(f53948E);
            gzVar.mo19684a(this.f53985l);
            gzVar.mo19679b();
        }
        if (m20099s()) {
            gzVar.mo19688a(f53949F);
            gzVar.mo19690a(this.f53965a);
            gzVar.mo19679b();
        }
        if (this.f53971a != null && m20098t()) {
            gzVar.mo19688a(f53950G);
            gzVar.mo19686a(new C17014gy((byte) 11, (byte) 11, this.f53971a.size()));
            for (Map.Entry<String, String> entry : this.f53971a.entrySet()) {
                gzVar.mo19684a(entry.getKey());
                gzVar.mo19684a(entry.getValue());
            }
            gzVar.mo19675d();
            gzVar.mo19679b();
        }
        gzVar.mo19677c();
        gzVar.mo19692a();
    }

    /* renamed from: b */
    public void m20121b(boolean z) {
        this.f53970a.set(1, z);
    }

    /* renamed from: b */
    public boolean m20123b() {
        return this.f53967a != null;
    }

    /* renamed from: c */
    public C17038hv m20119c(String str) {
        this.f53977d = str;
        return this;
    }

    /* renamed from: c */
    public void m20118c(boolean z) {
        this.f53970a.set(2, z);
    }

    /* renamed from: c */
    public boolean m20120c() {
        return this.f53974b != null;
    }

    /* renamed from: d */
    public C17038hv m20116d(String str) {
        this.f53978e = str;
        return this;
    }

    /* renamed from: d */
    public void m20115d(boolean z) {
        this.f53970a.set(3, z);
    }

    /* renamed from: d */
    public boolean m20117d() {
        return this.f53976c != null;
    }

    /* renamed from: e */
    public void m20113e(boolean z) {
        this.f53970a.set(4, z);
    }

    /* renamed from: e */
    public boolean m20114e() {
        return this.f53970a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C17038hv)) {
            return m20127a((C17038hv) obj);
        }
        return false;
    }

    /* renamed from: f */
    public boolean m20112f() {
        return this.f53977d != null;
    }

    /* renamed from: g */
    public boolean m20111g() {
        return this.f53978e != null;
    }

    /* renamed from: h */
    public boolean m20110h() {
        return this.f53968a != null;
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: i */
    public boolean m20109i() {
        return this.f53979f != null;
    }

    /* renamed from: j */
    public boolean m20108j() {
        return this.f53980g != null;
    }

    /* renamed from: k */
    public boolean m20107k() {
        return this.f53970a.get(1);
    }

    /* renamed from: l */
    public boolean m20106l() {
        return this.f53981h != null;
    }

    /* renamed from: m */
    public boolean m20105m() {
        return this.f53982i != null;
    }

    /* renamed from: n */
    public boolean m20104n() {
        return this.f53983j != null;
    }

    /* renamed from: o */
    public boolean m20103o() {
        return this.f53970a.get(2);
    }

    /* renamed from: p */
    public boolean m20102p() {
        return this.f53970a.get(3);
    }

    /* renamed from: q */
    public boolean m20101q() {
        return this.f53984k != null;
    }

    /* renamed from: r */
    public boolean m20100r() {
        return this.f53985l != null;
    }

    /* renamed from: s */
    public boolean m20099s() {
        return this.f53970a.get(4);
    }

    /* renamed from: t */
    public boolean m20098t() {
        return this.f53971a != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionAckMessage(");
        if (m20130a()) {
            sb.append("debug:");
            String str = this.f53969a;
            if (str == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m20123b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            C17037hu huVar = this.f53967a;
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
        String str2 = this.f53974b;
        if (str2 == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f53976c;
        if (str3 == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("messageTs:");
        sb.append(this.f53966a);
        if (m20112f()) {
            sb.append(", ");
            sb.append("topic:");
            String str4 = this.f53977d;
            if (str4 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str4);
            }
        }
        if (m20111g()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str5 = this.f53978e;
            if (str5 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str5);
            }
        }
        if (m20110h()) {
            sb.append(", ");
            sb.append("request:");
            C17052ii iiVar = this.f53968a;
            if (iiVar == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(iiVar);
            }
        }
        if (m20109i()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f53979f;
            if (str6 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str6);
            }
        }
        if (m20108j()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f53980g;
            if (str7 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str7);
            }
        }
        if (m20107k()) {
            sb.append(", ");
            sb.append("isOnline:");
            sb.append(this.f53973a);
        }
        if (m20106l()) {
            sb.append(", ");
            sb.append("regId:");
            String str8 = this.f53981h;
            if (str8 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str8);
            }
        }
        if (m20105m()) {
            sb.append(", ");
            sb.append("callbackUrl:");
            String str9 = this.f53982i;
            if (str9 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str9);
            }
        }
        if (m20104n()) {
            sb.append(", ");
            sb.append("userAccount:");
            String str10 = this.f53983j;
            if (str10 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str10);
            }
        }
        if (m20103o()) {
            sb.append(", ");
            sb.append("deviceStatus:");
            sb.append((int) this.f53972a);
        }
        if (m20102p()) {
            sb.append(", ");
            sb.append("geoMsgStatus:");
            sb.append((int) this.f53975b);
        }
        if (m20101q()) {
            sb.append(", ");
            sb.append("imeiMd5:");
            String str11 = this.f53984k;
            if (str11 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str11);
            }
        }
        if (m20100r()) {
            sb.append(", ");
            sb.append("deviceId:");
            String str12 = this.f53985l;
            if (str12 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str12);
            }
        }
        if (m20099s()) {
            sb.append(", ");
            sb.append("passThrough:");
            sb.append(this.f53965a);
        }
        if (m20098t()) {
            sb.append(", ");
            sb.append("extra:");
            Map<String, String> map = this.f53971a;
            if (map == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(map);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
