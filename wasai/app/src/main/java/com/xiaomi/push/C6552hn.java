package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* renamed from: com.xiaomi.push.hn */
/* loaded from: classes2.dex */
public class C6552hn implements AbstractC6582iq<C6552hn, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public long f25072a;

    /* renamed from: a */
    public EnumC6546hh f25073a;

    /* renamed from: a */
    public String f25074a;

    /* renamed from: a */
    private BitSet f25075a = new BitSet(1);

    /* renamed from: a */
    private static final C6604jg f25069a = new C6604jg("DataCollectionItem");

    /* renamed from: a */
    private static final C6592iy f25068a = new C6592iy("", (byte) 10, 1);

    /* renamed from: b */
    private static final C6592iy f25070b = new C6592iy("", (byte) 8, 2);

    /* renamed from: c */
    private static final C6592iy f25071c = new C6592iy("", (byte) 11, 3);

    /* renamed from: a */
    public int compareTo(C6552hn hnVar) {
        int a;
        int a2;
        int a3;
        if (!getClass().equals(hnVar.getClass())) {
            return getClass().getName().compareTo(hnVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m1590a()).compareTo(Boolean.valueOf(hnVar.m1590a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m1590a() && (a3 = C6583ir.m1010a(this.f25072a, hnVar.f25072a)) != 0) {
            return a3;
        }
        int compareTo2 = Boolean.valueOf(m1583b()).compareTo(Boolean.valueOf(hnVar.m1583b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m1583b() && (a2 = C6583ir.m1009a(this.f25073a, hnVar.f25073a)) != 0) {
            return a2;
        }
        int compareTo3 = Boolean.valueOf(m1582c()).compareTo(Boolean.valueOf(hnVar.m1582c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (!m1582c() || (a = C6583ir.m1008a(this.f25074a, hnVar.f25074a)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public C6552hn m1589a(long j) {
        this.f25072a = j;
        m1584a(true);
        return this;
    }

    /* renamed from: a */
    public C6552hn m1588a(EnumC6546hh hhVar) {
        this.f25073a = hhVar;
        return this;
    }

    /* renamed from: a */
    public C6552hn m1585a(String str) {
        this.f25074a = str;
        return this;
    }

    /* renamed from: a */
    public String m1592a() {
        return this.f25074a;
    }

    /* renamed from: a */
    public void m1591a() {
        if (this.f25073a == null) {
            throw new C6600jc("Required field 'collectionType' was not present! Struct: " + toString());
        } else if (this.f25074a == null) {
            throw new C6600jc("Required field 'content' was not present! Struct: " + toString());
        }
    }

    @Override // com.xiaomi.push.AbstractC6582iq
    /* renamed from: a */
    public void mo1015a(AbstractC6599jb jbVar) {
        jbVar.m978a();
        while (true) {
            C6592iy a = jbVar.m982a();
            if (a.f25701a == 0) {
                jbVar.mo957f();
                if (m1590a()) {
                    m1591a();
                    return;
                }
                throw new C6600jc("Required field 'collectedAt' was not found in serialized data! Struct: " + toString());
            }
            switch (a.f25703a) {
                case 1:
                    if (a.f25701a == 10) {
                        this.f25072a = jbVar.m983a();
                        m1584a(true);
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 2:
                    if (a.f25701a == 8) {
                        this.f25073a = EnumC6546hh.m1639a(jbVar.m984a());
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 3:
                    if (a.f25701a == 11) {
                        this.f25074a = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
            }
            C6602je.m951a(jbVar, a.f25701a);
            jbVar.mo956g();
        }
    }

    /* renamed from: a */
    public void m1584a(boolean z) {
        this.f25075a.set(0, z);
    }

    /* renamed from: a */
    public boolean m1590a() {
        return this.f25075a.get(0);
    }

    /* renamed from: a */
    public boolean m1586a(C6552hn hnVar) {
        if (hnVar == null || this.f25072a != hnVar.f25072a) {
            return false;
        }
        boolean b = m1583b();
        boolean b2 = hnVar.m1583b();
        if ((b || b2) && (!b || !b2 || !this.f25073a.equals(hnVar.f25073a))) {
            return false;
        }
        boolean c = m1582c();
        boolean c2 = hnVar.m1582c();
        if (c || c2) {
            return c && c2 && this.f25074a.equals(hnVar.f25074a);
        }
        return true;
    }

    @Override // com.xiaomi.push.AbstractC6582iq
    /* renamed from: b */
    public void mo1014b(AbstractC6599jb jbVar) {
        m1591a();
        jbVar.mo966a(f25069a);
        jbVar.mo969a(f25068a);
        jbVar.mo970a(this.f25072a);
        jbVar.mo961b();
        if (this.f25073a != null) {
            jbVar.mo969a(f25070b);
            jbVar.mo26351a(this.f25073a.m1640a());
            jbVar.mo961b();
        }
        if (this.f25074a != null) {
            jbVar.mo969a(f25071c);
            jbVar.mo965a(this.f25074a);
            jbVar.mo961b();
        }
        jbVar.mo960c();
        jbVar.m974a();
    }

    /* renamed from: b */
    public boolean m1583b() {
        return this.f25073a != null;
    }

    /* renamed from: c */
    public boolean m1582c() {
        return this.f25074a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C6552hn)) {
            return m1586a((C6552hn) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DataCollectionItem(");
        sb.append("collectedAt:");
        sb.append(this.f25072a);
        sb.append(", ");
        sb.append("collectionType:");
        EnumC6546hh hhVar = this.f25073a;
        if (hhVar == null) {
            sb.append("null");
        } else {
            sb.append(hhVar);
        }
        sb.append(", ");
        sb.append("content:");
        String str = this.f25074a;
        if (str == null) {
            str = "null";
        }
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }
}
