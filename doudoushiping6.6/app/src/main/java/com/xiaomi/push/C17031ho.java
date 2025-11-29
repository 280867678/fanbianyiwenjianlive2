package com.xiaomi.push;

import com.amazonaws.services.p092s3.internal.Constants;
import com.umeng.commonsdk.proguard.C16075n;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

/* renamed from: com.xiaomi.push.ho */
/* loaded from: classes3.dex */
public class C17031ho implements AbstractC17060iq<C17031ho, Object>, Serializable, Cloneable {

    /* renamed from: b */
    private static final C17019hc f53783b = new C17019hc("NormalConfig");

    /* renamed from: c */
    private static final C17008gv f53784c = new C17008gv("", (byte) 8, 1);

    /* renamed from: d */
    private static final C17008gv f53785d = new C17008gv("", C16075n.f50006m, 2);

    /* renamed from: e */
    private static final C17008gv f53786e = new C17008gv("", (byte) 8, 3);

    /* renamed from: a */
    public int f53787a;

    /* renamed from: a */
    public EnumC17028hl f53788a;

    /* renamed from: a */
    private BitSet f53789a = new BitSet(1);

    /* renamed from: a */
    public List<C17033hq> f53790a;

    /* renamed from: a */
    public int m20247a() {
        return this.f53787a;
    }

    /* renamed from: a */
    public int compareTo(C17031ho hoVar) {
        int a;
        int a2;
        int a3;
        if (!getClass().equals(hoVar.getClass())) {
            return getClass().getName().compareTo(hoVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m20244a()).compareTo(Boolean.valueOf(hoVar.m20244a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m20244a() && (a3 = C17002gq.m20337a(this.f53787a, hoVar.f53787a)) != 0) {
            return a3;
        }
        int compareTo2 = Boolean.valueOf(m20240b()).compareTo(Boolean.valueOf(hoVar.m20240b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m20240b() && (a2 = C17002gq.m20330a(this.f53790a, hoVar.f53790a)) != 0) {
            return a2;
        }
        int compareTo3 = Boolean.valueOf(m20239c()).compareTo(Boolean.valueOf(hoVar.m20239c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (!m20239c() || (a = C17002gq.m20335a(this.f53788a, hoVar.f53788a)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public EnumC17028hl m20246a() {
        return this.f53788a;
    }

    /* renamed from: a */
    public void m20245a() {
        if (this.f53790a == null) {
            throw new C17074jc("Required field 'configItems' was not present! Struct: " + toString());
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
                if (h.f53527b == 8) {
                    this.f53787a = gzVar.mo19662s();
                    m20241a(true);
                    gzVar.mo19669i();
                }
                C17017ha.m20312a(gzVar, h.f53527b);
                gzVar.mo19669i();
            } else if (s != 2) {
                if (s == 3 && h.f53527b == 8) {
                    this.f53788a = EnumC17028hl.m20260a(gzVar.mo19662s());
                    gzVar.mo19669i();
                }
                C17017ha.m20312a(gzVar, h.f53527b);
                gzVar.mo19669i();
            } else {
                if (h.f53527b == 15) {
                    C17009gw l = gzVar.mo19633l();
                    this.f53790a = new ArrayList(l.f53530b);
                    for (int i = 0; i < l.f53530b; i++) {
                        C17033hq hqVar = new C17033hq();
                        hqVar.mo19720a(gzVar);
                        this.f53790a.add(hqVar);
                    }
                    gzVar.mo19667m();
                    gzVar.mo19669i();
                }
                C17017ha.m20312a(gzVar, h.f53527b);
                gzVar.mo19669i();
            }
        }
        gzVar.mo19671g();
        if (m20244a()) {
            m20245a();
            return;
        }
        throw new C17074jc("Required field 'version' was not found in serialized data! Struct: " + toString());
    }

    /* renamed from: a */
    public void m20241a(boolean z) {
        this.f53789a.set(0, z);
    }

    /* renamed from: a */
    public boolean m20244a() {
        return this.f53789a.get(0);
    }

    /* renamed from: a */
    public boolean m20242a(C17031ho hoVar) {
        if (hoVar == null || this.f53787a != hoVar.f53787a) {
            return false;
        }
        boolean b = m20240b();
        boolean b2 = hoVar.m20240b();
        if ((b || b2) && (!b || !b2 || !this.f53790a.equals(hoVar.f53790a))) {
            return false;
        }
        boolean c = m20239c();
        boolean c2 = hoVar.m20239c();
        if (c || c2) {
            return c && c2 && this.f53788a.equals(hoVar.f53788a);
        }
        return true;
    }

    @Override // com.xiaomi.push.AbstractC17060iq
    /* renamed from: b */
    public void mo19719b(AbstractC17015gz gzVar) {
        m20245a();
        gzVar.mo19685a(f53783b);
        gzVar.mo19688a(f53784c);
        gzVar.mo19690a(this.f53787a);
        gzVar.mo19679b();
        if (this.f53790a != null) {
            gzVar.mo19688a(f53785d);
            gzVar.mo19687a(new C17009gw((byte) 12, this.f53790a.size()));
            for (C17033hq hqVar : this.f53790a) {
                hqVar.mo19719b(gzVar);
            }
            gzVar.mo19673e();
            gzVar.mo19679b();
        }
        if (this.f53788a != null && m20239c()) {
            gzVar.mo19688a(f53786e);
            gzVar.mo19690a(this.f53788a.m20261a());
            gzVar.mo19679b();
        }
        gzVar.mo19677c();
        gzVar.mo19692a();
    }

    /* renamed from: b */
    public boolean m20240b() {
        return this.f53790a != null;
    }

    /* renamed from: c */
    public boolean m20239c() {
        return this.f53788a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C17031ho)) {
            return m20242a((C17031ho) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NormalConfig(");
        sb.append("version:");
        sb.append(this.f53787a);
        sb.append(", ");
        sb.append("configItems:");
        List<C17033hq> list = this.f53790a;
        if (list == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(list);
        }
        if (m20239c()) {
            sb.append(", ");
            sb.append("type:");
            EnumC17028hl hlVar = this.f53788a;
            if (hlVar == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(hlVar);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
