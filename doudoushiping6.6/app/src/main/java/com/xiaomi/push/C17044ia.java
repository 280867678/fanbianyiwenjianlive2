package com.xiaomi.push;

import com.amazonaws.services.p092s3.internal.Constants;
import com.umeng.commonsdk.proguard.C16075n;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

/* renamed from: com.xiaomi.push.ia */
/* loaded from: classes3.dex */
public class C17044ia implements AbstractC17060iq<C17044ia, Object>, Serializable, Cloneable {

    /* renamed from: g */
    private static final C17019hc f54041g = new C17019hc("XmPushActionCommandResult");

    /* renamed from: h */
    private static final C17008gv f54042h = new C17008gv("", (byte) 12, 2);

    /* renamed from: i */
    private static final C17008gv f54043i = new C17008gv("", (byte) 11, 3);

    /* renamed from: j */
    private static final C17008gv f54044j = new C17008gv("", (byte) 11, 4);

    /* renamed from: k */
    private static final C17008gv f54045k = new C17008gv("", (byte) 11, 5);

    /* renamed from: l */
    private static final C17008gv f54046l = new C17008gv("", (byte) 10, 7);

    /* renamed from: m */
    private static final C17008gv f54047m = new C17008gv("", (byte) 11, 8);

    /* renamed from: n */
    private static final C17008gv f54048n = new C17008gv("", (byte) 11, 9);

    /* renamed from: o */
    private static final C17008gv f54049o = new C17008gv("", C16075n.f50006m, 10);

    /* renamed from: p */
    private static final C17008gv f54050p = new C17008gv("", (byte) 11, 12);

    /* renamed from: q */
    private static final C17008gv f54051q = new C17008gv("", (byte) 2, 13);

    /* renamed from: a */
    public long f54052a;

    /* renamed from: a */
    public C17037hu f54053a;

    /* renamed from: a */
    public String f54054a;

    /* renamed from: a */
    public List<String> f54056a;

    /* renamed from: b */
    public String f54058b;

    /* renamed from: c */
    public String f54059c;

    /* renamed from: d */
    public String f54060d;

    /* renamed from: e */
    public String f54061e;

    /* renamed from: f */
    public String f54062f;

    /* renamed from: a */
    private BitSet f54055a = new BitSet(2);

    /* renamed from: a */
    public boolean f54057a = true;

    /* renamed from: a */
    public int compareTo(C17044ia iaVar) {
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
        if (!getClass().equals(iaVar.getClass())) {
            return getClass().getName().compareTo(iaVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m20032a()).compareTo(Boolean.valueOf(iaVar.m20032a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m20032a() && (a10 = C17002gq.m20335a(this.f54053a, iaVar.f54053a)) != 0) {
            return a10;
        }
        int compareTo2 = Boolean.valueOf(m20027b()).compareTo(Boolean.valueOf(iaVar.m20027b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m20027b() && (a9 = C17002gq.m20334a(this.f54054a, iaVar.f54054a)) != 0) {
            return a9;
        }
        int compareTo3 = Boolean.valueOf(m20024c()).compareTo(Boolean.valueOf(iaVar.m20024c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m20024c() && (a8 = C17002gq.m20334a(this.f54058b, iaVar.f54058b)) != 0) {
            return a8;
        }
        int compareTo4 = Boolean.valueOf(m20023d()).compareTo(Boolean.valueOf(iaVar.m20023d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (m20023d() && (a7 = C17002gq.m20334a(this.f54059c, iaVar.f54059c)) != 0) {
            return a7;
        }
        int compareTo5 = Boolean.valueOf(m20022e()).compareTo(Boolean.valueOf(iaVar.m20022e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (m20022e() && (a6 = C17002gq.m20336a(this.f54052a, iaVar.f54052a)) != 0) {
            return a6;
        }
        int compareTo6 = Boolean.valueOf(m20021f()).compareTo(Boolean.valueOf(iaVar.m20021f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (m20021f() && (a5 = C17002gq.m20334a(this.f54060d, iaVar.f54060d)) != 0) {
            return a5;
        }
        int compareTo7 = Boolean.valueOf(m20020g()).compareTo(Boolean.valueOf(iaVar.m20020g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (m20020g() && (a4 = C17002gq.m20334a(this.f54061e, iaVar.f54061e)) != 0) {
            return a4;
        }
        int compareTo8 = Boolean.valueOf(m20019h()).compareTo(Boolean.valueOf(iaVar.m20019h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (m20019h() && (a3 = C17002gq.m20330a(this.f54056a, iaVar.f54056a)) != 0) {
            return a3;
        }
        int compareTo9 = Boolean.valueOf(m20018i()).compareTo(Boolean.valueOf(iaVar.m20018i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (m20018i() && (a2 = C17002gq.m20334a(this.f54062f, iaVar.f54062f)) != 0) {
            return a2;
        }
        int compareTo10 = Boolean.valueOf(m20017j()).compareTo(Boolean.valueOf(iaVar.m20017j()));
        if (compareTo10 != 0) {
            return compareTo10;
        }
        if (!m20017j() || (a = C17002gq.m20326a(this.f54057a, iaVar.f54057a)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public String m20035a() {
        return this.f54054a;
    }

    /* renamed from: a */
    public List<String> m20034a() {
        return this.f54056a;
    }

    /* renamed from: a */
    public void m20033a() {
        if (this.f54054a == null) {
            throw new C17074jc("Required field 'id' was not present! Struct: " + toString());
        } else if (this.f54058b == null) {
            throw new C17074jc("Required field 'appId' was not present! Struct: " + toString());
        } else if (this.f54059c == null) {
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
                if (m20022e()) {
                    m20033a();
                    return;
                }
                throw new C17074jc("Required field 'errorCode' was not found in serialized data! Struct: " + toString());
            }
            switch (h.f53528c) {
                case 2:
                    if (h.f53527b == 12) {
                        this.f54053a = new C17037hu();
                        this.f54053a.mo19720a(gzVar);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 3:
                    if (h.f53527b == 11) {
                        this.f54054a = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 4:
                    if (h.f53527b == 11) {
                        this.f54058b = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 5:
                    if (h.f53527b == 11) {
                        this.f54059c = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 7:
                    if (h.f53527b == 10) {
                        this.f54052a = gzVar.mo19661t();
                        m20029a(true);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 8:
                    if (h.f53527b == 11) {
                        this.f54060d = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 9:
                    if (h.f53527b == 11) {
                        this.f54061e = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 10:
                    if (h.f53527b == 15) {
                        C17009gw l = gzVar.mo19633l();
                        this.f54056a = new ArrayList(l.f53530b);
                        for (int i = 0; i < l.f53530b; i++) {
                            this.f54056a.add(gzVar.mo19631v());
                        }
                        gzVar.mo19667m();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 12:
                    if (h.f53527b == 11) {
                        this.f54062f = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 13:
                    if (h.f53527b == 2) {
                        this.f54057a = gzVar.mo19665p();
                        m20026b(true);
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
    public void m20029a(boolean z) {
        this.f54055a.set(0, z);
    }

    /* renamed from: a */
    public boolean m20032a() {
        return this.f54053a != null;
    }

    /* renamed from: a */
    public boolean m20030a(C17044ia iaVar) {
        if (iaVar == null) {
            return false;
        }
        boolean a = m20032a();
        boolean a2 = iaVar.m20032a();
        if ((a || a2) && (!a || !a2 || !this.f54053a.m20139a(iaVar.f54053a))) {
            return false;
        }
        boolean b = m20027b();
        boolean b2 = iaVar.m20027b();
        if ((b || b2) && (!b || !b2 || !this.f54054a.equals(iaVar.f54054a))) {
            return false;
        }
        boolean c = m20024c();
        boolean c2 = iaVar.m20024c();
        if ((c || c2) && (!c || !c2 || !this.f54058b.equals(iaVar.f54058b))) {
            return false;
        }
        boolean d = m20023d();
        boolean d2 = iaVar.m20023d();
        if (((d || d2) && (!d || !d2 || !this.f54059c.equals(iaVar.f54059c))) || this.f54052a != iaVar.f54052a) {
            return false;
        }
        boolean f = m20021f();
        boolean f2 = iaVar.m20021f();
        if ((f || f2) && (!f || !f2 || !this.f54060d.equals(iaVar.f54060d))) {
            return false;
        }
        boolean g = m20020g();
        boolean g2 = iaVar.m20020g();
        if ((g || g2) && (!g || !g2 || !this.f54061e.equals(iaVar.f54061e))) {
            return false;
        }
        boolean h = m20019h();
        boolean h2 = iaVar.m20019h();
        if ((h || h2) && (!h || !h2 || !this.f54056a.equals(iaVar.f54056a))) {
            return false;
        }
        boolean i = m20018i();
        boolean i2 = iaVar.m20018i();
        if ((i || i2) && (!i || !i2 || !this.f54062f.equals(iaVar.f54062f))) {
            return false;
        }
        boolean j = m20017j();
        boolean j2 = iaVar.m20017j();
        if (j || j2) {
            return j && j2 && this.f54057a == iaVar.f54057a;
        }
        return true;
    }

    /* renamed from: b */
    public String m20028b() {
        return this.f54059c;
    }

    @Override // com.xiaomi.push.AbstractC17060iq
    /* renamed from: b */
    public void mo19719b(AbstractC17015gz gzVar) {
        m20033a();
        gzVar.mo19685a(f54041g);
        if (this.f54053a != null && m20032a()) {
            gzVar.mo19688a(f54042h);
            this.f54053a.mo19719b(gzVar);
            gzVar.mo19679b();
        }
        if (this.f54054a != null) {
            gzVar.mo19688a(f54043i);
            gzVar.mo19684a(this.f54054a);
            gzVar.mo19679b();
        }
        if (this.f54058b != null) {
            gzVar.mo19688a(f54044j);
            gzVar.mo19684a(this.f54058b);
            gzVar.mo19679b();
        }
        if (this.f54059c != null) {
            gzVar.mo19688a(f54045k);
            gzVar.mo19684a(this.f54059c);
            gzVar.mo19679b();
        }
        gzVar.mo19688a(f54046l);
        gzVar.mo19689a(this.f54052a);
        gzVar.mo19679b();
        if (this.f54060d != null && m20021f()) {
            gzVar.mo19688a(f54047m);
            gzVar.mo19684a(this.f54060d);
            gzVar.mo19679b();
        }
        if (this.f54061e != null && m20020g()) {
            gzVar.mo19688a(f54048n);
            gzVar.mo19684a(this.f54061e);
            gzVar.mo19679b();
        }
        if (this.f54056a != null && m20019h()) {
            gzVar.mo19688a(f54049o);
            gzVar.mo19687a(new C17009gw((byte) 11, this.f54056a.size()));
            for (String str : this.f54056a) {
                gzVar.mo19684a(str);
            }
            gzVar.mo19673e();
            gzVar.mo19679b();
        }
        if (this.f54062f != null && m20018i()) {
            gzVar.mo19688a(f54050p);
            gzVar.mo19684a(this.f54062f);
            gzVar.mo19679b();
        }
        if (m20017j()) {
            gzVar.mo19688a(f54051q);
            gzVar.mo19681a(this.f54057a);
            gzVar.mo19679b();
        }
        gzVar.mo19677c();
        gzVar.mo19692a();
    }

    /* renamed from: b */
    public void m20026b(boolean z) {
        this.f54055a.set(1, z);
    }

    /* renamed from: b */
    public boolean m20027b() {
        return this.f54054a != null;
    }

    /* renamed from: c */
    public String m20025c() {
        return this.f54062f;
    }

    /* renamed from: c */
    public boolean m20024c() {
        return this.f54058b != null;
    }

    /* renamed from: d */
    public boolean m20023d() {
        return this.f54059c != null;
    }

    /* renamed from: e */
    public boolean m20022e() {
        return this.f54055a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C17044ia)) {
            return m20030a((C17044ia) obj);
        }
        return false;
    }

    /* renamed from: f */
    public boolean m20021f() {
        return this.f54060d != null;
    }

    /* renamed from: g */
    public boolean m20020g() {
        return this.f54061e != null;
    }

    /* renamed from: h */
    public boolean m20019h() {
        return this.f54056a != null;
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: i */
    public boolean m20018i() {
        return this.f54062f != null;
    }

    /* renamed from: j */
    public boolean m20017j() {
        return this.f54055a.get(1);
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionCommandResult(");
        if (m20032a()) {
            sb.append("target:");
            C17037hu huVar = this.f54053a;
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
        String str = this.f54054a;
        if (str == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("appId:");
        String str2 = this.f54058b;
        if (str2 == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("cmdName:");
        String str3 = this.f54059c;
        if (str3 == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("errorCode:");
        sb.append(this.f54052a);
        if (m20021f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f54060d;
            if (str4 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str4);
            }
        }
        if (m20020g()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f54061e;
            if (str5 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str5);
            }
        }
        if (m20019h()) {
            sb.append(", ");
            sb.append("cmdArgs:");
            List<String> list = this.f54056a;
            if (list == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(list);
            }
        }
        if (m20018i()) {
            sb.append(", ");
            sb.append("category:");
            String str6 = this.f54062f;
            if (str6 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str6);
            }
        }
        if (m20017j()) {
            sb.append(", ");
            sb.append("response2Client:");
            sb.append(this.f54057a);
        }
        sb.append(")");
        return sb.toString();
    }
}
