package com.xiaomi.push;

import com.amazonaws.services.p092s3.internal.Constants;
import com.umeng.commonsdk.proguard.C16075n;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.xiaomi.push.ij */
/* loaded from: classes3.dex */
public class C17053ij implements AbstractC17060iq<C17053ij, Object>, Serializable, Cloneable {

    /* renamed from: g */
    private static final C17019hc f54259g = new C17019hc("XmPushActionSubscription");

    /* renamed from: h */
    private static final C17008gv f54260h = new C17008gv("", (byte) 11, 1);

    /* renamed from: i */
    private static final C17008gv f54261i = new C17008gv("", (byte) 12, 2);

    /* renamed from: j */
    private static final C17008gv f54262j = new C17008gv("", (byte) 11, 3);

    /* renamed from: k */
    private static final C17008gv f54263k = new C17008gv("", (byte) 11, 4);

    /* renamed from: l */
    private static final C17008gv f54264l = new C17008gv("", (byte) 11, 5);

    /* renamed from: m */
    private static final C17008gv f54265m = new C17008gv("", (byte) 11, 6);

    /* renamed from: n */
    private static final C17008gv f54266n = new C17008gv("", (byte) 11, 7);

    /* renamed from: o */
    private static final C17008gv f54267o = new C17008gv("", C16075n.f50006m, 8);

    /* renamed from: a */
    public C17037hu f54268a;

    /* renamed from: a */
    public String f54269a;

    /* renamed from: a */
    public List<String> f54270a;

    /* renamed from: b */
    public String f54271b;

    /* renamed from: c */
    public String f54272c;

    /* renamed from: d */
    public String f54273d;

    /* renamed from: e */
    public String f54274e;

    /* renamed from: f */
    public String f54275f;

    /* renamed from: a */
    public int compareTo(C17053ij ijVar) {
        int a;
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        int a8;
        if (!getClass().equals(ijVar.getClass())) {
            return getClass().getName().compareTo(ijVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m19823a()).compareTo(Boolean.valueOf(ijVar.m19823a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m19823a() && (a8 = C17002gq.m20334a(this.f54269a, ijVar.f54269a)) != 0) {
            return a8;
        }
        int compareTo2 = Boolean.valueOf(m19819b()).compareTo(Boolean.valueOf(ijVar.m19819b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m19819b() && (a7 = C17002gq.m20335a(this.f54268a, ijVar.f54268a)) != 0) {
            return a7;
        }
        int compareTo3 = Boolean.valueOf(m19817c()).compareTo(Boolean.valueOf(ijVar.m19817c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m19817c() && (a6 = C17002gq.m20334a(this.f54271b, ijVar.f54271b)) != 0) {
            return a6;
        }
        int compareTo4 = Boolean.valueOf(m19815d()).compareTo(Boolean.valueOf(ijVar.m19815d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (m19815d() && (a5 = C17002gq.m20334a(this.f54272c, ijVar.f54272c)) != 0) {
            return a5;
        }
        int compareTo5 = Boolean.valueOf(m19813e()).compareTo(Boolean.valueOf(ijVar.m19813e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (m19813e() && (a4 = C17002gq.m20334a(this.f54273d, ijVar.f54273d)) != 0) {
            return a4;
        }
        int compareTo6 = Boolean.valueOf(m19811f()).compareTo(Boolean.valueOf(ijVar.m19811f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (m19811f() && (a3 = C17002gq.m20334a(this.f54274e, ijVar.f54274e)) != 0) {
            return a3;
        }
        int compareTo7 = Boolean.valueOf(m19810g()).compareTo(Boolean.valueOf(ijVar.m19810g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (m19810g() && (a2 = C17002gq.m20334a(this.f54275f, ijVar.f54275f)) != 0) {
            return a2;
        }
        int compareTo8 = Boolean.valueOf(m19809h()).compareTo(Boolean.valueOf(ijVar.m19809h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (!m19809h() || (a = C17002gq.m20330a(this.f54270a, ijVar.f54270a)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public C17053ij m19820a(String str) {
        this.f54271b = str;
        return this;
    }

    /* renamed from: a */
    public void m19824a() {
        if (this.f54271b == null) {
            throw new C17074jc("Required field 'id' was not present! Struct: " + toString());
        } else if (this.f54272c == null) {
            throw new C17074jc("Required field 'appId' was not present! Struct: " + toString());
        } else if (this.f54273d == null) {
            throw new C17074jc("Required field 'topic' was not present! Struct: " + toString());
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
                m19824a();
                return;
            }
            switch (h.f53528c) {
                case 1:
                    if (h.f53527b == 11) {
                        this.f54269a = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 2:
                    if (h.f53527b == 12) {
                        this.f54268a = new C17037hu();
                        this.f54268a.mo19720a(gzVar);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 3:
                    if (h.f53527b == 11) {
                        this.f54271b = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 4:
                    if (h.f53527b == 11) {
                        this.f54272c = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 5:
                    if (h.f53527b == 11) {
                        this.f54273d = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 6:
                    if (h.f53527b == 11) {
                        this.f54274e = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 7:
                    if (h.f53527b == 11) {
                        this.f54275f = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 8:
                    if (h.f53527b == 15) {
                        C17009gw l = gzVar.mo19633l();
                        this.f54270a = new ArrayList(l.f53530b);
                        for (int i = 0; i < l.f53530b; i++) {
                            this.f54270a.add(gzVar.mo19631v());
                        }
                        gzVar.mo19667m();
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
    public boolean m19823a() {
        return this.f54269a != null;
    }

    /* renamed from: a */
    public boolean m19821a(C17053ij ijVar) {
        if (ijVar == null) {
            return false;
        }
        boolean a = m19823a();
        boolean a2 = ijVar.m19823a();
        if ((a || a2) && (!a || !a2 || !this.f54269a.equals(ijVar.f54269a))) {
            return false;
        }
        boolean b = m19819b();
        boolean b2 = ijVar.m19819b();
        if ((b || b2) && (!b || !b2 || !this.f54268a.m20139a(ijVar.f54268a))) {
            return false;
        }
        boolean c = m19817c();
        boolean c2 = ijVar.m19817c();
        if ((c || c2) && (!c || !c2 || !this.f54271b.equals(ijVar.f54271b))) {
            return false;
        }
        boolean d = m19815d();
        boolean d2 = ijVar.m19815d();
        if ((d || d2) && (!d || !d2 || !this.f54272c.equals(ijVar.f54272c))) {
            return false;
        }
        boolean e = m19813e();
        boolean e2 = ijVar.m19813e();
        if ((e || e2) && (!e || !e2 || !this.f54273d.equals(ijVar.f54273d))) {
            return false;
        }
        boolean f = m19811f();
        boolean f2 = ijVar.m19811f();
        if ((f || f2) && (!f || !f2 || !this.f54274e.equals(ijVar.f54274e))) {
            return false;
        }
        boolean g = m19810g();
        boolean g2 = ijVar.m19810g();
        if ((g || g2) && (!g || !g2 || !this.f54275f.equals(ijVar.f54275f))) {
            return false;
        }
        boolean h = m19809h();
        boolean h2 = ijVar.m19809h();
        if (h || h2) {
            return h && h2 && this.f54270a.equals(ijVar.f54270a);
        }
        return true;
    }

    /* renamed from: b */
    public C17053ij m19818b(String str) {
        this.f54272c = str;
        return this;
    }

    @Override // com.xiaomi.push.AbstractC17060iq
    /* renamed from: b */
    public void mo19719b(AbstractC17015gz gzVar) {
        m19824a();
        gzVar.mo19685a(f54259g);
        if (this.f54269a != null && m19823a()) {
            gzVar.mo19688a(f54260h);
            gzVar.mo19684a(this.f54269a);
            gzVar.mo19679b();
        }
        if (this.f54268a != null && m19819b()) {
            gzVar.mo19688a(f54261i);
            this.f54268a.mo19719b(gzVar);
            gzVar.mo19679b();
        }
        if (this.f54271b != null) {
            gzVar.mo19688a(f54262j);
            gzVar.mo19684a(this.f54271b);
            gzVar.mo19679b();
        }
        if (this.f54272c != null) {
            gzVar.mo19688a(f54263k);
            gzVar.mo19684a(this.f54272c);
            gzVar.mo19679b();
        }
        if (this.f54273d != null) {
            gzVar.mo19688a(f54264l);
            gzVar.mo19684a(this.f54273d);
            gzVar.mo19679b();
        }
        if (this.f54274e != null && m19811f()) {
            gzVar.mo19688a(f54265m);
            gzVar.mo19684a(this.f54274e);
            gzVar.mo19679b();
        }
        if (this.f54275f != null && m19810g()) {
            gzVar.mo19688a(f54266n);
            gzVar.mo19684a(this.f54275f);
            gzVar.mo19679b();
        }
        if (this.f54270a != null && m19809h()) {
            gzVar.mo19688a(f54267o);
            gzVar.mo19687a(new C17009gw((byte) 11, this.f54270a.size()));
            for (String str : this.f54270a) {
                gzVar.mo19684a(str);
            }
            gzVar.mo19673e();
            gzVar.mo19679b();
        }
        gzVar.mo19677c();
        gzVar.mo19692a();
    }

    /* renamed from: b */
    public boolean m19819b() {
        return this.f54268a != null;
    }

    /* renamed from: c */
    public C17053ij m19816c(String str) {
        this.f54273d = str;
        return this;
    }

    /* renamed from: c */
    public boolean m19817c() {
        return this.f54271b != null;
    }

    /* renamed from: d */
    public C17053ij m19814d(String str) {
        this.f54274e = str;
        return this;
    }

    /* renamed from: d */
    public boolean m19815d() {
        return this.f54272c != null;
    }

    /* renamed from: e */
    public C17053ij m19812e(String str) {
        this.f54275f = str;
        return this;
    }

    /* renamed from: e */
    public boolean m19813e() {
        return this.f54273d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C17053ij)) {
            return m19821a((C17053ij) obj);
        }
        return false;
    }

    /* renamed from: f */
    public boolean m19811f() {
        return this.f54274e != null;
    }

    /* renamed from: g */
    public boolean m19810g() {
        return this.f54275f != null;
    }

    /* renamed from: h */
    public boolean m19809h() {
        return this.f54270a != null;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionSubscription(");
        if (m19823a()) {
            sb.append("debug:");
            String str = this.f54269a;
            if (str == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m19819b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            C17037hu huVar = this.f54268a;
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
        String str2 = this.f54271b;
        if (str2 == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f54272c;
        if (str3 == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("topic:");
        String str4 = this.f54273d;
        if (str4 == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str4);
        }
        if (m19811f()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f54274e;
            if (str5 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str5);
            }
        }
        if (m19810g()) {
            sb.append(", ");
            sb.append("category:");
            String str6 = this.f54275f;
            if (str6 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str6);
            }
        }
        if (m19809h()) {
            sb.append(", ");
            sb.append("aliases:");
            List<String> list = this.f54270a;
            if (list == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(list);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
