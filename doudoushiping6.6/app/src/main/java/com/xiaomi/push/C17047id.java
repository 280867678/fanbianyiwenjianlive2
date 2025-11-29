package com.xiaomi.push;

import com.amazonaws.services.p092s3.internal.Constants;
import com.umeng.commonsdk.proguard.C16075n;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.xiaomi.push.id */
/* loaded from: classes3.dex */
public class C17047id implements AbstractC17060iq<C17047id, Object>, Serializable, Cloneable {

    /* renamed from: b */
    private static final C17019hc f54084b = new C17019hc("XmPushActionNormalConfig");

    /* renamed from: c */
    private static final C17008gv f54085c = new C17008gv("", C16075n.f50006m, 1);

    /* renamed from: a */
    public List<C17031ho> f54086a;

    /* renamed from: a */
    public int compareTo(C17047id idVar) {
        int a;
        if (!getClass().equals(idVar.getClass())) {
            return getClass().getName().compareTo(idVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m19982a()).compareTo(Boolean.valueOf(idVar.m19982a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (!m19982a() || (a = C17002gq.m20330a(this.f54086a, idVar.f54086a)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public List<C17031ho> m19984a() {
        return this.f54086a;
    }

    /* renamed from: a */
    public void m19983a() {
        if (this.f54086a == null) {
            throw new C17074jc("Required field 'normalConfigs' was not present! Struct: " + toString());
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
                m19983a();
                return;
            }
            if (h.f53528c == 1 && h.f53527b == 15) {
                C17009gw l = gzVar.mo19633l();
                this.f54086a = new ArrayList(l.f53530b);
                for (int i = 0; i < l.f53530b; i++) {
                    C17031ho hoVar = new C17031ho();
                    hoVar.mo19720a(gzVar);
                    this.f54086a.add(hoVar);
                }
                gzVar.mo19667m();
            } else {
                C17017ha.m20312a(gzVar, h.f53527b);
            }
            gzVar.mo19669i();
        }
    }

    /* renamed from: a */
    public boolean m19982a() {
        return this.f54086a != null;
    }

    /* renamed from: a */
    public boolean m19980a(C17047id idVar) {
        if (idVar == null) {
            return false;
        }
        boolean a = m19982a();
        boolean a2 = idVar.m19982a();
        if (a || a2) {
            return a && a2 && this.f54086a.equals(idVar.f54086a);
        }
        return true;
    }

    @Override // com.xiaomi.push.AbstractC17060iq
    /* renamed from: b */
    public void mo19719b(AbstractC17015gz gzVar) {
        m19983a();
        gzVar.mo19685a(f54084b);
        if (this.f54086a != null) {
            gzVar.mo19688a(f54085c);
            gzVar.mo19687a(new C17009gw((byte) 12, this.f54086a.size()));
            for (C17031ho hoVar : this.f54086a) {
                hoVar.mo19719b(gzVar);
            }
            gzVar.mo19673e();
            gzVar.mo19679b();
        }
        gzVar.mo19677c();
        gzVar.mo19692a();
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C17047id)) {
            return m19980a((C17047id) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("XmPushActionNormalConfig(");
        sb.append("normalConfigs:");
        List<C17031ho> list = this.f54086a;
        if (list == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(list);
        }
        sb.append(")");
        return sb.toString();
    }
}
