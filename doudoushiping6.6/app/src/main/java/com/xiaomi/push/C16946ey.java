package com.xiaomi.push;

import com.amazonaws.services.p092s3.internal.Constants;
import com.umeng.commonsdk.proguard.C16075n;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.xiaomi.push.ey */
/* loaded from: classes5.dex */
public class C16946ey implements AbstractC17060iq<C16946ey, Object>, Serializable, Cloneable {

    /* renamed from: c */
    private static final C17019hc f53314c = new C17019hc("StatsEvents");

    /* renamed from: d */
    private static final C17008gv f53315d = new C17008gv("", (byte) 11, 1);

    /* renamed from: e */
    private static final C17008gv f53316e = new C17008gv("", (byte) 11, 2);

    /* renamed from: f */
    private static final C17008gv f53317f = new C17008gv("", C16075n.f50006m, 3);

    /* renamed from: a */
    public String f53318a;

    /* renamed from: a */
    public List<C16945ex> f53319a;

    /* renamed from: b */
    public String f53320b;

    public C16946ey() {
    }

    public C16946ey(String str, List<C16945ex> list) {
        this();
        this.f53318a = str;
        this.f53319a = list;
    }

    /* renamed from: a */
    public int compareTo(C16946ey eyVar) {
        int a;
        int a2;
        int a3;
        if (!getClass().equals(eyVar.getClass())) {
            return getClass().getName().compareTo(eyVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m20599a()).compareTo(Boolean.valueOf(eyVar.m20599a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m20599a() && (a3 = C17002gq.m20334a(this.f53318a, eyVar.f53318a)) != 0) {
            return a3;
        }
        int compareTo2 = Boolean.valueOf(m20595b()).compareTo(Boolean.valueOf(eyVar.m20595b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m20595b() && (a2 = C17002gq.m20334a(this.f53320b, eyVar.f53320b)) != 0) {
            return a2;
        }
        int compareTo3 = Boolean.valueOf(m20594c()).compareTo(Boolean.valueOf(eyVar.m20594c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (!m20594c() || (a = C17002gq.m20330a(this.f53319a, eyVar.f53319a)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public C16946ey m20596a(String str) {
        this.f53320b = str;
        return this;
    }

    /* renamed from: a */
    public void m20600a() {
        if (this.f53318a == null) {
            throw new C17074jc("Required field 'uuid' was not present! Struct: " + toString());
        } else if (this.f53319a == null) {
            throw new C17074jc("Required field 'events' was not present! Struct: " + toString());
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
                m20600a();
                return;
            }
            short s = h.f53528c;
            if (s == 1) {
                if (h.f53527b == 11) {
                    this.f53318a = gzVar.mo19631v();
                    gzVar.mo19669i();
                }
                C17017ha.m20312a(gzVar, h.f53527b);
                gzVar.mo19669i();
            } else if (s != 2) {
                if (s == 3 && h.f53527b == 15) {
                    C17009gw l = gzVar.mo19633l();
                    this.f53319a = new ArrayList(l.f53530b);
                    for (int i = 0; i < l.f53530b; i++) {
                        C16945ex exVar = new C16945ex();
                        exVar.mo19720a(gzVar);
                        this.f53319a.add(exVar);
                    }
                    gzVar.mo19667m();
                    gzVar.mo19669i();
                }
                C17017ha.m20312a(gzVar, h.f53527b);
                gzVar.mo19669i();
            } else {
                if (h.f53527b == 11) {
                    this.f53320b = gzVar.mo19631v();
                    gzVar.mo19669i();
                }
                C17017ha.m20312a(gzVar, h.f53527b);
                gzVar.mo19669i();
            }
        }
    }

    /* renamed from: a */
    public boolean m20599a() {
        return this.f53318a != null;
    }

    /* renamed from: a */
    public boolean m20597a(C16946ey eyVar) {
        if (eyVar == null) {
            return false;
        }
        boolean a = m20599a();
        boolean a2 = eyVar.m20599a();
        if ((a || a2) && (!a || !a2 || !this.f53318a.equals(eyVar.f53318a))) {
            return false;
        }
        boolean b = m20595b();
        boolean b2 = eyVar.m20595b();
        if ((b || b2) && (!b || !b2 || !this.f53320b.equals(eyVar.f53320b))) {
            return false;
        }
        boolean c = m20594c();
        boolean c2 = eyVar.m20594c();
        if (c || c2) {
            return c && c2 && this.f53319a.equals(eyVar.f53319a);
        }
        return true;
    }

    @Override // com.xiaomi.push.AbstractC17060iq
    /* renamed from: b */
    public void mo19719b(AbstractC17015gz gzVar) {
        m20600a();
        gzVar.mo19685a(f53314c);
        if (this.f53318a != null) {
            gzVar.mo19688a(f53315d);
            gzVar.mo19684a(this.f53318a);
            gzVar.mo19679b();
        }
        if (this.f53320b != null && m20595b()) {
            gzVar.mo19688a(f53316e);
            gzVar.mo19684a(this.f53320b);
            gzVar.mo19679b();
        }
        if (this.f53319a != null) {
            gzVar.mo19688a(f53317f);
            gzVar.mo19687a(new C17009gw((byte) 12, this.f53319a.size()));
            for (C16945ex exVar : this.f53319a) {
                exVar.mo19719b(gzVar);
            }
            gzVar.mo19673e();
            gzVar.mo19679b();
        }
        gzVar.mo19677c();
        gzVar.mo19692a();
    }

    /* renamed from: b */
    public boolean m20595b() {
        return this.f53320b != null;
    }

    /* renamed from: c */
    public boolean m20594c() {
        return this.f53319a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C16946ey)) {
            return m20597a((C16946ey) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("StatsEvents(");
        sb.append("uuid:");
        String str = this.f53318a;
        if (str == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str);
        }
        if (m20595b()) {
            sb.append(", ");
            sb.append("operator:");
            String str2 = this.f53320b;
            if (str2 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str2);
            }
        }
        sb.append(", ");
        sb.append("events:");
        List<C16945ex> list = this.f53319a;
        if (list == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(list);
        }
        sb.append(")");
        return sb.toString();
    }
}
