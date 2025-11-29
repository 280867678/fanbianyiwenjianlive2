package com.xiaomi.push;

import com.amazonaws.services.p092s3.internal.Constants;
import java.io.Serializable;
import java.util.BitSet;

/* renamed from: com.xiaomi.push.hn */
/* loaded from: classes3.dex */
public class C17030hn implements AbstractC17060iq<C17030hn, Object>, Serializable, Cloneable {

    /* renamed from: b */
    private static final C17019hc f53775b = new C17019hc("DataCollectionItem");

    /* renamed from: c */
    private static final C17008gv f53776c = new C17008gv("", (byte) 10, 1);

    /* renamed from: d */
    private static final C17008gv f53777d = new C17008gv("", (byte) 8, 2);

    /* renamed from: e */
    private static final C17008gv f53778e = new C17008gv("", (byte) 11, 3);

    /* renamed from: a */
    public long f53779a;

    /* renamed from: a */
    public EnumC17024hh f53780a;

    /* renamed from: a */
    public String f53781a;

    /* renamed from: a */
    private BitSet f53782a = new BitSet(1);

    /* renamed from: a */
    public int compareTo(C17030hn hnVar) {
        int a;
        int a2;
        int a3;
        if (!getClass().equals(hnVar.getClass())) {
            return getClass().getName().compareTo(hnVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m20256a()).compareTo(Boolean.valueOf(hnVar.m20256a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m20256a() && (a3 = C17002gq.m20336a(this.f53779a, hnVar.f53779a)) != 0) {
            return a3;
        }
        int compareTo2 = Boolean.valueOf(m20249b()).compareTo(Boolean.valueOf(hnVar.m20249b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m20249b() && (a2 = C17002gq.m20335a(this.f53780a, hnVar.f53780a)) != 0) {
            return a2;
        }
        int compareTo3 = Boolean.valueOf(m20248c()).compareTo(Boolean.valueOf(hnVar.m20248c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (!m20248c() || (a = C17002gq.m20334a(this.f53781a, hnVar.f53781a)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public C17030hn m20255a(long j) {
        this.f53779a = j;
        m20250a(true);
        return this;
    }

    /* renamed from: a */
    public C17030hn m20254a(EnumC17024hh hhVar) {
        this.f53780a = hhVar;
        return this;
    }

    /* renamed from: a */
    public C17030hn m20251a(String str) {
        this.f53781a = str;
        return this;
    }

    /* renamed from: a */
    public String m20258a() {
        return this.f53781a;
    }

    /* renamed from: a */
    public void m20257a() {
        if (this.f53780a == null) {
            throw new C17074jc("Required field 'collectionType' was not present! Struct: " + toString());
        } else if (this.f53781a == null) {
            throw new C17074jc("Required field 'content' was not present! Struct: " + toString());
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
                    this.f53779a = gzVar.mo19661t();
                    m20250a(true);
                    gzVar.mo19669i();
                }
                C17017ha.m20312a(gzVar, h.f53527b);
                gzVar.mo19669i();
            } else if (s != 2) {
                if (s == 3 && h.f53527b == 11) {
                    this.f53781a = gzVar.mo19631v();
                    gzVar.mo19669i();
                }
                C17017ha.m20312a(gzVar, h.f53527b);
                gzVar.mo19669i();
            } else {
                if (h.f53527b == 8) {
                    this.f53780a = EnumC17024hh.m20305a(gzVar.mo19662s());
                    gzVar.mo19669i();
                }
                C17017ha.m20312a(gzVar, h.f53527b);
                gzVar.mo19669i();
            }
        }
        gzVar.mo19671g();
        if (m20256a()) {
            m20257a();
            return;
        }
        throw new C17074jc("Required field 'collectedAt' was not found in serialized data! Struct: " + toString());
    }

    /* renamed from: a */
    public void m20250a(boolean z) {
        this.f53782a.set(0, z);
    }

    /* renamed from: a */
    public boolean m20256a() {
        return this.f53782a.get(0);
    }

    /* renamed from: a */
    public boolean m20252a(C17030hn hnVar) {
        if (hnVar == null || this.f53779a != hnVar.f53779a) {
            return false;
        }
        boolean b = m20249b();
        boolean b2 = hnVar.m20249b();
        if ((b || b2) && (!b || !b2 || !this.f53780a.equals(hnVar.f53780a))) {
            return false;
        }
        boolean c = m20248c();
        boolean c2 = hnVar.m20248c();
        if (c || c2) {
            return c && c2 && this.f53781a.equals(hnVar.f53781a);
        }
        return true;
    }

    @Override // com.xiaomi.push.AbstractC17060iq
    /* renamed from: b */
    public void mo19719b(AbstractC17015gz gzVar) {
        m20257a();
        gzVar.mo19685a(f53775b);
        gzVar.mo19688a(f53776c);
        gzVar.mo19689a(this.f53779a);
        gzVar.mo19679b();
        if (this.f53780a != null) {
            gzVar.mo19688a(f53777d);
            gzVar.mo19690a(this.f53780a.m20306a());
            gzVar.mo19679b();
        }
        if (this.f53781a != null) {
            gzVar.mo19688a(f53778e);
            gzVar.mo19684a(this.f53781a);
            gzVar.mo19679b();
        }
        gzVar.mo19677c();
        gzVar.mo19692a();
    }

    /* renamed from: b */
    public boolean m20249b() {
        return this.f53780a != null;
    }

    /* renamed from: c */
    public boolean m20248c() {
        return this.f53781a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C17030hn)) {
            return m20252a((C17030hn) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DataCollectionItem(");
        sb.append("collectedAt:");
        sb.append(this.f53779a);
        sb.append(", ");
        sb.append("collectionType:");
        EnumC17024hh hhVar = this.f53780a;
        if (hhVar == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(hhVar);
        }
        sb.append(", ");
        sb.append("content:");
        String str = this.f53781a;
        if (str == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str);
        }
        sb.append(")");
        return sb.toString();
    }
}
