package com.xiaomi.push;

import com.amazonaws.services.p092s3.internal.Constants;
import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.xiaomi.push.hj */
/* loaded from: classes3.dex */
public class C17026hj implements AbstractC17060iq<C17026hj, Object>, Serializable, Cloneable {

    /* renamed from: h */
    private static final C17019hc f53620h = new C17019hc("ClientUploadDataItem");

    /* renamed from: i */
    private static final C17008gv f53621i = new C17008gv("", (byte) 11, 1);

    /* renamed from: j */
    private static final C17008gv f53622j = new C17008gv("", (byte) 11, 2);

    /* renamed from: k */
    private static final C17008gv f53623k = new C17008gv("", (byte) 11, 3);

    /* renamed from: l */
    private static final C17008gv f53624l = new C17008gv("", (byte) 10, 4);

    /* renamed from: m */
    private static final C17008gv f53625m = new C17008gv("", (byte) 10, 5);

    /* renamed from: n */
    private static final C17008gv f53626n = new C17008gv("", (byte) 2, 6);

    /* renamed from: o */
    private static final C17008gv f53627o = new C17008gv("", (byte) 11, 7);

    /* renamed from: p */
    private static final C17008gv f53628p = new C17008gv("", (byte) 11, 8);

    /* renamed from: q */
    private static final C17008gv f53629q = new C17008gv("", (byte) 11, 9);

    /* renamed from: r */
    private static final C17008gv f53630r = new C17008gv("", (byte) 13, 10);

    /* renamed from: s */
    private static final C17008gv f53631s = new C17008gv("", (byte) 11, 11);

    /* renamed from: a */
    public long f53632a;

    /* renamed from: a */
    public String f53633a;

    /* renamed from: a */
    private BitSet f53634a = new BitSet(3);

    /* renamed from: a */
    public Map<String, String> f53635a;

    /* renamed from: a */
    public boolean f53636a;

    /* renamed from: b */
    public long f53637b;

    /* renamed from: b */
    public String f53638b;

    /* renamed from: c */
    public String f53639c;

    /* renamed from: d */
    public String f53640d;

    /* renamed from: e */
    public String f53641e;

    /* renamed from: f */
    public String f53642f;

    /* renamed from: g */
    public String f53643g;

    /* renamed from: a */
    public int compareTo(C17026hj hjVar) {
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
        if (!getClass().equals(hjVar.getClass())) {
            return getClass().getName().compareTo(hjVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m20294a()).compareTo(Boolean.valueOf(hjVar.m20294a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m20294a() && (a11 = C17002gq.m20334a(this.f53633a, hjVar.f53633a)) != 0) {
            return a11;
        }
        int compareTo2 = Boolean.valueOf(m20284b()).compareTo(Boolean.valueOf(hjVar.m20284b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m20284b() && (a10 = C17002gq.m20334a(this.f53638b, hjVar.f53638b)) != 0) {
            return a10;
        }
        int compareTo3 = Boolean.valueOf(m20279c()).compareTo(Boolean.valueOf(hjVar.m20279c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m20279c() && (a9 = C17002gq.m20334a(this.f53639c, hjVar.f53639c)) != 0) {
            return a9;
        }
        int compareTo4 = Boolean.valueOf(m20275d()).compareTo(Boolean.valueOf(hjVar.m20275d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (m20275d() && (a8 = C17002gq.m20336a(this.f53632a, hjVar.f53632a)) != 0) {
            return a8;
        }
        int compareTo5 = Boolean.valueOf(m20272e()).compareTo(Boolean.valueOf(hjVar.m20272e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (m20272e() && (a7 = C17002gq.m20336a(this.f53637b, hjVar.f53637b)) != 0) {
            return a7;
        }
        int compareTo6 = Boolean.valueOf(m20270f()).compareTo(Boolean.valueOf(hjVar.m20270f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (m20270f() && (a6 = C17002gq.m20326a(this.f53636a, hjVar.f53636a)) != 0) {
            return a6;
        }
        int compareTo7 = Boolean.valueOf(m20268g()).compareTo(Boolean.valueOf(hjVar.m20268g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (m20268g() && (a5 = C17002gq.m20334a(this.f53640d, hjVar.f53640d)) != 0) {
            return a5;
        }
        int compareTo8 = Boolean.valueOf(m20266h()).compareTo(Boolean.valueOf(hjVar.m20266h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (m20266h() && (a4 = C17002gq.m20334a(this.f53641e, hjVar.f53641e)) != 0) {
            return a4;
        }
        int compareTo9 = Boolean.valueOf(m20265i()).compareTo(Boolean.valueOf(hjVar.m20265i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (m20265i() && (a3 = C17002gq.m20334a(this.f53642f, hjVar.f53642f)) != 0) {
            return a3;
        }
        int compareTo10 = Boolean.valueOf(m20264j()).compareTo(Boolean.valueOf(hjVar.m20264j()));
        if (compareTo10 != 0) {
            return compareTo10;
        }
        if (m20264j() && (a2 = C17002gq.m20329a(this.f53635a, hjVar.f53635a)) != 0) {
            return a2;
        }
        int compareTo11 = Boolean.valueOf(m20263k()).compareTo(Boolean.valueOf(hjVar.m20263k()));
        if (compareTo11 != 0) {
            return compareTo11;
        }
        if (!m20263k() || (a = C17002gq.m20334a(this.f53643g, hjVar.f53643g)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public long m20298a() {
        return this.f53637b;
    }

    /* renamed from: a */
    public C17026hj m20293a(long j) {
        this.f53632a = j;
        m20286a(true);
        return this;
    }

    /* renamed from: a */
    public C17026hj m20290a(String str) {
        this.f53633a = str;
        return this;
    }

    /* renamed from: a */
    public C17026hj m20288a(Map<String, String> map) {
        this.f53635a = map;
        return this;
    }

    /* renamed from: a */
    public C17026hj m20287a(boolean z) {
        this.f53636a = z;
        m20277c(true);
        return this;
    }

    /* renamed from: a */
    public String m20297a() {
        return this.f53633a;
    }

    /* renamed from: a */
    public Map<String, String> m20296a() {
        return this.f53635a;
    }

    /* renamed from: a */
    public void m20295a() {
    }

    @Override // com.xiaomi.push.AbstractC17060iq
    /* renamed from: a */
    public void mo19720a(AbstractC17015gz gzVar) {
        gzVar.mo19672f();
        while (true) {
            C17008gv h = gzVar.mo19670h();
            if (h.f53527b == 0) {
                gzVar.mo19671g();
                m20295a();
                return;
            }
            switch (h.f53528c) {
                case 1:
                    if (h.f53527b == 11) {
                        this.f53633a = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 2:
                    if (h.f53527b == 11) {
                        this.f53638b = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 3:
                    if (h.f53527b == 11) {
                        this.f53639c = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 4:
                    if (h.f53527b == 10) {
                        this.f53632a = gzVar.mo19661t();
                        m20286a(true);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 5:
                    if (h.f53527b == 10) {
                        this.f53637b = gzVar.mo19661t();
                        m20281b(true);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 6:
                    if (h.f53527b == 2) {
                        this.f53636a = gzVar.mo19665p();
                        m20277c(true);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 7:
                    if (h.f53527b == 11) {
                        this.f53640d = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 8:
                    if (h.f53527b == 11) {
                        this.f53641e = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 9:
                    if (h.f53527b == 11) {
                        this.f53642f = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 10:
                    if (h.f53527b == 13) {
                        C17014gy j = gzVar.mo19634j();
                        this.f53635a = new HashMap(j.f53538c * 2);
                        for (int i = 0; i < j.f53538c; i++) {
                            this.f53635a.put(gzVar.mo19631v(), gzVar.mo19631v());
                        }
                        gzVar.mo19668k();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 11:
                    if (h.f53527b == 11) {
                        this.f53643g = gzVar.mo19631v();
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
    public void m20289a(String str, String str2) {
        if (this.f53635a == null) {
            this.f53635a = new HashMap();
        }
        this.f53635a.put(str, str2);
    }

    /* renamed from: a */
    public void m20286a(boolean z) {
        this.f53634a.set(0, z);
    }

    /* renamed from: a */
    public boolean m20294a() {
        return this.f53633a != null;
    }

    /* renamed from: a */
    public boolean m20291a(C17026hj hjVar) {
        if (hjVar == null) {
            return false;
        }
        boolean a = m20294a();
        boolean a2 = hjVar.m20294a();
        if ((a || a2) && (!a || !a2 || !this.f53633a.equals(hjVar.f53633a))) {
            return false;
        }
        boolean b = m20284b();
        boolean b2 = hjVar.m20284b();
        if ((b || b2) && (!b || !b2 || !this.f53638b.equals(hjVar.f53638b))) {
            return false;
        }
        boolean c = m20279c();
        boolean c2 = hjVar.m20279c();
        if ((c || c2) && (!c || !c2 || !this.f53639c.equals(hjVar.f53639c))) {
            return false;
        }
        boolean d = m20275d();
        boolean d2 = hjVar.m20275d();
        if ((d || d2) && (!d || !d2 || this.f53632a != hjVar.f53632a)) {
            return false;
        }
        boolean e = m20272e();
        boolean e2 = hjVar.m20272e();
        if ((e || e2) && (!e || !e2 || this.f53637b != hjVar.f53637b)) {
            return false;
        }
        boolean f = m20270f();
        boolean f2 = hjVar.m20270f();
        if ((f || f2) && (!f || !f2 || this.f53636a != hjVar.f53636a)) {
            return false;
        }
        boolean g = m20268g();
        boolean g2 = hjVar.m20268g();
        if ((g || g2) && (!g || !g2 || !this.f53640d.equals(hjVar.f53640d))) {
            return false;
        }
        boolean h = m20266h();
        boolean h2 = hjVar.m20266h();
        if ((h || h2) && (!h || !h2 || !this.f53641e.equals(hjVar.f53641e))) {
            return false;
        }
        boolean i = m20265i();
        boolean i2 = hjVar.m20265i();
        if ((i || i2) && (!i || !i2 || !this.f53642f.equals(hjVar.f53642f))) {
            return false;
        }
        boolean j = m20264j();
        boolean j2 = hjVar.m20264j();
        if ((j || j2) && (!j || !j2 || !this.f53635a.equals(hjVar.f53635a))) {
            return false;
        }
        boolean k = m20263k();
        boolean k2 = hjVar.m20263k();
        if (k || k2) {
            return k && k2 && this.f53643g.equals(hjVar.f53643g);
        }
        return true;
    }

    /* renamed from: b */
    public C17026hj m20283b(long j) {
        this.f53637b = j;
        m20281b(true);
        return this;
    }

    /* renamed from: b */
    public C17026hj m20282b(String str) {
        this.f53638b = str;
        return this;
    }

    /* renamed from: b */
    public String m20285b() {
        return this.f53639c;
    }

    @Override // com.xiaomi.push.AbstractC17060iq
    /* renamed from: b */
    public void mo19719b(AbstractC17015gz gzVar) {
        m20295a();
        gzVar.mo19685a(f53620h);
        if (this.f53633a != null && m20294a()) {
            gzVar.mo19688a(f53621i);
            gzVar.mo19684a(this.f53633a);
            gzVar.mo19679b();
        }
        if (this.f53638b != null && m20284b()) {
            gzVar.mo19688a(f53622j);
            gzVar.mo19684a(this.f53638b);
            gzVar.mo19679b();
        }
        if (this.f53639c != null && m20279c()) {
            gzVar.mo19688a(f53623k);
            gzVar.mo19684a(this.f53639c);
            gzVar.mo19679b();
        }
        if (m20275d()) {
            gzVar.mo19688a(f53624l);
            gzVar.mo19689a(this.f53632a);
            gzVar.mo19679b();
        }
        if (m20272e()) {
            gzVar.mo19688a(f53625m);
            gzVar.mo19689a(this.f53637b);
            gzVar.mo19679b();
        }
        if (m20270f()) {
            gzVar.mo19688a(f53626n);
            gzVar.mo19681a(this.f53636a);
            gzVar.mo19679b();
        }
        if (this.f53640d != null && m20268g()) {
            gzVar.mo19688a(f53627o);
            gzVar.mo19684a(this.f53640d);
            gzVar.mo19679b();
        }
        if (this.f53641e != null && m20266h()) {
            gzVar.mo19688a(f53628p);
            gzVar.mo19684a(this.f53641e);
            gzVar.mo19679b();
        }
        if (this.f53642f != null && m20265i()) {
            gzVar.mo19688a(f53629q);
            gzVar.mo19684a(this.f53642f);
            gzVar.mo19679b();
        }
        if (this.f53635a != null && m20264j()) {
            gzVar.mo19688a(f53630r);
            gzVar.mo19686a(new C17014gy((byte) 11, (byte) 11, this.f53635a.size()));
            for (Map.Entry<String, String> entry : this.f53635a.entrySet()) {
                gzVar.mo19684a(entry.getKey());
                gzVar.mo19684a(entry.getValue());
            }
            gzVar.mo19675d();
            gzVar.mo19679b();
        }
        if (this.f53643g != null && m20263k()) {
            gzVar.mo19688a(f53631s);
            gzVar.mo19684a(this.f53643g);
            gzVar.mo19679b();
        }
        gzVar.mo19677c();
        gzVar.mo19692a();
    }

    /* renamed from: b */
    public void m20281b(boolean z) {
        this.f53634a.set(1, z);
    }

    /* renamed from: b */
    public boolean m20284b() {
        return this.f53638b != null;
    }

    /* renamed from: c */
    public C17026hj m20278c(String str) {
        this.f53639c = str;
        return this;
    }

    /* renamed from: c */
    public String m20280c() {
        return this.f53641e;
    }

    /* renamed from: c */
    public void m20277c(boolean z) {
        this.f53634a.set(2, z);
    }

    /* renamed from: c */
    public boolean m20279c() {
        return this.f53639c != null;
    }

    /* renamed from: d */
    public C17026hj m20274d(String str) {
        this.f53640d = str;
        return this;
    }

    /* renamed from: d */
    public String m20276d() {
        return this.f53642f;
    }

    /* renamed from: d */
    public boolean m20275d() {
        return this.f53634a.get(0);
    }

    /* renamed from: e */
    public C17026hj m20271e(String str) {
        this.f53641e = str;
        return this;
    }

    /* renamed from: e */
    public String m20273e() {
        return this.f53643g;
    }

    /* renamed from: e */
    public boolean m20272e() {
        return this.f53634a.get(1);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C17026hj)) {
            return m20291a((C17026hj) obj);
        }
        return false;
    }

    /* renamed from: f */
    public C17026hj m20269f(String str) {
        this.f53642f = str;
        return this;
    }

    /* renamed from: f */
    public boolean m20270f() {
        return this.f53634a.get(2);
    }

    /* renamed from: g */
    public C17026hj m20267g(String str) {
        this.f53643g = str;
        return this;
    }

    /* renamed from: g */
    public boolean m20268g() {
        return this.f53640d != null;
    }

    /* renamed from: h */
    public boolean m20266h() {
        return this.f53641e != null;
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: i */
    public boolean m20265i() {
        return this.f53642f != null;
    }

    /* renamed from: j */
    public boolean m20264j() {
        return this.f53635a != null;
    }

    /* renamed from: k */
    public boolean m20263k() {
        return this.f53643g != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("ClientUploadDataItem(");
        if (m20294a()) {
            sb.append("channel:");
            String str = this.f53633a;
            if (str == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m20284b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("data:");
            String str2 = this.f53638b;
            if (str2 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str2);
            }
            z = false;
        }
        if (m20279c()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("name:");
            String str3 = this.f53639c;
            if (str3 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str3);
            }
            z = false;
        }
        if (m20275d()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("counter:");
            sb.append(this.f53632a);
            z = false;
        }
        if (m20272e()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("timestamp:");
            sb.append(this.f53637b);
            z = false;
        }
        if (m20270f()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("fromSdk:");
            sb.append(this.f53636a);
            z = false;
        }
        if (m20268g()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("category:");
            String str4 = this.f53640d;
            if (str4 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str4);
            }
            z = false;
        }
        if (m20266h()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("sourcePackage:");
            String str5 = this.f53641e;
            if (str5 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str5);
            }
            z = false;
        }
        if (m20265i()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("id:");
            String str6 = this.f53642f;
            if (str6 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str6);
            }
            z = false;
        }
        if (m20264j()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("extra:");
            Map<String, String> map = this.f53635a;
            if (map == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(map);
            }
            z = false;
        }
        if (m20263k()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("pkgName:");
            String str7 = this.f53643g;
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
