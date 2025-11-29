package com.xiaomi.push;

import com.amazonaws.services.p092s3.internal.Constants;
import java.io.Serializable;
import java.util.BitSet;

/* renamed from: com.xiaomi.push.ex */
/* loaded from: classes5.dex */
public class C16945ex implements AbstractC17060iq<C16945ex, Object>, Serializable, Cloneable {

    /* renamed from: f */
    private static final C17019hc f53292f = new C17019hc("StatsEvent");

    /* renamed from: g */
    private static final C17008gv f53293g = new C17008gv("", (byte) 3, 1);

    /* renamed from: h */
    private static final C17008gv f53294h = new C17008gv("", (byte) 8, 2);

    /* renamed from: i */
    private static final C17008gv f53295i = new C17008gv("", (byte) 8, 3);

    /* renamed from: j */
    private static final C17008gv f53296j = new C17008gv("", (byte) 11, 4);

    /* renamed from: k */
    private static final C17008gv f53297k = new C17008gv("", (byte) 11, 5);

    /* renamed from: l */
    private static final C17008gv f53298l = new C17008gv("", (byte) 8, 6);

    /* renamed from: m */
    private static final C17008gv f53299m = new C17008gv("", (byte) 11, 7);

    /* renamed from: n */
    private static final C17008gv f53300n = new C17008gv("", (byte) 11, 8);

    /* renamed from: o */
    private static final C17008gv f53301o = new C17008gv("", (byte) 8, 9);

    /* renamed from: p */
    private static final C17008gv f53302p = new C17008gv("", (byte) 8, 10);

    /* renamed from: a */
    public byte f53303a;

    /* renamed from: a */
    public int f53304a;

    /* renamed from: a */
    public String f53305a;

    /* renamed from: a */
    private BitSet f53306a = new BitSet(6);

    /* renamed from: b */
    public int f53307b;

    /* renamed from: b */
    public String f53308b;

    /* renamed from: c */
    public int f53309c;

    /* renamed from: c */
    public String f53310c;

    /* renamed from: d */
    public int f53311d;

    /* renamed from: d */
    public String f53312d;

    /* renamed from: e */
    public int f53313e;

    /* renamed from: a */
    public int compareTo(C16945ex exVar) {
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
        if (!getClass().equals(exVar.getClass())) {
            return getClass().getName().compareTo(exVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m20627a()).compareTo(Boolean.valueOf(exVar.m20627a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m20627a() && (a10 = C17002gq.m20338a(this.f53303a, exVar.f53303a)) != 0) {
            return a10;
        }
        int compareTo2 = Boolean.valueOf(m20620b()).compareTo(Boolean.valueOf(exVar.m20620b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m20620b() && (a9 = C17002gq.m20337a(this.f53304a, exVar.f53304a)) != 0) {
            return a9;
        }
        int compareTo3 = Boolean.valueOf(m20616c()).compareTo(Boolean.valueOf(exVar.m20616c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m20616c() && (a8 = C17002gq.m20337a(this.f53307b, exVar.f53307b)) != 0) {
            return a8;
        }
        int compareTo4 = Boolean.valueOf(m20612d()).compareTo(Boolean.valueOf(exVar.m20612d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (m20612d() && (a7 = C17002gq.m20334a(this.f53305a, exVar.f53305a)) != 0) {
            return a7;
        }
        int compareTo5 = Boolean.valueOf(m20608e()).compareTo(Boolean.valueOf(exVar.m20608e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (m20608e() && (a6 = C17002gq.m20334a(this.f53308b, exVar.f53308b)) != 0) {
            return a6;
        }
        int compareTo6 = Boolean.valueOf(m20606f()).compareTo(Boolean.valueOf(exVar.m20606f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (m20606f() && (a5 = C17002gq.m20337a(this.f53309c, exVar.f53309c)) != 0) {
            return a5;
        }
        int compareTo7 = Boolean.valueOf(m20604g()).compareTo(Boolean.valueOf(exVar.m20604g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (m20604g() && (a4 = C17002gq.m20334a(this.f53310c, exVar.f53310c)) != 0) {
            return a4;
        }
        int compareTo8 = Boolean.valueOf(m20603h()).compareTo(Boolean.valueOf(exVar.m20603h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (m20603h() && (a3 = C17002gq.m20334a(this.f53312d, exVar.f53312d)) != 0) {
            return a3;
        }
        int compareTo9 = Boolean.valueOf(m20602i()).compareTo(Boolean.valueOf(exVar.m20602i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (m20602i() && (a2 = C17002gq.m20337a(this.f53311d, exVar.f53311d)) != 0) {
            return a2;
        }
        int compareTo10 = Boolean.valueOf(m20601j()).compareTo(Boolean.valueOf(exVar.m20601j()));
        if (compareTo10 != 0) {
            return compareTo10;
        }
        if (!m20601j() || (a = C17002gq.m20337a(this.f53313e, exVar.f53313e)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public C16945ex m20626a(byte b) {
        this.f53303a = b;
        m20621a(true);
        return this;
    }

    /* renamed from: a */
    public C16945ex m20625a(int i) {
        this.f53304a = i;
        m20617b(true);
        return this;
    }

    /* renamed from: a */
    public C16945ex m20622a(String str) {
        this.f53305a = str;
        return this;
    }

    /* renamed from: a */
    public void m20628a() {
        if (this.f53305a == null) {
            throw new C17074jc("Required field 'connpt' was not present! Struct: " + toString());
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
                if (!m20627a()) {
                    throw new C17074jc("Required field 'chid' was not found in serialized data! Struct: " + toString());
                } else if (!m20620b()) {
                    throw new C17074jc("Required field 'type' was not found in serialized data! Struct: " + toString());
                } else if (m20616c()) {
                    m20628a();
                    return;
                } else {
                    throw new C17074jc("Required field 'value' was not found in serialized data! Struct: " + toString());
                }
            } else {
                switch (h.f53528c) {
                    case 1:
                        if (h.f53527b == 3) {
                            this.f53303a = gzVar.mo19664q();
                            m20621a(true);
                            continue;
                            gzVar.mo19669i();
                        }
                        break;
                    case 2:
                        if (h.f53527b == 8) {
                            this.f53304a = gzVar.mo19662s();
                            m20617b(true);
                            continue;
                            gzVar.mo19669i();
                        }
                        break;
                    case 3:
                        if (h.f53527b == 8) {
                            this.f53307b = gzVar.mo19662s();
                            m20613c(true);
                            continue;
                            gzVar.mo19669i();
                        }
                        break;
                    case 4:
                        if (h.f53527b == 11) {
                            this.f53305a = gzVar.mo19631v();
                            continue;
                            gzVar.mo19669i();
                        }
                        break;
                    case 5:
                        if (h.f53527b == 11) {
                            this.f53308b = gzVar.mo19631v();
                            continue;
                            gzVar.mo19669i();
                        }
                        break;
                    case 6:
                        if (h.f53527b == 8) {
                            this.f53309c = gzVar.mo19662s();
                            m20609d(true);
                            continue;
                            gzVar.mo19669i();
                        }
                        break;
                    case 7:
                        if (h.f53527b == 11) {
                            this.f53310c = gzVar.mo19631v();
                            continue;
                            gzVar.mo19669i();
                        }
                        break;
                    case 8:
                        if (h.f53527b == 11) {
                            this.f53312d = gzVar.mo19631v();
                            continue;
                            gzVar.mo19669i();
                        }
                        break;
                    case 9:
                        if (h.f53527b == 8) {
                            this.f53311d = gzVar.mo19662s();
                            m20607e(true);
                            continue;
                            gzVar.mo19669i();
                        }
                        break;
                    case 10:
                        if (h.f53527b == 8) {
                            this.f53313e = gzVar.mo19662s();
                            m20605f(true);
                            continue;
                            gzVar.mo19669i();
                        }
                        break;
                }
                C17017ha.m20312a(gzVar, h.f53527b);
                gzVar.mo19669i();
            }
        }
    }

    /* renamed from: a */
    public void m20621a(boolean z) {
        this.f53306a.set(0, z);
    }

    /* renamed from: a */
    public boolean m20627a() {
        return this.f53306a.get(0);
    }

    /* renamed from: a */
    public boolean m20623a(C16945ex exVar) {
        if (exVar == null || this.f53303a != exVar.f53303a || this.f53304a != exVar.f53304a || this.f53307b != exVar.f53307b) {
            return false;
        }
        boolean d = m20612d();
        boolean d2 = exVar.m20612d();
        if ((d || d2) && (!d || !d2 || !this.f53305a.equals(exVar.f53305a))) {
            return false;
        }
        boolean e = m20608e();
        boolean e2 = exVar.m20608e();
        if ((e || e2) && (!e || !e2 || !this.f53308b.equals(exVar.f53308b))) {
            return false;
        }
        boolean f = m20606f();
        boolean f2 = exVar.m20606f();
        if ((f || f2) && (!f || !f2 || this.f53309c != exVar.f53309c)) {
            return false;
        }
        boolean g = m20604g();
        boolean g2 = exVar.m20604g();
        if ((g || g2) && (!g || !g2 || !this.f53310c.equals(exVar.f53310c))) {
            return false;
        }
        boolean h = m20603h();
        boolean h2 = exVar.m20603h();
        if ((h || h2) && (!h || !h2 || !this.f53312d.equals(exVar.f53312d))) {
            return false;
        }
        boolean i = m20602i();
        boolean i2 = exVar.m20602i();
        if ((i || i2) && (!i || !i2 || this.f53311d != exVar.f53311d)) {
            return false;
        }
        boolean j = m20601j();
        boolean j2 = exVar.m20601j();
        if (j || j2) {
            return j && j2 && this.f53313e == exVar.f53313e;
        }
        return true;
    }

    /* renamed from: b */
    public C16945ex m20619b(int i) {
        this.f53307b = i;
        m20613c(true);
        return this;
    }

    /* renamed from: b */
    public C16945ex m20618b(String str) {
        this.f53308b = str;
        return this;
    }

    @Override // com.xiaomi.push.AbstractC17060iq
    /* renamed from: b */
    public void mo19719b(AbstractC17015gz gzVar) {
        m20628a();
        gzVar.mo19685a(f53292f);
        gzVar.mo19688a(f53293g);
        gzVar.mo19691a(this.f53303a);
        gzVar.mo19679b();
        gzVar.mo19688a(f53294h);
        gzVar.mo19690a(this.f53304a);
        gzVar.mo19679b();
        gzVar.mo19688a(f53295i);
        gzVar.mo19690a(this.f53307b);
        gzVar.mo19679b();
        if (this.f53305a != null) {
            gzVar.mo19688a(f53296j);
            gzVar.mo19684a(this.f53305a);
            gzVar.mo19679b();
        }
        if (this.f53308b != null && m20608e()) {
            gzVar.mo19688a(f53297k);
            gzVar.mo19684a(this.f53308b);
            gzVar.mo19679b();
        }
        if (m20606f()) {
            gzVar.mo19688a(f53298l);
            gzVar.mo19690a(this.f53309c);
            gzVar.mo19679b();
        }
        if (this.f53310c != null && m20604g()) {
            gzVar.mo19688a(f53299m);
            gzVar.mo19684a(this.f53310c);
            gzVar.mo19679b();
        }
        if (this.f53312d != null && m20603h()) {
            gzVar.mo19688a(f53300n);
            gzVar.mo19684a(this.f53312d);
            gzVar.mo19679b();
        }
        if (m20602i()) {
            gzVar.mo19688a(f53301o);
            gzVar.mo19690a(this.f53311d);
            gzVar.mo19679b();
        }
        if (m20601j()) {
            gzVar.mo19688a(f53302p);
            gzVar.mo19690a(this.f53313e);
            gzVar.mo19679b();
        }
        gzVar.mo19677c();
        gzVar.mo19692a();
    }

    /* renamed from: b */
    public void m20617b(boolean z) {
        this.f53306a.set(1, z);
    }

    /* renamed from: b */
    public boolean m20620b() {
        return this.f53306a.get(1);
    }

    /* renamed from: c */
    public C16945ex m20615c(int i) {
        this.f53309c = i;
        m20609d(true);
        return this;
    }

    /* renamed from: c */
    public C16945ex m20614c(String str) {
        this.f53310c = str;
        return this;
    }

    /* renamed from: c */
    public void m20613c(boolean z) {
        this.f53306a.set(2, z);
    }

    /* renamed from: c */
    public boolean m20616c() {
        return this.f53306a.get(2);
    }

    /* renamed from: d */
    public C16945ex m20611d(int i) {
        this.f53311d = i;
        m20607e(true);
        return this;
    }

    /* renamed from: d */
    public C16945ex m20610d(String str) {
        this.f53312d = str;
        return this;
    }

    /* renamed from: d */
    public void m20609d(boolean z) {
        this.f53306a.set(3, z);
    }

    /* renamed from: d */
    public boolean m20612d() {
        return this.f53305a != null;
    }

    /* renamed from: e */
    public void m20607e(boolean z) {
        this.f53306a.set(4, z);
    }

    /* renamed from: e */
    public boolean m20608e() {
        return this.f53308b != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C16945ex)) {
            return m20623a((C16945ex) obj);
        }
        return false;
    }

    /* renamed from: f */
    public void m20605f(boolean z) {
        this.f53306a.set(5, z);
    }

    /* renamed from: f */
    public boolean m20606f() {
        return this.f53306a.get(3);
    }

    /* renamed from: g */
    public boolean m20604g() {
        return this.f53310c != null;
    }

    /* renamed from: h */
    public boolean m20603h() {
        return this.f53312d != null;
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: i */
    public boolean m20602i() {
        return this.f53306a.get(4);
    }

    /* renamed from: j */
    public boolean m20601j() {
        return this.f53306a.get(5);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("StatsEvent(");
        sb.append("chid:");
        sb.append((int) this.f53303a);
        sb.append(", ");
        sb.append("type:");
        sb.append(this.f53304a);
        sb.append(", ");
        sb.append("value:");
        sb.append(this.f53307b);
        sb.append(", ");
        sb.append("connpt:");
        String str = this.f53305a;
        if (str == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str);
        }
        if (m20608e()) {
            sb.append(", ");
            sb.append("host:");
            String str2 = this.f53308b;
            if (str2 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str2);
            }
        }
        if (m20606f()) {
            sb.append(", ");
            sb.append("subvalue:");
            sb.append(this.f53309c);
        }
        if (m20604g()) {
            sb.append(", ");
            sb.append("annotation:");
            String str3 = this.f53310c;
            if (str3 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str3);
            }
        }
        if (m20603h()) {
            sb.append(", ");
            sb.append("user:");
            String str4 = this.f53312d;
            if (str4 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str4);
            }
        }
        if (m20602i()) {
            sb.append(", ");
            sb.append("time:");
            sb.append(this.f53311d);
        }
        if (m20601j()) {
            sb.append(", ");
            sb.append("clientIp:");
            sb.append(this.f53313e);
        }
        sb.append(")");
        return sb.toString();
    }
}
