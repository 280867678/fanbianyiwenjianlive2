package com.xiaomi.push;

import com.amazonaws.services.p092s3.internal.Constants;
import java.io.Serializable;
import java.util.BitSet;

/* renamed from: com.xiaomi.push.hq */
/* loaded from: classes3.dex */
public class C17033hq implements AbstractC17060iq<C17033hq, Object>, Serializable, Cloneable {

    /* renamed from: d */
    private static final C17019hc f53843d = new C17019hc("OnlineConfigItem");

    /* renamed from: e */
    private static final C17008gv f53844e = new C17008gv("", (byte) 8, 1);

    /* renamed from: f */
    private static final C17008gv f53845f = new C17008gv("", (byte) 8, 2);

    /* renamed from: g */
    private static final C17008gv f53846g = new C17008gv("", (byte) 2, 3);

    /* renamed from: h */
    private static final C17008gv f53847h = new C17008gv("", (byte) 8, 4);

    /* renamed from: i */
    private static final C17008gv f53848i = new C17008gv("", (byte) 10, 5);

    /* renamed from: j */
    private static final C17008gv f53849j = new C17008gv("", (byte) 11, 6);

    /* renamed from: k */
    private static final C17008gv f53850k = new C17008gv("", (byte) 2, 7);

    /* renamed from: a */
    public int f53851a;

    /* renamed from: a */
    public long f53852a;

    /* renamed from: a */
    public String f53853a;

    /* renamed from: a */
    private BitSet f53854a = new BitSet(6);

    /* renamed from: a */
    public boolean f53855a;

    /* renamed from: b */
    public int f53856b;

    /* renamed from: b */
    public boolean f53857b;

    /* renamed from: c */
    public int f53858c;

    /* renamed from: a */
    public int m20238a() {
        return this.f53851a;
    }

    /* renamed from: a */
    public int compareTo(C17033hq hqVar) {
        int a;
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        if (!getClass().equals(hqVar.getClass())) {
            return getClass().getName().compareTo(hqVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m20234a()).compareTo(Boolean.valueOf(hqVar.m20234a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m20234a() && (a7 = C17002gq.m20337a(this.f53851a, hqVar.f53851a)) != 0) {
            return a7;
        }
        int compareTo2 = Boolean.valueOf(m20229b()).compareTo(Boolean.valueOf(hqVar.m20229b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m20229b() && (a6 = C17002gq.m20337a(this.f53856b, hqVar.f53856b)) != 0) {
            return a6;
        }
        int compareTo3 = Boolean.valueOf(m20226c()).compareTo(Boolean.valueOf(hqVar.m20226c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m20226c() && (a5 = C17002gq.m20326a(this.f53855a, hqVar.f53855a)) != 0) {
            return a5;
        }
        int compareTo4 = Boolean.valueOf(m20224d()).compareTo(Boolean.valueOf(hqVar.m20224d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (m20224d() && (a4 = C17002gq.m20337a(this.f53858c, hqVar.f53858c)) != 0) {
            return a4;
        }
        int compareTo5 = Boolean.valueOf(m20222e()).compareTo(Boolean.valueOf(hqVar.m20222e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (m20222e() && (a3 = C17002gq.m20336a(this.f53852a, hqVar.f53852a)) != 0) {
            return a3;
        }
        int compareTo6 = Boolean.valueOf(m20220f()).compareTo(Boolean.valueOf(hqVar.m20220f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (m20220f() && (a2 = C17002gq.m20334a(this.f53853a, hqVar.f53853a)) != 0) {
            return a2;
        }
        int compareTo7 = Boolean.valueOf(m20217h()).compareTo(Boolean.valueOf(hqVar.m20217h()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (!m20217h() || (a = C17002gq.m20326a(this.f53857b, hqVar.f53857b)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public long m20237a() {
        return this.f53852a;
    }

    /* renamed from: a */
    public String m20236a() {
        return this.f53853a;
    }

    /* renamed from: a */
    public void m20235a() {
    }

    @Override // com.xiaomi.push.AbstractC17060iq
    /* renamed from: a */
    public void mo19720a(AbstractC17015gz gzVar) {
        gzVar.mo19672f();
        while (true) {
            C17008gv h = gzVar.mo19670h();
            if (h.f53527b == 0) {
                gzVar.mo19671g();
                m20235a();
                return;
            }
            switch (h.f53528c) {
                case 1:
                    if (h.f53527b == 8) {
                        this.f53851a = gzVar.mo19662s();
                        m20231a(true);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 2:
                    if (h.f53527b == 8) {
                        this.f53856b = gzVar.mo19662s();
                        m20228b(true);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 3:
                    if (h.f53527b == 2) {
                        this.f53855a = gzVar.mo19665p();
                        m20225c(true);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 4:
                    if (h.f53527b == 8) {
                        this.f53858c = gzVar.mo19662s();
                        m20223d(true);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 5:
                    if (h.f53527b == 10) {
                        this.f53852a = gzVar.mo19661t();
                        m20221e(true);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 6:
                    if (h.f53527b == 11) {
                        this.f53853a = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 7:
                    if (h.f53527b == 2) {
                        this.f53857b = gzVar.mo19665p();
                        m20219f(true);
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
    public void m20231a(boolean z) {
        this.f53854a.set(0, z);
    }

    /* renamed from: a */
    public boolean m20234a() {
        return this.f53854a.get(0);
    }

    /* renamed from: a */
    public boolean m20232a(C17033hq hqVar) {
        if (hqVar == null) {
            return false;
        }
        boolean a = m20234a();
        boolean a2 = hqVar.m20234a();
        if ((a || a2) && (!a || !a2 || this.f53851a != hqVar.f53851a)) {
            return false;
        }
        boolean b = m20229b();
        boolean b2 = hqVar.m20229b();
        if ((b || b2) && (!b || !b2 || this.f53856b != hqVar.f53856b)) {
            return false;
        }
        boolean c = m20226c();
        boolean c2 = hqVar.m20226c();
        if ((c || c2) && (!c || !c2 || this.f53855a != hqVar.f53855a)) {
            return false;
        }
        boolean d = m20224d();
        boolean d2 = hqVar.m20224d();
        if ((d || d2) && (!d || !d2 || this.f53858c != hqVar.f53858c)) {
            return false;
        }
        boolean e = m20222e();
        boolean e2 = hqVar.m20222e();
        if ((e || e2) && (!e || !e2 || this.f53852a != hqVar.f53852a)) {
            return false;
        }
        boolean f = m20220f();
        boolean f2 = hqVar.m20220f();
        if ((f || f2) && (!f || !f2 || !this.f53853a.equals(hqVar.f53853a))) {
            return false;
        }
        boolean h = m20217h();
        boolean h2 = hqVar.m20217h();
        if (h || h2) {
            return h && h2 && this.f53857b == hqVar.f53857b;
        }
        return true;
    }

    /* renamed from: b */
    public int m20230b() {
        return this.f53856b;
    }

    @Override // com.xiaomi.push.AbstractC17060iq
    /* renamed from: b */
    public void mo19719b(AbstractC17015gz gzVar) {
        m20235a();
        gzVar.mo19685a(f53843d);
        if (m20234a()) {
            gzVar.mo19688a(f53844e);
            gzVar.mo19690a(this.f53851a);
            gzVar.mo19679b();
        }
        if (m20229b()) {
            gzVar.mo19688a(f53845f);
            gzVar.mo19690a(this.f53856b);
            gzVar.mo19679b();
        }
        if (m20226c()) {
            gzVar.mo19688a(f53846g);
            gzVar.mo19681a(this.f53855a);
            gzVar.mo19679b();
        }
        if (m20224d()) {
            gzVar.mo19688a(f53847h);
            gzVar.mo19690a(this.f53858c);
            gzVar.mo19679b();
        }
        if (m20222e()) {
            gzVar.mo19688a(f53848i);
            gzVar.mo19689a(this.f53852a);
            gzVar.mo19679b();
        }
        if (this.f53853a != null && m20220f()) {
            gzVar.mo19688a(f53849j);
            gzVar.mo19684a(this.f53853a);
            gzVar.mo19679b();
        }
        if (m20217h()) {
            gzVar.mo19688a(f53850k);
            gzVar.mo19681a(this.f53857b);
            gzVar.mo19679b();
        }
        gzVar.mo19677c();
        gzVar.mo19692a();
    }

    /* renamed from: b */
    public void m20228b(boolean z) {
        this.f53854a.set(1, z);
    }

    /* renamed from: b */
    public boolean m20229b() {
        return this.f53854a.get(1);
    }

    /* renamed from: c */
    public int m20227c() {
        return this.f53858c;
    }

    /* renamed from: c */
    public void m20225c(boolean z) {
        this.f53854a.set(2, z);
    }

    /* renamed from: c */
    public boolean m20226c() {
        return this.f53854a.get(2);
    }

    /* renamed from: d */
    public void m20223d(boolean z) {
        this.f53854a.set(3, z);
    }

    /* renamed from: d */
    public boolean m20224d() {
        return this.f53854a.get(3);
    }

    /* renamed from: e */
    public void m20221e(boolean z) {
        this.f53854a.set(4, z);
    }

    /* renamed from: e */
    public boolean m20222e() {
        return this.f53854a.get(4);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C17033hq)) {
            return m20232a((C17033hq) obj);
        }
        return false;
    }

    /* renamed from: f */
    public void m20219f(boolean z) {
        this.f53854a.set(5, z);
    }

    /* renamed from: f */
    public boolean m20220f() {
        return this.f53853a != null;
    }

    /* renamed from: g */
    public boolean m20218g() {
        return this.f53857b;
    }

    /* renamed from: h */
    public boolean m20217h() {
        return this.f53854a.get(5);
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("OnlineConfigItem(");
        if (m20234a()) {
            sb.append("key:");
            sb.append(this.f53851a);
            z = false;
        } else {
            z = true;
        }
        if (m20229b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("type:");
            sb.append(this.f53856b);
            z = false;
        }
        if (m20226c()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("clear:");
            sb.append(this.f53855a);
            z = false;
        }
        if (m20224d()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("intValue:");
            sb.append(this.f53858c);
            z = false;
        }
        if (m20222e()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("longValue:");
            sb.append(this.f53852a);
            z = false;
        }
        if (m20220f()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("stringValue:");
            String str = this.f53853a;
            if (str == null) {
                str = Constants.f8361n;
            }
            sb.append(str);
            z = false;
        }
        if (m20217h()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("boolValue:");
            sb.append(this.f53857b);
        }
        sb.append(")");
        return sb.toString();
    }
}
