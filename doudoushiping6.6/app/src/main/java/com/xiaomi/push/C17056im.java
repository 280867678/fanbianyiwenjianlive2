package com.xiaomi.push;

import com.amazonaws.services.p092s3.internal.Constants;
import java.io.Serializable;
import java.util.BitSet;

/* renamed from: com.xiaomi.push.im */
/* loaded from: classes3.dex */
public class C17056im implements AbstractC17060iq<C17056im, Object>, Serializable, Cloneable {

    /* renamed from: f */
    private static final C17019hc f54322f = new C17019hc("XmPushActionUnRegistrationResult");

    /* renamed from: g */
    private static final C17008gv f54323g = new C17008gv("", (byte) 11, 1);

    /* renamed from: h */
    private static final C17008gv f54324h = new C17008gv("", (byte) 12, 2);

    /* renamed from: i */
    private static final C17008gv f54325i = new C17008gv("", (byte) 11, 3);

    /* renamed from: j */
    private static final C17008gv f54326j = new C17008gv("", (byte) 11, 4);

    /* renamed from: k */
    private static final C17008gv f54327k = new C17008gv("", (byte) 10, 6);

    /* renamed from: l */
    private static final C17008gv f54328l = new C17008gv("", (byte) 11, 7);

    /* renamed from: m */
    private static final C17008gv f54329m = new C17008gv("", (byte) 11, 8);

    /* renamed from: n */
    private static final C17008gv f54330n = new C17008gv("", (byte) 10, 9);

    /* renamed from: o */
    private static final C17008gv f54331o = new C17008gv("", (byte) 10, 10);

    /* renamed from: a */
    public long f54332a;

    /* renamed from: a */
    public C17037hu f54333a;

    /* renamed from: a */
    public String f54334a;

    /* renamed from: a */
    private BitSet f54335a = new BitSet(3);

    /* renamed from: b */
    public long f54336b;

    /* renamed from: b */
    public String f54337b;

    /* renamed from: c */
    public long f54338c;

    /* renamed from: c */
    public String f54339c;

    /* renamed from: d */
    public String f54340d;

    /* renamed from: e */
    public String f54341e;

    /* renamed from: a */
    public int compareTo(C17056im imVar) {
        int a;
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        int a8;
        int a9;
        if (!getClass().equals(imVar.getClass())) {
            return getClass().getName().compareTo(imVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m19768a()).compareTo(Boolean.valueOf(imVar.m19768a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m19768a() && (a9 = C17002gq.m20334a(this.f54334a, imVar.f54334a)) != 0) {
            return a9;
        }
        int compareTo2 = Boolean.valueOf(m19764b()).compareTo(Boolean.valueOf(imVar.m19764b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m19764b() && (a8 = C17002gq.m20335a(this.f54333a, imVar.f54333a)) != 0) {
            return a8;
        }
        int compareTo3 = Boolean.valueOf(m19762c()).compareTo(Boolean.valueOf(imVar.m19762c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m19762c() && (a7 = C17002gq.m20334a(this.f54337b, imVar.f54337b)) != 0) {
            return a7;
        }
        int compareTo4 = Boolean.valueOf(m19760d()).compareTo(Boolean.valueOf(imVar.m19760d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (m19760d() && (a6 = C17002gq.m20334a(this.f54339c, imVar.f54339c)) != 0) {
            return a6;
        }
        int compareTo5 = Boolean.valueOf(m19759e()).compareTo(Boolean.valueOf(imVar.m19759e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (m19759e() && (a5 = C17002gq.m20336a(this.f54332a, imVar.f54332a)) != 0) {
            return a5;
        }
        int compareTo6 = Boolean.valueOf(m19758f()).compareTo(Boolean.valueOf(imVar.m19758f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (m19758f() && (a4 = C17002gq.m20334a(this.f54340d, imVar.f54340d)) != 0) {
            return a4;
        }
        int compareTo7 = Boolean.valueOf(m19757g()).compareTo(Boolean.valueOf(imVar.m19757g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (m19757g() && (a3 = C17002gq.m20334a(this.f54341e, imVar.f54341e)) != 0) {
            return a3;
        }
        int compareTo8 = Boolean.valueOf(m19756h()).compareTo(Boolean.valueOf(imVar.m19756h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (m19756h() && (a2 = C17002gq.m20336a(this.f54336b, imVar.f54336b)) != 0) {
            return a2;
        }
        int compareTo9 = Boolean.valueOf(m19755i()).compareTo(Boolean.valueOf(imVar.m19755i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (!m19755i() || (a = C17002gq.m20336a(this.f54338c, imVar.f54338c)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public String m19770a() {
        return this.f54341e;
    }

    /* renamed from: a */
    public void m19769a() {
        if (this.f54337b == null) {
            throw new C17074jc("Required field 'id' was not present! Struct: " + toString());
        } else if (this.f54339c == null) {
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
                if (m19759e()) {
                    m19769a();
                    return;
                }
                throw new C17074jc("Required field 'errorCode' was not found in serialized data! Struct: " + toString());
            }
            switch (h.f53528c) {
                case 1:
                    if (h.f53527b == 11) {
                        this.f54334a = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 2:
                    if (h.f53527b == 12) {
                        this.f54333a = new C17037hu();
                        this.f54333a.mo19720a(gzVar);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 3:
                    if (h.f53527b == 11) {
                        this.f54337b = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 4:
                    if (h.f53527b == 11) {
                        this.f54339c = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 6:
                    if (h.f53527b == 10) {
                        this.f54332a = gzVar.mo19661t();
                        m19765a(true);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 7:
                    if (h.f53527b == 11) {
                        this.f54340d = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 8:
                    if (h.f53527b == 11) {
                        this.f54341e = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 9:
                    if (h.f53527b == 10) {
                        this.f54336b = gzVar.mo19661t();
                        m19763b(true);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 10:
                    if (h.f53527b == 10) {
                        this.f54338c = gzVar.mo19661t();
                        m19761c(true);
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
    public void m19765a(boolean z) {
        this.f54335a.set(0, z);
    }

    /* renamed from: a */
    public boolean m19768a() {
        return this.f54334a != null;
    }

    /* renamed from: a */
    public boolean m19766a(C17056im imVar) {
        if (imVar == null) {
            return false;
        }
        boolean a = m19768a();
        boolean a2 = imVar.m19768a();
        if ((a || a2) && (!a || !a2 || !this.f54334a.equals(imVar.f54334a))) {
            return false;
        }
        boolean b = m19764b();
        boolean b2 = imVar.m19764b();
        if ((b || b2) && (!b || !b2 || !this.f54333a.m20139a(imVar.f54333a))) {
            return false;
        }
        boolean c = m19762c();
        boolean c2 = imVar.m19762c();
        if ((c || c2) && (!c || !c2 || !this.f54337b.equals(imVar.f54337b))) {
            return false;
        }
        boolean d = m19760d();
        boolean d2 = imVar.m19760d();
        if (((d || d2) && (!d || !d2 || !this.f54339c.equals(imVar.f54339c))) || this.f54332a != imVar.f54332a) {
            return false;
        }
        boolean f = m19758f();
        boolean f2 = imVar.m19758f();
        if ((f || f2) && (!f || !f2 || !this.f54340d.equals(imVar.f54340d))) {
            return false;
        }
        boolean g = m19757g();
        boolean g2 = imVar.m19757g();
        if ((g || g2) && (!g || !g2 || !this.f54341e.equals(imVar.f54341e))) {
            return false;
        }
        boolean h = m19756h();
        boolean h2 = imVar.m19756h();
        if ((h || h2) && (!h || !h2 || this.f54336b != imVar.f54336b)) {
            return false;
        }
        boolean i = m19755i();
        boolean i2 = imVar.m19755i();
        if (i || i2) {
            return i && i2 && this.f54338c == imVar.f54338c;
        }
        return true;
    }

    @Override // com.xiaomi.push.AbstractC17060iq
    /* renamed from: b */
    public void mo19719b(AbstractC17015gz gzVar) {
        m19769a();
        gzVar.mo19685a(f54322f);
        if (this.f54334a != null && m19768a()) {
            gzVar.mo19688a(f54323g);
            gzVar.mo19684a(this.f54334a);
            gzVar.mo19679b();
        }
        if (this.f54333a != null && m19764b()) {
            gzVar.mo19688a(f54324h);
            this.f54333a.mo19719b(gzVar);
            gzVar.mo19679b();
        }
        if (this.f54337b != null) {
            gzVar.mo19688a(f54325i);
            gzVar.mo19684a(this.f54337b);
            gzVar.mo19679b();
        }
        if (this.f54339c != null) {
            gzVar.mo19688a(f54326j);
            gzVar.mo19684a(this.f54339c);
            gzVar.mo19679b();
        }
        gzVar.mo19688a(f54327k);
        gzVar.mo19689a(this.f54332a);
        gzVar.mo19679b();
        if (this.f54340d != null && m19758f()) {
            gzVar.mo19688a(f54328l);
            gzVar.mo19684a(this.f54340d);
            gzVar.mo19679b();
        }
        if (this.f54341e != null && m19757g()) {
            gzVar.mo19688a(f54329m);
            gzVar.mo19684a(this.f54341e);
            gzVar.mo19679b();
        }
        if (m19756h()) {
            gzVar.mo19688a(f54330n);
            gzVar.mo19689a(this.f54336b);
            gzVar.mo19679b();
        }
        if (m19755i()) {
            gzVar.mo19688a(f54331o);
            gzVar.mo19689a(this.f54338c);
            gzVar.mo19679b();
        }
        gzVar.mo19677c();
        gzVar.mo19692a();
    }

    /* renamed from: b */
    public void m19763b(boolean z) {
        this.f54335a.set(1, z);
    }

    /* renamed from: b */
    public boolean m19764b() {
        return this.f54333a != null;
    }

    /* renamed from: c */
    public void m19761c(boolean z) {
        this.f54335a.set(2, z);
    }

    /* renamed from: c */
    public boolean m19762c() {
        return this.f54337b != null;
    }

    /* renamed from: d */
    public boolean m19760d() {
        return this.f54339c != null;
    }

    /* renamed from: e */
    public boolean m19759e() {
        return this.f54335a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C17056im)) {
            return m19766a((C17056im) obj);
        }
        return false;
    }

    /* renamed from: f */
    public boolean m19758f() {
        return this.f54340d != null;
    }

    /* renamed from: g */
    public boolean m19757g() {
        return this.f54341e != null;
    }

    /* renamed from: h */
    public boolean m19756h() {
        return this.f54335a.get(1);
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: i */
    public boolean m19755i() {
        return this.f54335a.get(2);
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionUnRegistrationResult(");
        if (m19768a()) {
            sb.append("debug:");
            String str = this.f54334a;
            if (str == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m19764b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            C17037hu huVar = this.f54333a;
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
        String str2 = this.f54337b;
        if (str2 == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f54339c;
        if (str3 == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("errorCode:");
        sb.append(this.f54332a);
        if (m19758f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f54340d;
            if (str4 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str4);
            }
        }
        if (m19757g()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f54341e;
            if (str5 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str5);
            }
        }
        if (m19756h()) {
            sb.append(", ");
            sb.append("unRegisteredAt:");
            sb.append(this.f54336b);
        }
        if (m19755i()) {
            sb.append(", ");
            sb.append("costTime:");
            sb.append(this.f54338c);
        }
        sb.append(")");
        return sb.toString();
    }
}
