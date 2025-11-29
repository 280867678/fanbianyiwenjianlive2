package com.xiaomi.push;

import com.amazonaws.services.p092s3.internal.Constants;
import java.io.Serializable;
import java.util.BitSet;

/* renamed from: com.xiaomi.push.hu */
/* loaded from: classes3.dex */
public class C17037hu implements AbstractC17060iq<C17037hu, Object>, Serializable, Cloneable {

    /* renamed from: e */
    private static final C17019hc f53930e = new C17019hc("Target");

    /* renamed from: f */
    private static final C17008gv f53931f = new C17008gv("", (byte) 10, 1);

    /* renamed from: g */
    private static final C17008gv f53932g = new C17008gv("", (byte) 11, 2);

    /* renamed from: h */
    private static final C17008gv f53933h = new C17008gv("", (byte) 11, 3);

    /* renamed from: i */
    private static final C17008gv f53934i = new C17008gv("", (byte) 11, 4);

    /* renamed from: j */
    private static final C17008gv f53935j = new C17008gv("", (byte) 2, 5);

    /* renamed from: k */
    private static final C17008gv f53936k = new C17008gv("", (byte) 11, 7);

    /* renamed from: a */
    public String f53938a;

    /* renamed from: d */
    public String f53943d;

    /* renamed from: a */
    private BitSet f53939a = new BitSet(2);

    /* renamed from: a */
    public long f53937a = 5;

    /* renamed from: b */
    public String f53941b = "xiaomi.com";

    /* renamed from: c */
    public String f53942c = "";

    /* renamed from: a */
    public boolean f53940a = false;

    /* renamed from: a */
    public int compareTo(C17037hu huVar) {
        int a;
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        if (!getClass().equals(huVar.getClass())) {
            return getClass().getName().compareTo(huVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m20141a()).compareTo(Boolean.valueOf(huVar.m20141a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m20141a() && (a6 = C17002gq.m20336a(this.f53937a, huVar.f53937a)) != 0) {
            return a6;
        }
        int compareTo2 = Boolean.valueOf(m20137b()).compareTo(Boolean.valueOf(huVar.m20137b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m20137b() && (a5 = C17002gq.m20334a(this.f53938a, huVar.f53938a)) != 0) {
            return a5;
        }
        int compareTo3 = Boolean.valueOf(m20135c()).compareTo(Boolean.valueOf(huVar.m20135c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m20135c() && (a4 = C17002gq.m20334a(this.f53941b, huVar.f53941b)) != 0) {
            return a4;
        }
        int compareTo4 = Boolean.valueOf(m20134d()).compareTo(Boolean.valueOf(huVar.m20134d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (m20134d() && (a3 = C17002gq.m20334a(this.f53942c, huVar.f53942c)) != 0) {
            return a3;
        }
        int compareTo5 = Boolean.valueOf(m20133e()).compareTo(Boolean.valueOf(huVar.m20133e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (m20133e() && (a2 = C17002gq.m20326a(this.f53940a, huVar.f53940a)) != 0) {
            return a2;
        }
        int compareTo6 = Boolean.valueOf(m20132f()).compareTo(Boolean.valueOf(huVar.m20132f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (!m20132f() || (a = C17002gq.m20334a(this.f53943d, huVar.f53943d)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public void m20142a() {
        if (this.f53938a == null) {
            throw new C17074jc("Required field 'userId' was not present! Struct: " + toString());
        }
    }

    @Override // com.xiaomi.push.AbstractC17060iq
    /* renamed from: a */
    public void mo19720a(AbstractC17015gz gzVar) {
        gzVar.mo19672f();
        while (true) {
            C17008gv h = gzVar.mo19670h();
            if (h.f53527b == 0) {
                break;
            }
            short s = h.f53528c;
            if (s == 1) {
                if (h.f53527b == 10) {
                    this.f53937a = gzVar.mo19661t();
                    m20138a(true);
                    gzVar.mo19669i();
                }
                C17017ha.m20312a(gzVar, h.f53527b);
                gzVar.mo19669i();
            } else if (s == 2) {
                if (h.f53527b == 11) {
                    this.f53938a = gzVar.mo19631v();
                    gzVar.mo19669i();
                }
                C17017ha.m20312a(gzVar, h.f53527b);
                gzVar.mo19669i();
            } else if (s == 3) {
                if (h.f53527b == 11) {
                    this.f53941b = gzVar.mo19631v();
                    gzVar.mo19669i();
                }
                C17017ha.m20312a(gzVar, h.f53527b);
                gzVar.mo19669i();
            } else if (s == 4) {
                if (h.f53527b == 11) {
                    this.f53942c = gzVar.mo19631v();
                    gzVar.mo19669i();
                }
                C17017ha.m20312a(gzVar, h.f53527b);
                gzVar.mo19669i();
            } else if (s != 5) {
                if (s == 7 && h.f53527b == 11) {
                    this.f53943d = gzVar.mo19631v();
                    gzVar.mo19669i();
                }
                C17017ha.m20312a(gzVar, h.f53527b);
                gzVar.mo19669i();
            } else {
                if (h.f53527b == 2) {
                    this.f53940a = gzVar.mo19665p();
                    m20136b(true);
                    gzVar.mo19669i();
                }
                C17017ha.m20312a(gzVar, h.f53527b);
                gzVar.mo19669i();
            }
        }
        gzVar.mo19671g();
        if (m20141a()) {
            m20142a();
            return;
        }
        throw new C17074jc("Required field 'channelId' was not found in serialized data! Struct: " + toString());
    }

    /* renamed from: a */
    public void m20138a(boolean z) {
        this.f53939a.set(0, z);
    }

    /* renamed from: a */
    public boolean m20141a() {
        return this.f53939a.get(0);
    }

    /* renamed from: a */
    public boolean m20139a(C17037hu huVar) {
        if (huVar == null || this.f53937a != huVar.f53937a) {
            return false;
        }
        boolean b = m20137b();
        boolean b2 = huVar.m20137b();
        if ((b || b2) && (!b || !b2 || !this.f53938a.equals(huVar.f53938a))) {
            return false;
        }
        boolean c = m20135c();
        boolean c2 = huVar.m20135c();
        if ((c || c2) && (!c || !c2 || !this.f53941b.equals(huVar.f53941b))) {
            return false;
        }
        boolean d = m20134d();
        boolean d2 = huVar.m20134d();
        if ((d || d2) && (!d || !d2 || !this.f53942c.equals(huVar.f53942c))) {
            return false;
        }
        boolean e = m20133e();
        boolean e2 = huVar.m20133e();
        if ((e || e2) && (!e || !e2 || this.f53940a != huVar.f53940a)) {
            return false;
        }
        boolean f = m20132f();
        boolean f2 = huVar.m20132f();
        if (f || f2) {
            return f && f2 && this.f53943d.equals(huVar.f53943d);
        }
        return true;
    }

    @Override // com.xiaomi.push.AbstractC17060iq
    /* renamed from: b */
    public void mo19719b(AbstractC17015gz gzVar) {
        m20142a();
        gzVar.mo19685a(f53930e);
        gzVar.mo19688a(f53931f);
        gzVar.mo19689a(this.f53937a);
        gzVar.mo19679b();
        if (this.f53938a != null) {
            gzVar.mo19688a(f53932g);
            gzVar.mo19684a(this.f53938a);
            gzVar.mo19679b();
        }
        if (this.f53941b != null && m20135c()) {
            gzVar.mo19688a(f53933h);
            gzVar.mo19684a(this.f53941b);
            gzVar.mo19679b();
        }
        if (this.f53942c != null && m20134d()) {
            gzVar.mo19688a(f53934i);
            gzVar.mo19684a(this.f53942c);
            gzVar.mo19679b();
        }
        if (m20133e()) {
            gzVar.mo19688a(f53935j);
            gzVar.mo19681a(this.f53940a);
            gzVar.mo19679b();
        }
        if (this.f53943d != null && m20132f()) {
            gzVar.mo19688a(f53936k);
            gzVar.mo19684a(this.f53943d);
            gzVar.mo19679b();
        }
        gzVar.mo19677c();
        gzVar.mo19692a();
    }

    /* renamed from: b */
    public void m20136b(boolean z) {
        this.f53939a.set(1, z);
    }

    /* renamed from: b */
    public boolean m20137b() {
        return this.f53938a != null;
    }

    /* renamed from: c */
    public boolean m20135c() {
        return this.f53941b != null;
    }

    /* renamed from: d */
    public boolean m20134d() {
        return this.f53942c != null;
    }

    /* renamed from: e */
    public boolean m20133e() {
        return this.f53939a.get(1);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C17037hu)) {
            return m20139a((C17037hu) obj);
        }
        return false;
    }

    /* renamed from: f */
    public boolean m20132f() {
        return this.f53943d != null;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Target(");
        sb.append("channelId:");
        sb.append(this.f53937a);
        sb.append(", ");
        sb.append("userId:");
        String str = this.f53938a;
        if (str == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str);
        }
        if (m20135c()) {
            sb.append(", ");
            sb.append("server:");
            String str2 = this.f53941b;
            if (str2 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str2);
            }
        }
        if (m20134d()) {
            sb.append(", ");
            sb.append("resource:");
            String str3 = this.f53942c;
            if (str3 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str3);
            }
        }
        if (m20133e()) {
            sb.append(", ");
            sb.append("isPreview:");
            sb.append(this.f53940a);
        }
        if (m20132f()) {
            sb.append(", ");
            sb.append("token:");
            String str4 = this.f53943d;
            if (str4 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str4);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
