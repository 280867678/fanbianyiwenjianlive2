package com.xiaomi.push;

import com.amazonaws.services.p092s3.internal.Constants;
import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.xiaomi.push.ii */
/* loaded from: classes3.dex */
public class C17052ii implements AbstractC17060iq<C17052ii, Object>, Serializable, Cloneable {

    /* renamed from: i */
    private static final C17019hc f54233i = new C17019hc("XmPushActionSendMessage");

    /* renamed from: j */
    private static final C17008gv f54234j = new C17008gv("", (byte) 11, 1);

    /* renamed from: k */
    private static final C17008gv f54235k = new C17008gv("", (byte) 12, 2);

    /* renamed from: l */
    private static final C17008gv f54236l = new C17008gv("", (byte) 11, 3);

    /* renamed from: m */
    private static final C17008gv f54237m = new C17008gv("", (byte) 11, 4);

    /* renamed from: n */
    private static final C17008gv f54238n = new C17008gv("", (byte) 11, 5);

    /* renamed from: o */
    private static final C17008gv f54239o = new C17008gv("", (byte) 11, 6);

    /* renamed from: p */
    private static final C17008gv f54240p = new C17008gv("", (byte) 11, 7);

    /* renamed from: q */
    private static final C17008gv f54241q = new C17008gv("", (byte) 12, 8);

    /* renamed from: r */
    private static final C17008gv f54242r = new C17008gv("", (byte) 2, 9);

    /* renamed from: s */
    private static final C17008gv f54243s = new C17008gv("", (byte) 13, 10);

    /* renamed from: t */
    private static final C17008gv f54244t = new C17008gv("", (byte) 11, 11);

    /* renamed from: u */
    private static final C17008gv f54245u = new C17008gv("", (byte) 11, 12);

    /* renamed from: a */
    public C17034hr f54246a;

    /* renamed from: a */
    public C17037hu f54247a;

    /* renamed from: a */
    public String f54248a;

    /* renamed from: a */
    public Map<String, String> f54250a;

    /* renamed from: b */
    public String f54252b;

    /* renamed from: c */
    public String f54253c;

    /* renamed from: d */
    public String f54254d;

    /* renamed from: e */
    public String f54255e;

    /* renamed from: f */
    public String f54256f;

    /* renamed from: g */
    public String f54257g;

    /* renamed from: h */
    public String f54258h;

    /* renamed from: a */
    private BitSet f54249a = new BitSet(1);

    /* renamed from: a */
    public boolean f54251a = true;

    /* renamed from: a */
    public int compareTo(C17052ii iiVar) {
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
        if (!getClass().equals(iiVar.getClass())) {
            return getClass().getName().compareTo(iiVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m19844a()).compareTo(Boolean.valueOf(iiVar.m19844a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m19844a() && (a12 = C17002gq.m20334a(this.f54248a, iiVar.f54248a)) != 0) {
            return a12;
        }
        int compareTo2 = Boolean.valueOf(m19839b()).compareTo(Boolean.valueOf(iiVar.m19839b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m19839b() && (a11 = C17002gq.m20335a(this.f54247a, iiVar.f54247a)) != 0) {
            return a11;
        }
        int compareTo3 = Boolean.valueOf(m19837c()).compareTo(Boolean.valueOf(iiVar.m19837c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m19837c() && (a10 = C17002gq.m20334a(this.f54252b, iiVar.f54252b)) != 0) {
            return a10;
        }
        int compareTo4 = Boolean.valueOf(m19835d()).compareTo(Boolean.valueOf(iiVar.m19835d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (m19835d() && (a9 = C17002gq.m20334a(this.f54253c, iiVar.f54253c)) != 0) {
            return a9;
        }
        int compareTo5 = Boolean.valueOf(m19833e()).compareTo(Boolean.valueOf(iiVar.m19833e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (m19833e() && (a8 = C17002gq.m20334a(this.f54254d, iiVar.f54254d)) != 0) {
            return a8;
        }
        int compareTo6 = Boolean.valueOf(m19831f()).compareTo(Boolean.valueOf(iiVar.m19831f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (m19831f() && (a7 = C17002gq.m20334a(this.f54255e, iiVar.f54255e)) != 0) {
            return a7;
        }
        int compareTo7 = Boolean.valueOf(m19830g()).compareTo(Boolean.valueOf(iiVar.m19830g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (m19830g() && (a6 = C17002gq.m20334a(this.f54256f, iiVar.f54256f)) != 0) {
            return a6;
        }
        int compareTo8 = Boolean.valueOf(m19829h()).compareTo(Boolean.valueOf(iiVar.m19829h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (m19829h() && (a5 = C17002gq.m20335a(this.f54246a, iiVar.f54246a)) != 0) {
            return a5;
        }
        int compareTo9 = Boolean.valueOf(m19828i()).compareTo(Boolean.valueOf(iiVar.m19828i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (m19828i() && (a4 = C17002gq.m20326a(this.f54251a, iiVar.f54251a)) != 0) {
            return a4;
        }
        int compareTo10 = Boolean.valueOf(m19827j()).compareTo(Boolean.valueOf(iiVar.m19827j()));
        if (compareTo10 != 0) {
            return compareTo10;
        }
        if (m19827j() && (a3 = C17002gq.m20329a(this.f54250a, iiVar.f54250a)) != 0) {
            return a3;
        }
        int compareTo11 = Boolean.valueOf(m19826k()).compareTo(Boolean.valueOf(iiVar.m19826k()));
        if (compareTo11 != 0) {
            return compareTo11;
        }
        if (m19826k() && (a2 = C17002gq.m20334a(this.f54257g, iiVar.f54257g)) != 0) {
            return a2;
        }
        int compareTo12 = Boolean.valueOf(m19825l()).compareTo(Boolean.valueOf(iiVar.m19825l()));
        if (compareTo12 != 0) {
            return compareTo12;
        }
        if (!m19825l() || (a = C17002gq.m20334a(this.f54258h, iiVar.f54258h)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public C17034hr m19847a() {
        return this.f54246a;
    }

    /* renamed from: a */
    public String m19846a() {
        return this.f54252b;
    }

    /* renamed from: a */
    public void m19845a() {
        if (this.f54252b == null) {
            throw new C17074jc("Required field 'id' was not present! Struct: " + toString());
        } else if (this.f54253c == null) {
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
                m19845a();
                return;
            }
            switch (h.f53528c) {
                case 1:
                    if (h.f53527b == 11) {
                        this.f54248a = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 2:
                    if (h.f53527b == 12) {
                        this.f54247a = new C17037hu();
                        this.f54247a.mo19720a(gzVar);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 3:
                    if (h.f53527b == 11) {
                        this.f54252b = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 4:
                    if (h.f53527b == 11) {
                        this.f54253c = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 5:
                    if (h.f53527b == 11) {
                        this.f54254d = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 6:
                    if (h.f53527b == 11) {
                        this.f54255e = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 7:
                    if (h.f53527b == 11) {
                        this.f54256f = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 8:
                    if (h.f53527b == 12) {
                        this.f54246a = new C17034hr();
                        this.f54246a.mo19720a(gzVar);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 9:
                    if (h.f53527b == 2) {
                        this.f54251a = gzVar.mo19665p();
                        m19841a(true);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 10:
                    if (h.f53527b == 13) {
                        C17014gy j = gzVar.mo19634j();
                        this.f54250a = new HashMap(j.f53538c * 2);
                        for (int i = 0; i < j.f53538c; i++) {
                            this.f54250a.put(gzVar.mo19631v(), gzVar.mo19631v());
                        }
                        gzVar.mo19668k();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 11:
                    if (h.f53527b == 11) {
                        this.f54257g = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 12:
                    if (h.f53527b == 11) {
                        this.f54258h = gzVar.mo19631v();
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
    public void m19841a(boolean z) {
        this.f54249a.set(0, z);
    }

    /* renamed from: a */
    public boolean m19844a() {
        return this.f54248a != null;
    }

    /* renamed from: a */
    public boolean m19842a(C17052ii iiVar) {
        if (iiVar == null) {
            return false;
        }
        boolean a = m19844a();
        boolean a2 = iiVar.m19844a();
        if ((a || a2) && (!a || !a2 || !this.f54248a.equals(iiVar.f54248a))) {
            return false;
        }
        boolean b = m19839b();
        boolean b2 = iiVar.m19839b();
        if ((b || b2) && (!b || !b2 || !this.f54247a.m20139a(iiVar.f54247a))) {
            return false;
        }
        boolean c = m19837c();
        boolean c2 = iiVar.m19837c();
        if ((c || c2) && (!c || !c2 || !this.f54252b.equals(iiVar.f54252b))) {
            return false;
        }
        boolean d = m19835d();
        boolean d2 = iiVar.m19835d();
        if ((d || d2) && (!d || !d2 || !this.f54253c.equals(iiVar.f54253c))) {
            return false;
        }
        boolean e = m19833e();
        boolean e2 = iiVar.m19833e();
        if ((e || e2) && (!e || !e2 || !this.f54254d.equals(iiVar.f54254d))) {
            return false;
        }
        boolean f = m19831f();
        boolean f2 = iiVar.m19831f();
        if ((f || f2) && (!f || !f2 || !this.f54255e.equals(iiVar.f54255e))) {
            return false;
        }
        boolean g = m19830g();
        boolean g2 = iiVar.m19830g();
        if ((g || g2) && (!g || !g2 || !this.f54256f.equals(iiVar.f54256f))) {
            return false;
        }
        boolean h = m19829h();
        boolean h2 = iiVar.m19829h();
        if ((h || h2) && (!h || !h2 || !this.f54246a.m20211a(iiVar.f54246a))) {
            return false;
        }
        boolean i = m19828i();
        boolean i2 = iiVar.m19828i();
        if ((i || i2) && (!i || !i2 || this.f54251a != iiVar.f54251a)) {
            return false;
        }
        boolean j = m19827j();
        boolean j2 = iiVar.m19827j();
        if ((j || j2) && (!j || !j2 || !this.f54250a.equals(iiVar.f54250a))) {
            return false;
        }
        boolean k = m19826k();
        boolean k2 = iiVar.m19826k();
        if ((k || k2) && (!k || !k2 || !this.f54257g.equals(iiVar.f54257g))) {
            return false;
        }
        boolean l = m19825l();
        boolean l2 = iiVar.m19825l();
        if (l || l2) {
            return l && l2 && this.f54258h.equals(iiVar.f54258h);
        }
        return true;
    }

    /* renamed from: b */
    public String m19840b() {
        return this.f54253c;
    }

    @Override // com.xiaomi.push.AbstractC17060iq
    /* renamed from: b */
    public void mo19719b(AbstractC17015gz gzVar) {
        m19845a();
        gzVar.mo19685a(f54233i);
        if (this.f54248a != null && m19844a()) {
            gzVar.mo19688a(f54234j);
            gzVar.mo19684a(this.f54248a);
            gzVar.mo19679b();
        }
        if (this.f54247a != null && m19839b()) {
            gzVar.mo19688a(f54235k);
            this.f54247a.mo19719b(gzVar);
            gzVar.mo19679b();
        }
        if (this.f54252b != null) {
            gzVar.mo19688a(f54236l);
            gzVar.mo19684a(this.f54252b);
            gzVar.mo19679b();
        }
        if (this.f54253c != null) {
            gzVar.mo19688a(f54237m);
            gzVar.mo19684a(this.f54253c);
            gzVar.mo19679b();
        }
        if (this.f54254d != null && m19833e()) {
            gzVar.mo19688a(f54238n);
            gzVar.mo19684a(this.f54254d);
            gzVar.mo19679b();
        }
        if (this.f54255e != null && m19831f()) {
            gzVar.mo19688a(f54239o);
            gzVar.mo19684a(this.f54255e);
            gzVar.mo19679b();
        }
        if (this.f54256f != null && m19830g()) {
            gzVar.mo19688a(f54240p);
            gzVar.mo19684a(this.f54256f);
            gzVar.mo19679b();
        }
        if (this.f54246a != null && m19829h()) {
            gzVar.mo19688a(f54241q);
            this.f54246a.mo19719b(gzVar);
            gzVar.mo19679b();
        }
        if (m19828i()) {
            gzVar.mo19688a(f54242r);
            gzVar.mo19681a(this.f54251a);
            gzVar.mo19679b();
        }
        if (this.f54250a != null && m19827j()) {
            gzVar.mo19688a(f54243s);
            gzVar.mo19686a(new C17014gy((byte) 11, (byte) 11, this.f54250a.size()));
            for (Map.Entry<String, String> entry : this.f54250a.entrySet()) {
                gzVar.mo19684a(entry.getKey());
                gzVar.mo19684a(entry.getValue());
            }
            gzVar.mo19675d();
            gzVar.mo19679b();
        }
        if (this.f54257g != null && m19826k()) {
            gzVar.mo19688a(f54244t);
            gzVar.mo19684a(this.f54257g);
            gzVar.mo19679b();
        }
        if (this.f54258h != null && m19825l()) {
            gzVar.mo19688a(f54245u);
            gzVar.mo19684a(this.f54258h);
            gzVar.mo19679b();
        }
        gzVar.mo19677c();
        gzVar.mo19692a();
    }

    /* renamed from: b */
    public boolean m19839b() {
        return this.f54247a != null;
    }

    /* renamed from: c */
    public String m19838c() {
        return this.f54255e;
    }

    /* renamed from: c */
    public boolean m19837c() {
        return this.f54252b != null;
    }

    /* renamed from: d */
    public String m19836d() {
        return this.f54256f;
    }

    /* renamed from: d */
    public boolean m19835d() {
        return this.f54253c != null;
    }

    /* renamed from: e */
    public String m19834e() {
        return this.f54257g;
    }

    /* renamed from: e */
    public boolean m19833e() {
        return this.f54254d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C17052ii)) {
            return m19842a((C17052ii) obj);
        }
        return false;
    }

    /* renamed from: f */
    public String m19832f() {
        return this.f54258h;
    }

    /* renamed from: f */
    public boolean m19831f() {
        return this.f54255e != null;
    }

    /* renamed from: g */
    public boolean m19830g() {
        return this.f54256f != null;
    }

    /* renamed from: h */
    public boolean m19829h() {
        return this.f54246a != null;
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: i */
    public boolean m19828i() {
        return this.f54249a.get(0);
    }

    /* renamed from: j */
    public boolean m19827j() {
        return this.f54250a != null;
    }

    /* renamed from: k */
    public boolean m19826k() {
        return this.f54257g != null;
    }

    /* renamed from: l */
    public boolean m19825l() {
        return this.f54258h != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionSendMessage(");
        if (m19844a()) {
            sb.append("debug:");
            String str = this.f54248a;
            if (str == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m19839b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            C17037hu huVar = this.f54247a;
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
        String str2 = this.f54252b;
        if (str2 == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f54253c;
        if (str3 == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str3);
        }
        if (m19833e()) {
            sb.append(", ");
            sb.append("packageName:");
            String str4 = this.f54254d;
            if (str4 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str4);
            }
        }
        if (m19831f()) {
            sb.append(", ");
            sb.append("topic:");
            String str5 = this.f54255e;
            if (str5 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str5);
            }
        }
        if (m19830g()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str6 = this.f54256f;
            if (str6 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str6);
            }
        }
        if (m19829h()) {
            sb.append(", ");
            sb.append("message:");
            C17034hr hrVar = this.f54246a;
            if (hrVar == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(hrVar);
            }
        }
        if (m19828i()) {
            sb.append(", ");
            sb.append("needAck:");
            sb.append(this.f54251a);
        }
        if (m19827j()) {
            sb.append(", ");
            sb.append("params:");
            Map<String, String> map = this.f54250a;
            if (map == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(map);
            }
        }
        if (m19826k()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f54257g;
            if (str7 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str7);
            }
        }
        if (m19825l()) {
            sb.append(", ");
            sb.append("userAccount:");
            String str8 = this.f54258h;
            if (str8 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str8);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
