package com.xiaomi.push;

import com.amazonaws.services.p092s3.internal.Constants;
import java.io.Serializable;
import java.util.BitSet;

/* renamed from: com.xiaomi.push.ik */
/* loaded from: classes3.dex */
public class C17054ik implements AbstractC17060iq<C17054ik, Object>, Serializable, Cloneable {

    /* renamed from: h */
    private static final C17019hc f54276h = new C17019hc("XmPushActionSubscriptionResult");

    /* renamed from: i */
    private static final C17008gv f54277i = new C17008gv("", (byte) 11, 1);

    /* renamed from: j */
    private static final C17008gv f54278j = new C17008gv("", (byte) 12, 2);

    /* renamed from: k */
    private static final C17008gv f54279k = new C17008gv("", (byte) 11, 3);

    /* renamed from: l */
    private static final C17008gv f54280l = new C17008gv("", (byte) 11, 4);

    /* renamed from: m */
    private static final C17008gv f54281m = new C17008gv("", (byte) 10, 6);

    /* renamed from: n */
    private static final C17008gv f54282n = new C17008gv("", (byte) 11, 7);

    /* renamed from: o */
    private static final C17008gv f54283o = new C17008gv("", (byte) 11, 8);

    /* renamed from: p */
    private static final C17008gv f54284p = new C17008gv("", (byte) 11, 9);

    /* renamed from: q */
    private static final C17008gv f54285q = new C17008gv("", (byte) 11, 10);

    /* renamed from: a */
    public long f54286a;

    /* renamed from: a */
    public C17037hu f54287a;

    /* renamed from: a */
    public String f54288a;

    /* renamed from: a */
    private BitSet f54289a = new BitSet(1);

    /* renamed from: b */
    public String f54290b;

    /* renamed from: c */
    public String f54291c;

    /* renamed from: d */
    public String f54292d;

    /* renamed from: e */
    public String f54293e;

    /* renamed from: f */
    public String f54294f;

    /* renamed from: g */
    public String f54295g;

    /* renamed from: a */
    public int compareTo(C17054ik ikVar) {
        int a;
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        int a8;
        int a9;
        if (!getClass().equals(ikVar.getClass())) {
            return getClass().getName().compareTo(ikVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m19806a()).compareTo(Boolean.valueOf(ikVar.m19806a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m19806a() && (a9 = C17002gq.m20334a(this.f54288a, ikVar.f54288a)) != 0) {
            return a9;
        }
        int compareTo2 = Boolean.valueOf(m19801b()).compareTo(Boolean.valueOf(ikVar.m19801b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m19801b() && (a8 = C17002gq.m20335a(this.f54287a, ikVar.f54287a)) != 0) {
            return a8;
        }
        int compareTo3 = Boolean.valueOf(m19799c()).compareTo(Boolean.valueOf(ikVar.m19799c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m19799c() && (a7 = C17002gq.m20334a(this.f54290b, ikVar.f54290b)) != 0) {
            return a7;
        }
        int compareTo4 = Boolean.valueOf(m19798d()).compareTo(Boolean.valueOf(ikVar.m19798d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (m19798d() && (a6 = C17002gq.m20334a(this.f54291c, ikVar.f54291c)) != 0) {
            return a6;
        }
        int compareTo5 = Boolean.valueOf(m19797e()).compareTo(Boolean.valueOf(ikVar.m19797e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (m19797e() && (a5 = C17002gq.m20336a(this.f54286a, ikVar.f54286a)) != 0) {
            return a5;
        }
        int compareTo6 = Boolean.valueOf(m19796f()).compareTo(Boolean.valueOf(ikVar.m19796f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (m19796f() && (a4 = C17002gq.m20334a(this.f54292d, ikVar.f54292d)) != 0) {
            return a4;
        }
        int compareTo7 = Boolean.valueOf(m19795g()).compareTo(Boolean.valueOf(ikVar.m19795g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (m19795g() && (a3 = C17002gq.m20334a(this.f54293e, ikVar.f54293e)) != 0) {
            return a3;
        }
        int compareTo8 = Boolean.valueOf(m19794h()).compareTo(Boolean.valueOf(ikVar.m19794h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (m19794h() && (a2 = C17002gq.m20334a(this.f54294f, ikVar.f54294f)) != 0) {
            return a2;
        }
        int compareTo9 = Boolean.valueOf(m19793i()).compareTo(Boolean.valueOf(ikVar.m19793i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (!m19793i() || (a = C17002gq.m20334a(this.f54295g, ikVar.f54295g)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public String m19808a() {
        return this.f54290b;
    }

    /* renamed from: a */
    public void m19807a() {
        if (this.f54290b == null) {
            throw new C17074jc("Required field 'id' was not present! Struct: " + toString());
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
                m19807a();
                return;
            }
            switch (h.f53528c) {
                case 1:
                    if (h.f53527b == 11) {
                        this.f54288a = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 2:
                    if (h.f53527b == 12) {
                        this.f54287a = new C17037hu();
                        this.f54287a.mo19720a(gzVar);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 3:
                    if (h.f53527b == 11) {
                        this.f54290b = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 4:
                    if (h.f53527b == 11) {
                        this.f54291c = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 6:
                    if (h.f53527b == 10) {
                        this.f54286a = gzVar.mo19661t();
                        m19803a(true);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 7:
                    if (h.f53527b == 11) {
                        this.f54292d = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 8:
                    if (h.f53527b == 11) {
                        this.f54293e = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 9:
                    if (h.f53527b == 11) {
                        this.f54294f = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 10:
                    if (h.f53527b == 11) {
                        this.f54295g = gzVar.mo19631v();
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
    public void m19803a(boolean z) {
        this.f54289a.set(0, z);
    }

    /* renamed from: a */
    public boolean m19806a() {
        return this.f54288a != null;
    }

    /* renamed from: a */
    public boolean m19804a(C17054ik ikVar) {
        if (ikVar == null) {
            return false;
        }
        boolean a = m19806a();
        boolean a2 = ikVar.m19806a();
        if ((a || a2) && (!a || !a2 || !this.f54288a.equals(ikVar.f54288a))) {
            return false;
        }
        boolean b = m19801b();
        boolean b2 = ikVar.m19801b();
        if ((b || b2) && (!b || !b2 || !this.f54287a.m20139a(ikVar.f54287a))) {
            return false;
        }
        boolean c = m19799c();
        boolean c2 = ikVar.m19799c();
        if ((c || c2) && (!c || !c2 || !this.f54290b.equals(ikVar.f54290b))) {
            return false;
        }
        boolean d = m19798d();
        boolean d2 = ikVar.m19798d();
        if ((d || d2) && (!d || !d2 || !this.f54291c.equals(ikVar.f54291c))) {
            return false;
        }
        boolean e = m19797e();
        boolean e2 = ikVar.m19797e();
        if ((e || e2) && (!e || !e2 || this.f54286a != ikVar.f54286a)) {
            return false;
        }
        boolean f = m19796f();
        boolean f2 = ikVar.m19796f();
        if ((f || f2) && (!f || !f2 || !this.f54292d.equals(ikVar.f54292d))) {
            return false;
        }
        boolean g = m19795g();
        boolean g2 = ikVar.m19795g();
        if ((g || g2) && (!g || !g2 || !this.f54293e.equals(ikVar.f54293e))) {
            return false;
        }
        boolean h = m19794h();
        boolean h2 = ikVar.m19794h();
        if ((h || h2) && (!h || !h2 || !this.f54294f.equals(ikVar.f54294f))) {
            return false;
        }
        boolean i = m19793i();
        boolean i2 = ikVar.m19793i();
        if (i || i2) {
            return i && i2 && this.f54295g.equals(ikVar.f54295g);
        }
        return true;
    }

    /* renamed from: b */
    public String m19802b() {
        return this.f54293e;
    }

    @Override // com.xiaomi.push.AbstractC17060iq
    /* renamed from: b */
    public void mo19719b(AbstractC17015gz gzVar) {
        m19807a();
        gzVar.mo19685a(f54276h);
        if (this.f54288a != null && m19806a()) {
            gzVar.mo19688a(f54277i);
            gzVar.mo19684a(this.f54288a);
            gzVar.mo19679b();
        }
        if (this.f54287a != null && m19801b()) {
            gzVar.mo19688a(f54278j);
            this.f54287a.mo19719b(gzVar);
            gzVar.mo19679b();
        }
        if (this.f54290b != null) {
            gzVar.mo19688a(f54279k);
            gzVar.mo19684a(this.f54290b);
            gzVar.mo19679b();
        }
        if (this.f54291c != null && m19798d()) {
            gzVar.mo19688a(f54280l);
            gzVar.mo19684a(this.f54291c);
            gzVar.mo19679b();
        }
        if (m19797e()) {
            gzVar.mo19688a(f54281m);
            gzVar.mo19689a(this.f54286a);
            gzVar.mo19679b();
        }
        if (this.f54292d != null && m19796f()) {
            gzVar.mo19688a(f54282n);
            gzVar.mo19684a(this.f54292d);
            gzVar.mo19679b();
        }
        if (this.f54293e != null && m19795g()) {
            gzVar.mo19688a(f54283o);
            gzVar.mo19684a(this.f54293e);
            gzVar.mo19679b();
        }
        if (this.f54294f != null && m19794h()) {
            gzVar.mo19688a(f54284p);
            gzVar.mo19684a(this.f54294f);
            gzVar.mo19679b();
        }
        if (this.f54295g != null && m19793i()) {
            gzVar.mo19688a(f54285q);
            gzVar.mo19684a(this.f54295g);
            gzVar.mo19679b();
        }
        gzVar.mo19677c();
        gzVar.mo19692a();
    }

    /* renamed from: b */
    public boolean m19801b() {
        return this.f54287a != null;
    }

    /* renamed from: c */
    public String m19800c() {
        return this.f54295g;
    }

    /* renamed from: c */
    public boolean m19799c() {
        return this.f54290b != null;
    }

    /* renamed from: d */
    public boolean m19798d() {
        return this.f54291c != null;
    }

    /* renamed from: e */
    public boolean m19797e() {
        return this.f54289a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C17054ik)) {
            return m19804a((C17054ik) obj);
        }
        return false;
    }

    /* renamed from: f */
    public boolean m19796f() {
        return this.f54292d != null;
    }

    /* renamed from: g */
    public boolean m19795g() {
        return this.f54293e != null;
    }

    /* renamed from: h */
    public boolean m19794h() {
        return this.f54294f != null;
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: i */
    public boolean m19793i() {
        return this.f54295g != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionSubscriptionResult(");
        if (m19806a()) {
            sb.append("debug:");
            String str = this.f54288a;
            if (str == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m19801b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            C17037hu huVar = this.f54287a;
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
        String str2 = this.f54290b;
        if (str2 == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str2);
        }
        if (m19798d()) {
            sb.append(", ");
            sb.append("appId:");
            String str3 = this.f54291c;
            if (str3 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str3);
            }
        }
        if (m19797e()) {
            sb.append(", ");
            sb.append("errorCode:");
            sb.append(this.f54286a);
        }
        if (m19796f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f54292d;
            if (str4 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str4);
            }
        }
        if (m19795g()) {
            sb.append(", ");
            sb.append("topic:");
            String str5 = this.f54293e;
            if (str5 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str5);
            }
        }
        if (m19794h()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f54294f;
            if (str6 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str6);
            }
        }
        if (m19793i()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f54295g;
            if (str7 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str7);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
