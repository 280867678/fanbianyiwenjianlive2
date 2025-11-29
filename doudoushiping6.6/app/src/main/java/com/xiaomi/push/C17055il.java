package com.xiaomi.push;

import com.amazonaws.services.p092s3.internal.Constants;
import java.io.Serializable;
import java.util.BitSet;

/* renamed from: com.xiaomi.push.il */
/* loaded from: classes3.dex */
public class C17055il implements AbstractC17060iq<C17055il, Object>, Serializable, Cloneable {

    /* renamed from: j */
    private static final C17019hc f54296j = new C17019hc("XmPushActionUnRegistration");

    /* renamed from: k */
    private static final C17008gv f54297k = new C17008gv("", (byte) 11, 1);

    /* renamed from: l */
    private static final C17008gv f54298l = new C17008gv("", (byte) 12, 2);

    /* renamed from: m */
    private static final C17008gv f54299m = new C17008gv("", (byte) 11, 3);

    /* renamed from: n */
    private static final C17008gv f54300n = new C17008gv("", (byte) 11, 4);

    /* renamed from: o */
    private static final C17008gv f54301o = new C17008gv("", (byte) 11, 5);

    /* renamed from: p */
    private static final C17008gv f54302p = new C17008gv("", (byte) 11, 6);

    /* renamed from: q */
    private static final C17008gv f54303q = new C17008gv("", (byte) 11, 7);

    /* renamed from: r */
    private static final C17008gv f54304r = new C17008gv("", (byte) 11, 8);

    /* renamed from: s */
    private static final C17008gv f54305s = new C17008gv("", (byte) 11, 9);

    /* renamed from: t */
    private static final C17008gv f54306t = new C17008gv("", (byte) 11, 10);

    /* renamed from: u */
    private static final C17008gv f54307u = new C17008gv("", (byte) 2, 11);

    /* renamed from: v */
    private static final C17008gv f54308v = new C17008gv("", (byte) 10, 12);

    /* renamed from: a */
    public long f54309a;

    /* renamed from: a */
    public C17037hu f54310a;

    /* renamed from: a */
    public String f54311a;

    /* renamed from: a */
    private BitSet f54312a = new BitSet(2);

    /* renamed from: a */
    public boolean f54313a = true;

    /* renamed from: b */
    public String f54314b;

    /* renamed from: c */
    public String f54315c;

    /* renamed from: d */
    public String f54316d;

    /* renamed from: e */
    public String f54317e;

    /* renamed from: f */
    public String f54318f;

    /* renamed from: g */
    public String f54319g;

    /* renamed from: h */
    public String f54320h;

    /* renamed from: i */
    public String f54321i;

    /* renamed from: a */
    public int compareTo(C17055il ilVar) {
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
        if (!getClass().equals(ilVar.getClass())) {
            return getClass().getName().compareTo(ilVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m19791a()).compareTo(Boolean.valueOf(ilVar.m19791a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m19791a() && (a12 = C17002gq.m20334a(this.f54311a, ilVar.f54311a)) != 0) {
            return a12;
        }
        int compareTo2 = Boolean.valueOf(m19786b()).compareTo(Boolean.valueOf(ilVar.m19786b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m19786b() && (a11 = C17002gq.m20335a(this.f54310a, ilVar.f54310a)) != 0) {
            return a11;
        }
        int compareTo3 = Boolean.valueOf(m19783c()).compareTo(Boolean.valueOf(ilVar.m19783c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m19783c() && (a10 = C17002gq.m20334a(this.f54314b, ilVar.f54314b)) != 0) {
            return a10;
        }
        int compareTo4 = Boolean.valueOf(m19781d()).compareTo(Boolean.valueOf(ilVar.m19781d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (m19781d() && (a9 = C17002gq.m20334a(this.f54315c, ilVar.f54315c)) != 0) {
            return a9;
        }
        int compareTo5 = Boolean.valueOf(m19779e()).compareTo(Boolean.valueOf(ilVar.m19779e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (m19779e() && (a8 = C17002gq.m20334a(this.f54316d, ilVar.f54316d)) != 0) {
            return a8;
        }
        int compareTo6 = Boolean.valueOf(m19777f()).compareTo(Boolean.valueOf(ilVar.m19777f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (m19777f() && (a7 = C17002gq.m20334a(this.f54317e, ilVar.f54317e)) != 0) {
            return a7;
        }
        int compareTo7 = Boolean.valueOf(m19776g()).compareTo(Boolean.valueOf(ilVar.m19776g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (m19776g() && (a6 = C17002gq.m20334a(this.f54318f, ilVar.f54318f)) != 0) {
            return a6;
        }
        int compareTo8 = Boolean.valueOf(m19775h()).compareTo(Boolean.valueOf(ilVar.m19775h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (m19775h() && (a5 = C17002gq.m20334a(this.f54319g, ilVar.f54319g)) != 0) {
            return a5;
        }
        int compareTo9 = Boolean.valueOf(m19774i()).compareTo(Boolean.valueOf(ilVar.m19774i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (m19774i() && (a4 = C17002gq.m20334a(this.f54320h, ilVar.f54320h)) != 0) {
            return a4;
        }
        int compareTo10 = Boolean.valueOf(m19773j()).compareTo(Boolean.valueOf(ilVar.m19773j()));
        if (compareTo10 != 0) {
            return compareTo10;
        }
        if (m19773j() && (a3 = C17002gq.m20334a(this.f54321i, ilVar.f54321i)) != 0) {
            return a3;
        }
        int compareTo11 = Boolean.valueOf(m19772k()).compareTo(Boolean.valueOf(ilVar.m19772k()));
        if (compareTo11 != 0) {
            return compareTo11;
        }
        if (m19772k() && (a2 = C17002gq.m20326a(this.f54313a, ilVar.f54313a)) != 0) {
            return a2;
        }
        int compareTo12 = Boolean.valueOf(m19771l()).compareTo(Boolean.valueOf(ilVar.m19771l()));
        if (compareTo12 != 0) {
            return compareTo12;
        }
        if (!m19771l() || (a = C17002gq.m20336a(this.f54309a, ilVar.f54309a)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public C17055il m19788a(String str) {
        this.f54314b = str;
        return this;
    }

    /* renamed from: a */
    public void m19792a() {
        if (this.f54314b == null) {
            throw new C17074jc("Required field 'id' was not present! Struct: " + toString());
        } else if (this.f54315c == null) {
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
                m19792a();
                return;
            }
            switch (h.f53528c) {
                case 1:
                    if (h.f53527b == 11) {
                        this.f54311a = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 2:
                    if (h.f53527b == 12) {
                        this.f54310a = new C17037hu();
                        this.f54310a.mo19720a(gzVar);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 3:
                    if (h.f53527b == 11) {
                        this.f54314b = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 4:
                    if (h.f53527b == 11) {
                        this.f54315c = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 5:
                    if (h.f53527b == 11) {
                        this.f54316d = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 6:
                    if (h.f53527b == 11) {
                        this.f54317e = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 7:
                    if (h.f53527b == 11) {
                        this.f54318f = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 8:
                    if (h.f53527b == 11) {
                        this.f54319g = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 9:
                    if (h.f53527b == 11) {
                        this.f54320h = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 10:
                    if (h.f53527b == 11) {
                        this.f54321i = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 11:
                    if (h.f53527b == 2) {
                        this.f54313a = gzVar.mo19665p();
                        m19787a(true);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 12:
                    if (h.f53527b == 10) {
                        this.f54309a = gzVar.mo19661t();
                        m19784b(true);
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
    public void m19787a(boolean z) {
        this.f54312a.set(0, z);
    }

    /* renamed from: a */
    public boolean m19791a() {
        return this.f54311a != null;
    }

    /* renamed from: a */
    public boolean m19789a(C17055il ilVar) {
        if (ilVar == null) {
            return false;
        }
        boolean a = m19791a();
        boolean a2 = ilVar.m19791a();
        if ((a || a2) && (!a || !a2 || !this.f54311a.equals(ilVar.f54311a))) {
            return false;
        }
        boolean b = m19786b();
        boolean b2 = ilVar.m19786b();
        if ((b || b2) && (!b || !b2 || !this.f54310a.m20139a(ilVar.f54310a))) {
            return false;
        }
        boolean c = m19783c();
        boolean c2 = ilVar.m19783c();
        if ((c || c2) && (!c || !c2 || !this.f54314b.equals(ilVar.f54314b))) {
            return false;
        }
        boolean d = m19781d();
        boolean d2 = ilVar.m19781d();
        if ((d || d2) && (!d || !d2 || !this.f54315c.equals(ilVar.f54315c))) {
            return false;
        }
        boolean e = m19779e();
        boolean e2 = ilVar.m19779e();
        if ((e || e2) && (!e || !e2 || !this.f54316d.equals(ilVar.f54316d))) {
            return false;
        }
        boolean f = m19777f();
        boolean f2 = ilVar.m19777f();
        if ((f || f2) && (!f || !f2 || !this.f54317e.equals(ilVar.f54317e))) {
            return false;
        }
        boolean g = m19776g();
        boolean g2 = ilVar.m19776g();
        if ((g || g2) && (!g || !g2 || !this.f54318f.equals(ilVar.f54318f))) {
            return false;
        }
        boolean h = m19775h();
        boolean h2 = ilVar.m19775h();
        if ((h || h2) && (!h || !h2 || !this.f54319g.equals(ilVar.f54319g))) {
            return false;
        }
        boolean i = m19774i();
        boolean i2 = ilVar.m19774i();
        if ((i || i2) && (!i || !i2 || !this.f54320h.equals(ilVar.f54320h))) {
            return false;
        }
        boolean j = m19773j();
        boolean j2 = ilVar.m19773j();
        if ((j || j2) && (!j || !j2 || !this.f54321i.equals(ilVar.f54321i))) {
            return false;
        }
        boolean k = m19772k();
        boolean k2 = ilVar.m19772k();
        if ((k || k2) && (!k || !k2 || this.f54313a != ilVar.f54313a)) {
            return false;
        }
        boolean l = m19771l();
        boolean l2 = ilVar.m19771l();
        if (l || l2) {
            return l && l2 && this.f54309a == ilVar.f54309a;
        }
        return true;
    }

    /* renamed from: b */
    public C17055il m19785b(String str) {
        this.f54315c = str;
        return this;
    }

    @Override // com.xiaomi.push.AbstractC17060iq
    /* renamed from: b */
    public void mo19719b(AbstractC17015gz gzVar) {
        m19792a();
        gzVar.mo19685a(f54296j);
        if (this.f54311a != null && m19791a()) {
            gzVar.mo19688a(f54297k);
            gzVar.mo19684a(this.f54311a);
            gzVar.mo19679b();
        }
        if (this.f54310a != null && m19786b()) {
            gzVar.mo19688a(f54298l);
            this.f54310a.mo19719b(gzVar);
            gzVar.mo19679b();
        }
        if (this.f54314b != null) {
            gzVar.mo19688a(f54299m);
            gzVar.mo19684a(this.f54314b);
            gzVar.mo19679b();
        }
        if (this.f54315c != null) {
            gzVar.mo19688a(f54300n);
            gzVar.mo19684a(this.f54315c);
            gzVar.mo19679b();
        }
        if (this.f54316d != null && m19779e()) {
            gzVar.mo19688a(f54301o);
            gzVar.mo19684a(this.f54316d);
            gzVar.mo19679b();
        }
        if (this.f54317e != null && m19777f()) {
            gzVar.mo19688a(f54302p);
            gzVar.mo19684a(this.f54317e);
            gzVar.mo19679b();
        }
        if (this.f54318f != null && m19776g()) {
            gzVar.mo19688a(f54303q);
            gzVar.mo19684a(this.f54318f);
            gzVar.mo19679b();
        }
        if (this.f54319g != null && m19775h()) {
            gzVar.mo19688a(f54304r);
            gzVar.mo19684a(this.f54319g);
            gzVar.mo19679b();
        }
        if (this.f54320h != null && m19774i()) {
            gzVar.mo19688a(f54305s);
            gzVar.mo19684a(this.f54320h);
            gzVar.mo19679b();
        }
        if (this.f54321i != null && m19773j()) {
            gzVar.mo19688a(f54306t);
            gzVar.mo19684a(this.f54321i);
            gzVar.mo19679b();
        }
        if (m19772k()) {
            gzVar.mo19688a(f54307u);
            gzVar.mo19681a(this.f54313a);
            gzVar.mo19679b();
        }
        if (m19771l()) {
            gzVar.mo19688a(f54308v);
            gzVar.mo19689a(this.f54309a);
            gzVar.mo19679b();
        }
        gzVar.mo19677c();
        gzVar.mo19692a();
    }

    /* renamed from: b */
    public void m19784b(boolean z) {
        this.f54312a.set(1, z);
    }

    /* renamed from: b */
    public boolean m19786b() {
        return this.f54310a != null;
    }

    /* renamed from: c */
    public C17055il m19782c(String str) {
        this.f54316d = str;
        return this;
    }

    /* renamed from: c */
    public boolean m19783c() {
        return this.f54314b != null;
    }

    /* renamed from: d */
    public C17055il m19780d(String str) {
        this.f54318f = str;
        return this;
    }

    /* renamed from: d */
    public boolean m19781d() {
        return this.f54315c != null;
    }

    /* renamed from: e */
    public C17055il m19778e(String str) {
        this.f54319g = str;
        return this;
    }

    /* renamed from: e */
    public boolean m19779e() {
        return this.f54316d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C17055il)) {
            return m19789a((C17055il) obj);
        }
        return false;
    }

    /* renamed from: f */
    public boolean m19777f() {
        return this.f54317e != null;
    }

    /* renamed from: g */
    public boolean m19776g() {
        return this.f54318f != null;
    }

    /* renamed from: h */
    public boolean m19775h() {
        return this.f54319g != null;
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: i */
    public boolean m19774i() {
        return this.f54320h != null;
    }

    /* renamed from: j */
    public boolean m19773j() {
        return this.f54321i != null;
    }

    /* renamed from: k */
    public boolean m19772k() {
        return this.f54312a.get(0);
    }

    /* renamed from: l */
    public boolean m19771l() {
        return this.f54312a.get(1);
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionUnRegistration(");
        if (m19791a()) {
            sb.append("debug:");
            String str = this.f54311a;
            if (str == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m19786b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            C17037hu huVar = this.f54310a;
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
        String str2 = this.f54314b;
        if (str2 == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f54315c;
        if (str3 == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str3);
        }
        if (m19779e()) {
            sb.append(", ");
            sb.append("regId:");
            String str4 = this.f54316d;
            if (str4 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str4);
            }
        }
        if (m19777f()) {
            sb.append(", ");
            sb.append("appVersion:");
            String str5 = this.f54317e;
            if (str5 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str5);
            }
        }
        if (m19776g()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f54318f;
            if (str6 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str6);
            }
        }
        if (m19775h()) {
            sb.append(", ");
            sb.append("token:");
            String str7 = this.f54319g;
            if (str7 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str7);
            }
        }
        if (m19774i()) {
            sb.append(", ");
            sb.append("deviceId:");
            String str8 = this.f54320h;
            if (str8 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str8);
            }
        }
        if (m19773j()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str9 = this.f54321i;
            if (str9 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str9);
            }
        }
        if (m19772k()) {
            sb.append(", ");
            sb.append("needAck:");
            sb.append(this.f54313a);
        }
        if (m19771l()) {
            sb.append(", ");
            sb.append("createdTs:");
            sb.append(this.f54309a);
        }
        sb.append(")");
        return sb.toString();
    }
}
