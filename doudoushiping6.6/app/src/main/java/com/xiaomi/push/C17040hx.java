package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* renamed from: com.xiaomi.push.hx */
/* loaded from: classes3.dex */
public class C17040hx implements AbstractC17060iq<C17040hx, Object>, Serializable, Cloneable {

    /* renamed from: c */
    private static final C17019hc f54008c = new C17019hc("XmPushActionCheckClientInfo");

    /* renamed from: d */
    private static final C17008gv f54009d = new C17008gv("", (byte) 8, 1);

    /* renamed from: e */
    private static final C17008gv f54010e = new C17008gv("", (byte) 8, 2);

    /* renamed from: a */
    public int f54011a;

    /* renamed from: a */
    private BitSet f54012a = new BitSet(2);

    /* renamed from: b */
    public int f54013b;

    /* renamed from: a */
    public int compareTo(C17040hx hxVar) {
        int a;
        int a2;
        if (!getClass().equals(hxVar.getClass())) {
            return getClass().getName().compareTo(hxVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m20072a()).compareTo(Boolean.valueOf(hxVar.m20072a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m20072a() && (a2 = C17002gq.m20337a(this.f54011a, hxVar.f54011a)) != 0) {
            return a2;
        }
        int compareTo2 = Boolean.valueOf(m20067b()).compareTo(Boolean.valueOf(hxVar.m20067b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (!m20067b() || (a = C17002gq.m20337a(this.f54013b, hxVar.f54013b)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public C17040hx m20071a(int i) {
        this.f54011a = i;
        m20068a(true);
        return this;
    }

    /* renamed from: a */
    public void m20073a() {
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
            if (s != 1) {
                if (s == 2 && h.f53527b == 8) {
                    this.f54013b = gzVar.mo19662s();
                    m20065b(true);
                    gzVar.mo19669i();
                }
                C17017ha.m20312a(gzVar, h.f53527b);
                gzVar.mo19669i();
            } else {
                if (h.f53527b == 8) {
                    this.f54011a = gzVar.mo19662s();
                    m20068a(true);
                    gzVar.mo19669i();
                }
                C17017ha.m20312a(gzVar, h.f53527b);
                gzVar.mo19669i();
            }
        }
        gzVar.mo19671g();
        if (!m20072a()) {
            throw new C17074jc("Required field 'miscConfigVersion' was not found in serialized data! Struct: " + toString());
        } else if (m20067b()) {
            m20073a();
        } else {
            throw new C17074jc("Required field 'pluginConfigVersion' was not found in serialized data! Struct: " + toString());
        }
    }

    /* renamed from: a */
    public void m20068a(boolean z) {
        this.f54012a.set(0, z);
    }

    /* renamed from: a */
    public boolean m20072a() {
        return this.f54012a.get(0);
    }

    /* renamed from: a */
    public boolean m20069a(C17040hx hxVar) {
        return hxVar != null && this.f54011a == hxVar.f54011a && this.f54013b == hxVar.f54013b;
    }

    /* renamed from: b */
    public C17040hx m20066b(int i) {
        this.f54013b = i;
        m20065b(true);
        return this;
    }

    @Override // com.xiaomi.push.AbstractC17060iq
    /* renamed from: b */
    public void mo19719b(AbstractC17015gz gzVar) {
        m20073a();
        gzVar.mo19685a(f54008c);
        gzVar.mo19688a(f54009d);
        gzVar.mo19690a(this.f54011a);
        gzVar.mo19679b();
        gzVar.mo19688a(f54010e);
        gzVar.mo19690a(this.f54013b);
        gzVar.mo19679b();
        gzVar.mo19677c();
        gzVar.mo19692a();
    }

    /* renamed from: b */
    public void m20065b(boolean z) {
        this.f54012a.set(1, z);
    }

    /* renamed from: b */
    public boolean m20067b() {
        return this.f54012a.get(1);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C17040hx)) {
            return m20069a((C17040hx) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        return "XmPushActionCheckClientInfo(miscConfigVersion:" + this.f54011a + ", pluginConfigVersion:" + this.f54013b + ")";
    }
}
