package com.xiaomi.push;

import com.amazonaws.services.p092s3.internal.Constants;
import com.umeng.commonsdk.proguard.C16075n;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.xiaomi.push.in */
/* loaded from: classes3.dex */
public class C17057in implements AbstractC17060iq<C17057in, Object>, Serializable, Cloneable {

    /* renamed from: g */
    private static final C17019hc f54342g = new C17019hc("XmPushActionUnSubscription");

    /* renamed from: h */
    private static final C17008gv f54343h = new C17008gv("", (byte) 11, 1);

    /* renamed from: i */
    private static final C17008gv f54344i = new C17008gv("", (byte) 12, 2);

    /* renamed from: j */
    private static final C17008gv f54345j = new C17008gv("", (byte) 11, 3);

    /* renamed from: k */
    private static final C17008gv f54346k = new C17008gv("", (byte) 11, 4);

    /* renamed from: l */
    private static final C17008gv f54347l = new C17008gv("", (byte) 11, 5);

    /* renamed from: m */
    private static final C17008gv f54348m = new C17008gv("", (byte) 11, 6);

    /* renamed from: n */
    private static final C17008gv f54349n = new C17008gv("", (byte) 11, 7);

    /* renamed from: o */
    private static final C17008gv f54350o = new C17008gv("", C16075n.f50006m, 8);

    /* renamed from: a */
    public C17037hu f54351a;

    /* renamed from: a */
    public String f54352a;

    /* renamed from: a */
    public List<String> f54353a;

    /* renamed from: b */
    public String f54354b;

    /* renamed from: c */
    public String f54355c;

    /* renamed from: d */
    public String f54356d;

    /* renamed from: e */
    public String f54357e;

    /* renamed from: f */
    public String f54358f;

    /* renamed from: a */
    public int compareTo(C17057in inVar) {
        int a;
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        int a8;
        if (!getClass().equals(inVar.getClass())) {
            return getClass().getName().compareTo(inVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m19753a()).compareTo(Boolean.valueOf(inVar.m19753a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m19753a() && (a8 = C17002gq.m20334a(this.f54352a, inVar.f54352a)) != 0) {
            return a8;
        }
        int compareTo2 = Boolean.valueOf(m19749b()).compareTo(Boolean.valueOf(inVar.m19749b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m19749b() && (a7 = C17002gq.m20335a(this.f54351a, inVar.f54351a)) != 0) {
            return a7;
        }
        int compareTo3 = Boolean.valueOf(m19747c()).compareTo(Boolean.valueOf(inVar.m19747c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m19747c() && (a6 = C17002gq.m20334a(this.f54354b, inVar.f54354b)) != 0) {
            return a6;
        }
        int compareTo4 = Boolean.valueOf(m19745d()).compareTo(Boolean.valueOf(inVar.m19745d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (m19745d() && (a5 = C17002gq.m20334a(this.f54355c, inVar.f54355c)) != 0) {
            return a5;
        }
        int compareTo5 = Boolean.valueOf(m19743e()).compareTo(Boolean.valueOf(inVar.m19743e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (m19743e() && (a4 = C17002gq.m20334a(this.f54356d, inVar.f54356d)) != 0) {
            return a4;
        }
        int compareTo6 = Boolean.valueOf(m19741f()).compareTo(Boolean.valueOf(inVar.m19741f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (m19741f() && (a3 = C17002gq.m20334a(this.f54357e, inVar.f54357e)) != 0) {
            return a3;
        }
        int compareTo7 = Boolean.valueOf(m19740g()).compareTo(Boolean.valueOf(inVar.m19740g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (m19740g() && (a2 = C17002gq.m20334a(this.f54358f, inVar.f54358f)) != 0) {
            return a2;
        }
        int compareTo8 = Boolean.valueOf(m19739h()).compareTo(Boolean.valueOf(inVar.m19739h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (!m19739h() || (a = C17002gq.m20330a(this.f54353a, inVar.f54353a)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public C17057in m19750a(String str) {
        this.f54354b = str;
        return this;
    }

    /* renamed from: a */
    public void m19754a() {
        if (this.f54354b == null) {
            throw new C17074jc("Required field 'id' was not present! Struct: " + toString());
        } else if (this.f54355c == null) {
            throw new C17074jc("Required field 'appId' was not present! Struct: " + toString());
        } else if (this.f54356d == null) {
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
                m19754a();
                return;
            }
            switch (h.f53528c) {
                case 1:
                    if (h.f53527b == 11) {
                        this.f54352a = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 2:
                    if (h.f53527b == 12) {
                        this.f54351a = new C17037hu();
                        this.f54351a.mo19720a(gzVar);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 3:
                    if (h.f53527b == 11) {
                        this.f54354b = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 4:
                    if (h.f53527b == 11) {
                        this.f54355c = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 5:
                    if (h.f53527b == 11) {
                        this.f54356d = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 6:
                    if (h.f53527b == 11) {
                        this.f54357e = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 7:
                    if (h.f53527b == 11) {
                        this.f54358f = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 8:
                    if (h.f53527b == 15) {
                        C17009gw l = gzVar.mo19633l();
                        this.f54353a = new ArrayList(l.f53530b);
                        for (int i = 0; i < l.f53530b; i++) {
                            this.f54353a.add(gzVar.mo19631v());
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
    public boolean m19753a() {
        return this.f54352a != null;
    }

    /* renamed from: a */
    public boolean m19751a(C17057in inVar) {
        if (inVar == null) {
            return false;
        }
        boolean a = m19753a();
        boolean a2 = inVar.m19753a();
        if ((a || a2) && (!a || !a2 || !this.f54352a.equals(inVar.f54352a))) {
            return false;
        }
        boolean b = m19749b();
        boolean b2 = inVar.m19749b();
        if ((b || b2) && (!b || !b2 || !this.f54351a.m20139a(inVar.f54351a))) {
            return false;
        }
        boolean c = m19747c();
        boolean c2 = inVar.m19747c();
        if ((c || c2) && (!c || !c2 || !this.f54354b.equals(inVar.f54354b))) {
            return false;
        }
        boolean d = m19745d();
        boolean d2 = inVar.m19745d();
        if ((d || d2) && (!d || !d2 || !this.f54355c.equals(inVar.f54355c))) {
            return false;
        }
        boolean e = m19743e();
        boolean e2 = inVar.m19743e();
        if ((e || e2) && (!e || !e2 || !this.f54356d.equals(inVar.f54356d))) {
            return false;
        }
        boolean f = m19741f();
        boolean f2 = inVar.m19741f();
        if ((f || f2) && (!f || !f2 || !this.f54357e.equals(inVar.f54357e))) {
            return false;
        }
        boolean g = m19740g();
        boolean g2 = inVar.m19740g();
        if ((g || g2) && (!g || !g2 || !this.f54358f.equals(inVar.f54358f))) {
            return false;
        }
        boolean h = m19739h();
        boolean h2 = inVar.m19739h();
        if (h || h2) {
            return h && h2 && this.f54353a.equals(inVar.f54353a);
        }
        return true;
    }

    /* renamed from: b */
    public C17057in m19748b(String str) {
        this.f54355c = str;
        return this;
    }

    @Override // com.xiaomi.push.AbstractC17060iq
    /* renamed from: b */
    public void mo19719b(AbstractC17015gz gzVar) {
        m19754a();
        gzVar.mo19685a(f54342g);
        if (this.f54352a != null && m19753a()) {
            gzVar.mo19688a(f54343h);
            gzVar.mo19684a(this.f54352a);
            gzVar.mo19679b();
        }
        if (this.f54351a != null && m19749b()) {
            gzVar.mo19688a(f54344i);
            this.f54351a.mo19719b(gzVar);
            gzVar.mo19679b();
        }
        if (this.f54354b != null) {
            gzVar.mo19688a(f54345j);
            gzVar.mo19684a(this.f54354b);
            gzVar.mo19679b();
        }
        if (this.f54355c != null) {
            gzVar.mo19688a(f54346k);
            gzVar.mo19684a(this.f54355c);
            gzVar.mo19679b();
        }
        if (this.f54356d != null) {
            gzVar.mo19688a(f54347l);
            gzVar.mo19684a(this.f54356d);
            gzVar.mo19679b();
        }
        if (this.f54357e != null && m19741f()) {
            gzVar.mo19688a(f54348m);
            gzVar.mo19684a(this.f54357e);
            gzVar.mo19679b();
        }
        if (this.f54358f != null && m19740g()) {
            gzVar.mo19688a(f54349n);
            gzVar.mo19684a(this.f54358f);
            gzVar.mo19679b();
        }
        if (this.f54353a != null && m19739h()) {
            gzVar.mo19688a(f54350o);
            gzVar.mo19687a(new C17009gw((byte) 11, this.f54353a.size()));
            for (String str : this.f54353a) {
                gzVar.mo19684a(str);
            }
            gzVar.mo19673e();
            gzVar.mo19679b();
        }
        gzVar.mo19677c();
        gzVar.mo19692a();
    }

    /* renamed from: b */
    public boolean m19749b() {
        return this.f54351a != null;
    }

    /* renamed from: c */
    public C17057in m19746c(String str) {
        this.f54356d = str;
        return this;
    }

    /* renamed from: c */
    public boolean m19747c() {
        return this.f54354b != null;
    }

    /* renamed from: d */
    public C17057in m19744d(String str) {
        this.f54357e = str;
        return this;
    }

    /* renamed from: d */
    public boolean m19745d() {
        return this.f54355c != null;
    }

    /* renamed from: e */
    public C17057in m19742e(String str) {
        this.f54358f = str;
        return this;
    }

    /* renamed from: e */
    public boolean m19743e() {
        return this.f54356d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C17057in)) {
            return m19751a((C17057in) obj);
        }
        return false;
    }

    /* renamed from: f */
    public boolean m19741f() {
        return this.f54357e != null;
    }

    /* renamed from: g */
    public boolean m19740g() {
        return this.f54358f != null;
    }

    /* renamed from: h */
    public boolean m19739h() {
        return this.f54353a != null;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionUnSubscription(");
        if (m19753a()) {
            sb.append("debug:");
            String str = this.f54352a;
            if (str == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m19749b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            C17037hu huVar = this.f54351a;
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
        String str2 = this.f54354b;
        if (str2 == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f54355c;
        if (str3 == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("topic:");
        String str4 = this.f54356d;
        if (str4 == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str4);
        }
        if (m19741f()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f54357e;
            if (str5 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str5);
            }
        }
        if (m19740g()) {
            sb.append(", ");
            sb.append("category:");
            String str6 = this.f54358f;
            if (str6 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str6);
            }
        }
        if (m19739h()) {
            sb.append(", ");
            sb.append("aliases:");
            List<String> list = this.f54353a;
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
