package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* renamed from: com.xiaomi.push.hx */
/* loaded from: classes2.dex */
public class C6562hx implements AbstractC6582iq<C6562hx, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public int f25304a;

    /* renamed from: a */
    private BitSet f25305a = new BitSet(2);

    /* renamed from: b */
    public int f25306b;

    /* renamed from: a */
    private static final C6604jg f25302a = new C6604jg("XmPushActionCheckClientInfo");

    /* renamed from: a */
    private static final C6592iy f25301a = new C6592iy("", (byte) 8, 1);

    /* renamed from: b */
    private static final C6592iy f25303b = new C6592iy("", (byte) 8, 2);

    /* renamed from: a */
    public int compareTo(C6562hx hxVar) {
        int a;
        int a2;
        if (!getClass().equals(hxVar.getClass())) {
            return getClass().getName().compareTo(hxVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m1406a()).compareTo(Boolean.valueOf(hxVar.m1406a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m1406a() && (a2 = C6583ir.m1011a(this.f25304a, hxVar.f25304a)) != 0) {
            return a2;
        }
        int compareTo2 = Boolean.valueOf(m1401b()).compareTo(Boolean.valueOf(hxVar.m1401b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (!m1401b() || (a = C6583ir.m1011a(this.f25306b, hxVar.f25306b)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public C6562hx m1405a(int i) {
        this.f25304a = i;
        m1402a(true);
        return this;
    }

    /* renamed from: a */
    public void m1407a() {
    }

    @Override // com.xiaomi.push.AbstractC6582iq
    /* renamed from: a */
    public void mo1015a(AbstractC6599jb jbVar) {
        jbVar.m978a();
        while (true) {
            C6592iy a = jbVar.m982a();
            if (a.f25701a == 0) {
                jbVar.mo957f();
                if (!m1406a()) {
                    throw new C6600jc("Required field 'miscConfigVersion' was not found in serialized data! Struct: " + toString());
                } else if (m1401b()) {
                    m1407a();
                    return;
                } else {
                    throw new C6600jc("Required field 'pluginConfigVersion' was not found in serialized data! Struct: " + toString());
                }
            } else {
                switch (a.f25703a) {
                    case 1:
                        if (a.f25701a == 8) {
                            this.f25304a = jbVar.m984a();
                            m1402a(true);
                            continue;
                            jbVar.mo956g();
                        }
                        break;
                    case 2:
                        if (a.f25701a == 8) {
                            this.f25306b = jbVar.m984a();
                            m1399b(true);
                            continue;
                            jbVar.mo956g();
                        }
                        break;
                }
                C6602je.m951a(jbVar, a.f25701a);
                jbVar.mo956g();
            }
        }
    }

    /* renamed from: a */
    public void m1402a(boolean z) {
        this.f25305a.set(0, z);
    }

    /* renamed from: a */
    public boolean m1406a() {
        return this.f25305a.get(0);
    }

    /* renamed from: a */
    public boolean m1403a(C6562hx hxVar) {
        return hxVar != null && this.f25304a == hxVar.f25304a && this.f25306b == hxVar.f25306b;
    }

    /* renamed from: b */
    public C6562hx m1400b(int i) {
        this.f25306b = i;
        m1399b(true);
        return this;
    }

    @Override // com.xiaomi.push.AbstractC6582iq
    /* renamed from: b */
    public void mo1014b(AbstractC6599jb jbVar) {
        m1407a();
        jbVar.mo966a(f25302a);
        jbVar.mo969a(f25301a);
        jbVar.mo26351a(this.f25304a);
        jbVar.mo961b();
        jbVar.mo969a(f25303b);
        jbVar.mo26351a(this.f25306b);
        jbVar.mo961b();
        jbVar.mo960c();
        jbVar.m974a();
    }

    /* renamed from: b */
    public void m1399b(boolean z) {
        this.f25305a.set(1, z);
    }

    /* renamed from: b */
    public boolean m1401b() {
        return this.f25305a.get(1);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C6562hx)) {
            return m1403a((C6562hx) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        return "XmPushActionCheckClientInfo(miscConfigVersion:" + this.f25304a + ", pluginConfigVersion:" + this.f25306b + ")";
    }
}
