package com.xiaomi.push;

import com.amazonaws.services.p092s3.internal.Constants;
import java.io.Serializable;
import java.util.BitSet;

/* renamed from: com.xiaomi.push.ih */
/* loaded from: classes3.dex */
public class C17051ih implements AbstractC17060iq<C17051ih, Object>, Serializable, Cloneable {

    /* renamed from: f */
    private static final C17019hc f54217f = new C17019hc("XmPushActionSendFeedbackResult");

    /* renamed from: g */
    private static final C17008gv f54218g = new C17008gv("", (byte) 11, 1);

    /* renamed from: h */
    private static final C17008gv f54219h = new C17008gv("", (byte) 12, 2);

    /* renamed from: i */
    private static final C17008gv f54220i = new C17008gv("", (byte) 11, 3);

    /* renamed from: j */
    private static final C17008gv f54221j = new C17008gv("", (byte) 11, 4);

    /* renamed from: k */
    private static final C17008gv f54222k = new C17008gv("", (byte) 10, 6);

    /* renamed from: l */
    private static final C17008gv f54223l = new C17008gv("", (byte) 11, 7);

    /* renamed from: m */
    private static final C17008gv f54224m = new C17008gv("", (byte) 11, 8);

    /* renamed from: a */
    public long f54225a;

    /* renamed from: a */
    public C17037hu f54226a;

    /* renamed from: a */
    public String f54227a;

    /* renamed from: a */
    private BitSet f54228a = new BitSet(1);

    /* renamed from: b */
    public String f54229b;

    /* renamed from: c */
    public String f54230c;

    /* renamed from: d */
    public String f54231d;

    /* renamed from: e */
    public String f54232e;

    /* renamed from: a */
    public int compareTo(C17051ih ihVar) {
        int a;
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        if (!getClass().equals(ihVar.getClass())) {
            return getClass().getName().compareTo(ihVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m19857a()).compareTo(Boolean.valueOf(ihVar.m19857a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m19857a() && (a7 = C17002gq.m20334a(this.f54227a, ihVar.f54227a)) != 0) {
            return a7;
        }
        int compareTo2 = Boolean.valueOf(m19853b()).compareTo(Boolean.valueOf(ihVar.m19853b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m19853b() && (a6 = C17002gq.m20335a(this.f54226a, ihVar.f54226a)) != 0) {
            return a6;
        }
        int compareTo3 = Boolean.valueOf(m19852c()).compareTo(Boolean.valueOf(ihVar.m19852c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m19852c() && (a5 = C17002gq.m20334a(this.f54229b, ihVar.f54229b)) != 0) {
            return a5;
        }
        int compareTo4 = Boolean.valueOf(m19851d()).compareTo(Boolean.valueOf(ihVar.m19851d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (m19851d() && (a4 = C17002gq.m20334a(this.f54230c, ihVar.f54230c)) != 0) {
            return a4;
        }
        int compareTo5 = Boolean.valueOf(m19850e()).compareTo(Boolean.valueOf(ihVar.m19850e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (m19850e() && (a3 = C17002gq.m20336a(this.f54225a, ihVar.f54225a)) != 0) {
            return a3;
        }
        int compareTo6 = Boolean.valueOf(m19849f()).compareTo(Boolean.valueOf(ihVar.m19849f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (m19849f() && (a2 = C17002gq.m20334a(this.f54231d, ihVar.f54231d)) != 0) {
            return a2;
        }
        int compareTo7 = Boolean.valueOf(m19848g()).compareTo(Boolean.valueOf(ihVar.m19848g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (!m19848g() || (a = C17002gq.m20334a(this.f54232e, ihVar.f54232e)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public void m19858a() {
        if (this.f54229b == null) {
            throw new C17074jc("Required field 'id' was not present! Struct: " + toString());
        } else if (this.f54230c == null) {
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
                if (m19850e()) {
                    m19858a();
                    return;
                }
                throw new C17074jc("Required field 'errorCode' was not found in serialized data! Struct: " + toString());
            }
            switch (h.f53528c) {
                case 1:
                    if (h.f53527b == 11) {
                        this.f54227a = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 2:
                    if (h.f53527b == 12) {
                        this.f54226a = new C17037hu();
                        this.f54226a.mo19720a(gzVar);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 3:
                    if (h.f53527b == 11) {
                        this.f54229b = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 4:
                    if (h.f53527b == 11) {
                        this.f54230c = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 6:
                    if (h.f53527b == 10) {
                        this.f54225a = gzVar.mo19661t();
                        m19854a(true);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 7:
                    if (h.f53527b == 11) {
                        this.f54231d = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 8:
                    if (h.f53527b == 11) {
                        this.f54232e = gzVar.mo19631v();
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
    public void m19854a(boolean z) {
        this.f54228a.set(0, z);
    }

    /* renamed from: a */
    public boolean m19857a() {
        return this.f54227a != null;
    }

    /* renamed from: a */
    public boolean m19855a(C17051ih ihVar) {
        if (ihVar == null) {
            return false;
        }
        boolean a = m19857a();
        boolean a2 = ihVar.m19857a();
        if ((a || a2) && (!a || !a2 || !this.f54227a.equals(ihVar.f54227a))) {
            return false;
        }
        boolean b = m19853b();
        boolean b2 = ihVar.m19853b();
        if ((b || b2) && (!b || !b2 || !this.f54226a.m20139a(ihVar.f54226a))) {
            return false;
        }
        boolean c = m19852c();
        boolean c2 = ihVar.m19852c();
        if ((c || c2) && (!c || !c2 || !this.f54229b.equals(ihVar.f54229b))) {
            return false;
        }
        boolean d = m19851d();
        boolean d2 = ihVar.m19851d();
        if (((d || d2) && (!d || !d2 || !this.f54230c.equals(ihVar.f54230c))) || this.f54225a != ihVar.f54225a) {
            return false;
        }
        boolean f = m19849f();
        boolean f2 = ihVar.m19849f();
        if ((f || f2) && (!f || !f2 || !this.f54231d.equals(ihVar.f54231d))) {
            return false;
        }
        boolean g = m19848g();
        boolean g2 = ihVar.m19848g();
        if (g || g2) {
            return g && g2 && this.f54232e.equals(ihVar.f54232e);
        }
        return true;
    }

    @Override // com.xiaomi.push.AbstractC17060iq
    /* renamed from: b */
    public void mo19719b(AbstractC17015gz gzVar) {
        m19858a();
        gzVar.mo19685a(f54217f);
        if (this.f54227a != null && m19857a()) {
            gzVar.mo19688a(f54218g);
            gzVar.mo19684a(this.f54227a);
            gzVar.mo19679b();
        }
        if (this.f54226a != null && m19853b()) {
            gzVar.mo19688a(f54219h);
            this.f54226a.mo19719b(gzVar);
            gzVar.mo19679b();
        }
        if (this.f54229b != null) {
            gzVar.mo19688a(f54220i);
            gzVar.mo19684a(this.f54229b);
            gzVar.mo19679b();
        }
        if (this.f54230c != null) {
            gzVar.mo19688a(f54221j);
            gzVar.mo19684a(this.f54230c);
            gzVar.mo19679b();
        }
        gzVar.mo19688a(f54222k);
        gzVar.mo19689a(this.f54225a);
        gzVar.mo19679b();
        if (this.f54231d != null && m19849f()) {
            gzVar.mo19688a(f54223l);
            gzVar.mo19684a(this.f54231d);
            gzVar.mo19679b();
        }
        if (this.f54232e != null && m19848g()) {
            gzVar.mo19688a(f54224m);
            gzVar.mo19684a(this.f54232e);
            gzVar.mo19679b();
        }
        gzVar.mo19677c();
        gzVar.mo19692a();
    }

    /* renamed from: b */
    public boolean m19853b() {
        return this.f54226a != null;
    }

    /* renamed from: c */
    public boolean m19852c() {
        return this.f54229b != null;
    }

    /* renamed from: d */
    public boolean m19851d() {
        return this.f54230c != null;
    }

    /* renamed from: e */
    public boolean m19850e() {
        return this.f54228a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C17051ih)) {
            return m19855a((C17051ih) obj);
        }
        return false;
    }

    /* renamed from: f */
    public boolean m19849f() {
        return this.f54231d != null;
    }

    /* renamed from: g */
    public boolean m19848g() {
        return this.f54232e != null;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionSendFeedbackResult(");
        if (m19857a()) {
            sb.append("debug:");
            String str = this.f54227a;
            if (str == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m19853b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            C17037hu huVar = this.f54226a;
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
        String str2 = this.f54229b;
        if (str2 == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f54230c;
        if (str3 == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("errorCode:");
        sb.append(this.f54225a);
        if (m19849f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f54231d;
            if (str4 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str4);
            }
        }
        if (m19848g()) {
            sb.append(", ");
            sb.append("category:");
            String str5 = this.f54232e;
            if (str5 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str5);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
