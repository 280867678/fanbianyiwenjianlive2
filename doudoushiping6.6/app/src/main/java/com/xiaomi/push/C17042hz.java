package com.xiaomi.push;

import com.amazonaws.services.p092s3.internal.Constants;
import com.umeng.commonsdk.proguard.C16075n;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

/* renamed from: com.xiaomi.push.hz */
/* loaded from: classes3.dex */
public class C17042hz implements AbstractC17060iq<C17042hz, Object>, Serializable, Cloneable {

    /* renamed from: f */
    private static final C17019hc f54017f = new C17019hc("XmPushActionCommand");

    /* renamed from: g */
    private static final C17008gv f54018g = new C17008gv("", (byte) 12, 2);

    /* renamed from: h */
    private static final C17008gv f54019h = new C17008gv("", (byte) 11, 3);

    /* renamed from: i */
    private static final C17008gv f54020i = new C17008gv("", (byte) 11, 4);

    /* renamed from: j */
    private static final C17008gv f54021j = new C17008gv("", (byte) 11, 5);

    /* renamed from: k */
    private static final C17008gv f54022k = new C17008gv("", C16075n.f50006m, 6);

    /* renamed from: l */
    private static final C17008gv f54023l = new C17008gv("", (byte) 11, 7);

    /* renamed from: m */
    private static final C17008gv f54024m = new C17008gv("", (byte) 11, 9);

    /* renamed from: n */
    private static final C17008gv f54025n = new C17008gv("", (byte) 2, 10);

    /* renamed from: o */
    private static final C17008gv f54026o = new C17008gv("", (byte) 2, 11);

    /* renamed from: p */
    private static final C17008gv f54027p = new C17008gv("", (byte) 10, 12);

    /* renamed from: a */
    public long f54028a;

    /* renamed from: a */
    public C17037hu f54029a;

    /* renamed from: a */
    public String f54030a;

    /* renamed from: a */
    public List<String> f54032a;

    /* renamed from: b */
    public String f54034b;

    /* renamed from: c */
    public String f54036c;

    /* renamed from: d */
    public String f54037d;

    /* renamed from: e */
    public String f54038e;

    /* renamed from: a */
    private BitSet f54031a = new BitSet(3);

    /* renamed from: a */
    public boolean f54033a = false;

    /* renamed from: b */
    public boolean f54035b = true;

    /* renamed from: a */
    public int compareTo(C17042hz hzVar) {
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
        if (!getClass().equals(hzVar.getClass())) {
            return getClass().getName().compareTo(hzVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m20057a()).compareTo(Boolean.valueOf(hzVar.m20057a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m20057a() && (a10 = C17002gq.m20335a(this.f54029a, hzVar.f54029a)) != 0) {
            return a10;
        }
        int compareTo2 = Boolean.valueOf(m20050b()).compareTo(Boolean.valueOf(hzVar.m20050b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m20050b() && (a9 = C17002gq.m20334a(this.f54030a, hzVar.f54030a)) != 0) {
            return a9;
        }
        int compareTo3 = Boolean.valueOf(m20047c()).compareTo(Boolean.valueOf(hzVar.m20047c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m20047c() && (a8 = C17002gq.m20334a(this.f54034b, hzVar.f54034b)) != 0) {
            return a8;
        }
        int compareTo4 = Boolean.valueOf(m20044d()).compareTo(Boolean.valueOf(hzVar.m20044d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (m20044d() && (a7 = C17002gq.m20334a(this.f54036c, hzVar.f54036c)) != 0) {
            return a7;
        }
        int compareTo5 = Boolean.valueOf(m20042e()).compareTo(Boolean.valueOf(hzVar.m20042e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (m20042e() && (a6 = C17002gq.m20330a(this.f54032a, hzVar.f54032a)) != 0) {
            return a6;
        }
        int compareTo6 = Boolean.valueOf(m20040f()).compareTo(Boolean.valueOf(hzVar.m20040f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (m20040f() && (a5 = C17002gq.m20334a(this.f54037d, hzVar.f54037d)) != 0) {
            return a5;
        }
        int compareTo7 = Boolean.valueOf(m20039g()).compareTo(Boolean.valueOf(hzVar.m20039g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (m20039g() && (a4 = C17002gq.m20334a(this.f54038e, hzVar.f54038e)) != 0) {
            return a4;
        }
        int compareTo8 = Boolean.valueOf(m20038h()).compareTo(Boolean.valueOf(hzVar.m20038h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (m20038h() && (a3 = C17002gq.m20326a(this.f54033a, hzVar.f54033a)) != 0) {
            return a3;
        }
        int compareTo9 = Boolean.valueOf(m20037i()).compareTo(Boolean.valueOf(hzVar.m20037i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (m20037i() && (a2 = C17002gq.m20326a(this.f54035b, hzVar.f54035b)) != 0) {
            return a2;
        }
        int compareTo10 = Boolean.valueOf(m20036j()).compareTo(Boolean.valueOf(hzVar.m20036j()));
        if (compareTo10 != 0) {
            return compareTo10;
        }
        if (!m20036j() || (a = C17002gq.m20336a(this.f54028a, hzVar.f54028a)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public C17042hz m20054a(String str) {
        this.f54030a = str;
        return this;
    }

    /* renamed from: a */
    public C17042hz m20052a(List<String> list) {
        this.f54032a = list;
        return this;
    }

    /* renamed from: a */
    public String m20059a() {
        return this.f54036c;
    }

    /* renamed from: a */
    public void m20058a() {
        if (this.f54030a == null) {
            throw new C17074jc("Required field 'id' was not present! Struct: " + toString());
        } else if (this.f54034b == null) {
            throw new C17074jc("Required field 'appId' was not present! Struct: " + toString());
        } else if (this.f54036c == null) {
            throw new C17074jc("Required field 'cmdName' was not present! Struct: " + toString());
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
                m20058a();
                return;
            }
            switch (h.f53528c) {
                case 2:
                    if (h.f53527b == 12) {
                        this.f54029a = new C17037hu();
                        this.f54029a.mo19720a(gzVar);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 3:
                    if (h.f53527b == 11) {
                        this.f54030a = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 4:
                    if (h.f53527b == 11) {
                        this.f54034b = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 5:
                    if (h.f53527b == 11) {
                        this.f54036c = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 6:
                    if (h.f53527b == 15) {
                        C17009gw l = gzVar.mo19633l();
                        this.f54032a = new ArrayList(l.f53530b);
                        for (int i = 0; i < l.f53530b; i++) {
                            this.f54032a.add(gzVar.mo19631v());
                        }
                        gzVar.mo19667m();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 7:
                    if (h.f53527b == 11) {
                        this.f54037d = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 9:
                    if (h.f53527b == 11) {
                        this.f54038e = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 10:
                    if (h.f53527b == 2) {
                        this.f54033a = gzVar.mo19665p();
                        m20051a(true);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 11:
                    if (h.f53527b == 2) {
                        this.f54035b = gzVar.mo19665p();
                        m20048b(true);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 12:
                    if (h.f53527b == 10) {
                        this.f54028a = gzVar.mo19661t();
                        m20045c(true);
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
    public void m20053a(String str) {
        if (this.f54032a == null) {
            this.f54032a = new ArrayList();
        }
        this.f54032a.add(str);
    }

    /* renamed from: a */
    public void m20051a(boolean z) {
        this.f54031a.set(0, z);
    }

    /* renamed from: a */
    public boolean m20057a() {
        return this.f54029a != null;
    }

    /* renamed from: a */
    public boolean m20055a(C17042hz hzVar) {
        if (hzVar == null) {
            return false;
        }
        boolean a = m20057a();
        boolean a2 = hzVar.m20057a();
        if ((a || a2) && (!a || !a2 || !this.f54029a.m20139a(hzVar.f54029a))) {
            return false;
        }
        boolean b = m20050b();
        boolean b2 = hzVar.m20050b();
        if ((b || b2) && (!b || !b2 || !this.f54030a.equals(hzVar.f54030a))) {
            return false;
        }
        boolean c = m20047c();
        boolean c2 = hzVar.m20047c();
        if ((c || c2) && (!c || !c2 || !this.f54034b.equals(hzVar.f54034b))) {
            return false;
        }
        boolean d = m20044d();
        boolean d2 = hzVar.m20044d();
        if ((d || d2) && (!d || !d2 || !this.f54036c.equals(hzVar.f54036c))) {
            return false;
        }
        boolean e = m20042e();
        boolean e2 = hzVar.m20042e();
        if ((e || e2) && (!e || !e2 || !this.f54032a.equals(hzVar.f54032a))) {
            return false;
        }
        boolean f = m20040f();
        boolean f2 = hzVar.m20040f();
        if ((f || f2) && (!f || !f2 || !this.f54037d.equals(hzVar.f54037d))) {
            return false;
        }
        boolean g = m20039g();
        boolean g2 = hzVar.m20039g();
        if ((g || g2) && (!g || !g2 || !this.f54038e.equals(hzVar.f54038e))) {
            return false;
        }
        boolean h = m20038h();
        boolean h2 = hzVar.m20038h();
        if ((h || h2) && (!h || !h2 || this.f54033a != hzVar.f54033a)) {
            return false;
        }
        boolean i = m20037i();
        boolean i2 = hzVar.m20037i();
        if ((i || i2) && (!i || !i2 || this.f54035b != hzVar.f54035b)) {
            return false;
        }
        boolean j = m20036j();
        boolean j2 = hzVar.m20036j();
        if (j || j2) {
            return j && j2 && this.f54028a == hzVar.f54028a;
        }
        return true;
    }

    /* renamed from: b */
    public C17042hz m20049b(String str) {
        this.f54034b = str;
        return this;
    }

    @Override // com.xiaomi.push.AbstractC17060iq
    /* renamed from: b */
    public void mo19719b(AbstractC17015gz gzVar) {
        m20058a();
        gzVar.mo19685a(f54017f);
        if (this.f54029a != null && m20057a()) {
            gzVar.mo19688a(f54018g);
            this.f54029a.mo19719b(gzVar);
            gzVar.mo19679b();
        }
        if (this.f54030a != null) {
            gzVar.mo19688a(f54019h);
            gzVar.mo19684a(this.f54030a);
            gzVar.mo19679b();
        }
        if (this.f54034b != null) {
            gzVar.mo19688a(f54020i);
            gzVar.mo19684a(this.f54034b);
            gzVar.mo19679b();
        }
        if (this.f54036c != null) {
            gzVar.mo19688a(f54021j);
            gzVar.mo19684a(this.f54036c);
            gzVar.mo19679b();
        }
        if (this.f54032a != null && m20042e()) {
            gzVar.mo19688a(f54022k);
            gzVar.mo19687a(new C17009gw((byte) 11, this.f54032a.size()));
            for (String str : this.f54032a) {
                gzVar.mo19684a(str);
            }
            gzVar.mo19673e();
            gzVar.mo19679b();
        }
        if (this.f54037d != null && m20040f()) {
            gzVar.mo19688a(f54023l);
            gzVar.mo19684a(this.f54037d);
            gzVar.mo19679b();
        }
        if (this.f54038e != null && m20039g()) {
            gzVar.mo19688a(f54024m);
            gzVar.mo19684a(this.f54038e);
            gzVar.mo19679b();
        }
        if (m20038h()) {
            gzVar.mo19688a(f54025n);
            gzVar.mo19681a(this.f54033a);
            gzVar.mo19679b();
        }
        if (m20037i()) {
            gzVar.mo19688a(f54026o);
            gzVar.mo19681a(this.f54035b);
            gzVar.mo19679b();
        }
        if (m20036j()) {
            gzVar.mo19688a(f54027p);
            gzVar.mo19689a(this.f54028a);
            gzVar.mo19679b();
        }
        gzVar.mo19677c();
        gzVar.mo19692a();
    }

    /* renamed from: b */
    public void m20048b(boolean z) {
        this.f54031a.set(1, z);
    }

    /* renamed from: b */
    public boolean m20050b() {
        return this.f54030a != null;
    }

    /* renamed from: c */
    public C17042hz m20046c(String str) {
        this.f54036c = str;
        return this;
    }

    /* renamed from: c */
    public void m20045c(boolean z) {
        this.f54031a.set(2, z);
    }

    /* renamed from: c */
    public boolean m20047c() {
        return this.f54034b != null;
    }

    /* renamed from: d */
    public C17042hz m20043d(String str) {
        this.f54037d = str;
        return this;
    }

    /* renamed from: d */
    public boolean m20044d() {
        return this.f54036c != null;
    }

    /* renamed from: e */
    public C17042hz m20041e(String str) {
        this.f54038e = str;
        return this;
    }

    /* renamed from: e */
    public boolean m20042e() {
        return this.f54032a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C17042hz)) {
            return m20055a((C17042hz) obj);
        }
        return false;
    }

    /* renamed from: f */
    public boolean m20040f() {
        return this.f54037d != null;
    }

    /* renamed from: g */
    public boolean m20039g() {
        return this.f54038e != null;
    }

    /* renamed from: h */
    public boolean m20038h() {
        return this.f54031a.get(0);
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: i */
    public boolean m20037i() {
        return this.f54031a.get(1);
    }

    /* renamed from: j */
    public boolean m20036j() {
        return this.f54031a.get(2);
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionCommand(");
        if (m20057a()) {
            sb.append("target:");
            C17037hu huVar = this.f54029a;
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
        String str = this.f54030a;
        if (str == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("appId:");
        String str2 = this.f54034b;
        if (str2 == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("cmdName:");
        String str3 = this.f54036c;
        if (str3 == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str3);
        }
        if (m20042e()) {
            sb.append(", ");
            sb.append("cmdArgs:");
            List<String> list = this.f54032a;
            if (list == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(list);
            }
        }
        if (m20040f()) {
            sb.append(", ");
            sb.append("packageName:");
            String str4 = this.f54037d;
            if (str4 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str4);
            }
        }
        if (m20039g()) {
            sb.append(", ");
            sb.append("category:");
            String str5 = this.f54038e;
            if (str5 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str5);
            }
        }
        if (m20038h()) {
            sb.append(", ");
            sb.append("updateCache:");
            sb.append(this.f54033a);
        }
        if (m20037i()) {
            sb.append(", ");
            sb.append("response2Client:");
            sb.append(this.f54035b);
        }
        if (m20036j()) {
            sb.append(", ");
            sb.append("createdTs:");
            sb.append(this.f54028a);
        }
        sb.append(")");
        return sb.toString();
    }
}
