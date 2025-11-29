package com.xiaomi.push;

import com.amazonaws.services.p092s3.internal.Constants;
import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.xiaomi.push.hw */
/* loaded from: classes3.dex */
public class C17039hw implements AbstractC17060iq<C17039hw, Object>, Serializable, Cloneable {

    /* renamed from: h */
    private static final C17019hc f53986h = new C17019hc("XmPushActionAckNotification");

    /* renamed from: i */
    private static final C17008gv f53987i = new C17008gv("", (byte) 11, 1);

    /* renamed from: j */
    private static final C17008gv f53988j = new C17008gv("", (byte) 12, 2);

    /* renamed from: k */
    private static final C17008gv f53989k = new C17008gv("", (byte) 11, 3);

    /* renamed from: l */
    private static final C17008gv f53990l = new C17008gv("", (byte) 11, 4);

    /* renamed from: m */
    private static final C17008gv f53991m = new C17008gv("", (byte) 11, 5);

    /* renamed from: n */
    private static final C17008gv f53992n = new C17008gv("", (byte) 10, 7);

    /* renamed from: o */
    private static final C17008gv f53993o = new C17008gv("", (byte) 11, 8);

    /* renamed from: p */
    private static final C17008gv f53994p = new C17008gv("", (byte) 13, 9);

    /* renamed from: q */
    private static final C17008gv f53995q = new C17008gv("", (byte) 11, 10);

    /* renamed from: r */
    private static final C17008gv f53996r = new C17008gv("", (byte) 11, 11);

    /* renamed from: a */
    public C17037hu f53998a;

    /* renamed from: a */
    public String f53999a;

    /* renamed from: a */
    public Map<String, String> f54001a;

    /* renamed from: b */
    public String f54002b;

    /* renamed from: c */
    public String f54003c;

    /* renamed from: d */
    public String f54004d;

    /* renamed from: e */
    public String f54005e;

    /* renamed from: f */
    public String f54006f;

    /* renamed from: g */
    public String f54007g;

    /* renamed from: a */
    private BitSet f54000a = new BitSet(1);

    /* renamed from: a */
    public long f53997a = 0;

    /* renamed from: a */
    public int compareTo(C17039hw hwVar) {
        int a;
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        int a8;
        int a9;
        int a10;
        if (!getClass().equals(hwVar.getClass())) {
            return getClass().getName().compareTo(hwVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m20094a()).compareTo(Boolean.valueOf(hwVar.m20094a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m20094a() && (a10 = C17002gq.m20334a(this.f53999a, hwVar.f53999a)) != 0) {
            return a10;
        }
        int compareTo2 = Boolean.valueOf(m20086b()).compareTo(Boolean.valueOf(hwVar.m20086b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m20086b() && (a9 = C17002gq.m20335a(this.f53998a, hwVar.f53998a)) != 0) {
            return a9;
        }
        int compareTo3 = Boolean.valueOf(m20084c()).compareTo(Boolean.valueOf(hwVar.m20084c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m20084c() && (a8 = C17002gq.m20334a(this.f54002b, hwVar.f54002b)) != 0) {
            return a8;
        }
        int compareTo4 = Boolean.valueOf(m20082d()).compareTo(Boolean.valueOf(hwVar.m20082d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (m20082d() && (a7 = C17002gq.m20334a(this.f54003c, hwVar.f54003c)) != 0) {
            return a7;
        }
        int compareTo5 = Boolean.valueOf(m20080e()).compareTo(Boolean.valueOf(hwVar.m20080e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (m20080e() && (a6 = C17002gq.m20334a(this.f54004d, hwVar.f54004d)) != 0) {
            return a6;
        }
        int compareTo6 = Boolean.valueOf(m20078f()).compareTo(Boolean.valueOf(hwVar.m20078f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (m20078f() && (a5 = C17002gq.m20336a(this.f53997a, hwVar.f53997a)) != 0) {
            return a5;
        }
        int compareTo7 = Boolean.valueOf(m20077g()).compareTo(Boolean.valueOf(hwVar.m20077g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (m20077g() && (a4 = C17002gq.m20334a(this.f54005e, hwVar.f54005e)) != 0) {
            return a4;
        }
        int compareTo8 = Boolean.valueOf(m20076h()).compareTo(Boolean.valueOf(hwVar.m20076h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (m20076h() && (a3 = C17002gq.m20329a(this.f54001a, hwVar.f54001a)) != 0) {
            return a3;
        }
        int compareTo9 = Boolean.valueOf(m20075i()).compareTo(Boolean.valueOf(hwVar.m20075i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (m20075i() && (a2 = C17002gq.m20334a(this.f54006f, hwVar.f54006f)) != 0) {
            return a2;
        }
        int compareTo10 = Boolean.valueOf(m20074j()).compareTo(Boolean.valueOf(hwVar.m20074j()));
        if (compareTo10 != 0) {
            return compareTo10;
        }
        if (!m20074j() || (a = C17002gq.m20334a(this.f54007g, hwVar.f54007g)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public C17039hw m20093a(long j) {
        this.f53997a = j;
        m20088a(true);
        return this;
    }

    /* renamed from: a */
    public C17039hw m20092a(C17037hu huVar) {
        this.f53998a = huVar;
        return this;
    }

    /* renamed from: a */
    public C17039hw m20089a(String str) {
        this.f54002b = str;
        return this;
    }

    /* renamed from: a */
    public String m20097a() {
        return this.f54002b;
    }

    /* renamed from: a */
    public Map<String, String> m20096a() {
        return this.f54001a;
    }

    /* renamed from: a */
    public void m20095a() {
        if (this.f54002b == null) {
            throw new C17074jc("Required field 'id' was not present! Struct: " + toString());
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
                m20095a();
                return;
            }
            switch (h.f53528c) {
                case 1:
                    if (h.f53527b == 11) {
                        this.f53999a = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 2:
                    if (h.f53527b == 12) {
                        this.f53998a = new C17037hu();
                        this.f53998a.mo19720a(gzVar);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 3:
                    if (h.f53527b == 11) {
                        this.f54002b = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 4:
                    if (h.f53527b == 11) {
                        this.f54003c = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 5:
                    if (h.f53527b == 11) {
                        this.f54004d = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 7:
                    if (h.f53527b == 10) {
                        this.f53997a = gzVar.mo19661t();
                        m20088a(true);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 8:
                    if (h.f53527b == 11) {
                        this.f54005e = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 9:
                    if (h.f53527b == 13) {
                        C17014gy j = gzVar.mo19634j();
                        this.f54001a = new HashMap(j.f53538c * 2);
                        for (int i = 0; i < j.f53538c; i++) {
                            this.f54001a.put(gzVar.mo19631v(), gzVar.mo19631v());
                        }
                        gzVar.mo19668k();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 10:
                    if (h.f53527b == 11) {
                        this.f54006f = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 11:
                    if (h.f53527b == 11) {
                        this.f54007g = gzVar.mo19631v();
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
    public void m20088a(boolean z) {
        this.f54000a.set(0, z);
    }

    /* renamed from: a */
    public boolean m20094a() {
        return this.f53999a != null;
    }

    /* renamed from: a */
    public boolean m20090a(C17039hw hwVar) {
        if (hwVar == null) {
            return false;
        }
        boolean a = m20094a();
        boolean a2 = hwVar.m20094a();
        if ((a || a2) && (!a || !a2 || !this.f53999a.equals(hwVar.f53999a))) {
            return false;
        }
        boolean b = m20086b();
        boolean b2 = hwVar.m20086b();
        if ((b || b2) && (!b || !b2 || !this.f53998a.m20139a(hwVar.f53998a))) {
            return false;
        }
        boolean c = m20084c();
        boolean c2 = hwVar.m20084c();
        if ((c || c2) && (!c || !c2 || !this.f54002b.equals(hwVar.f54002b))) {
            return false;
        }
        boolean d = m20082d();
        boolean d2 = hwVar.m20082d();
        if ((d || d2) && (!d || !d2 || !this.f54003c.equals(hwVar.f54003c))) {
            return false;
        }
        boolean e = m20080e();
        boolean e2 = hwVar.m20080e();
        if ((e || e2) && (!e || !e2 || !this.f54004d.equals(hwVar.f54004d))) {
            return false;
        }
        boolean f = m20078f();
        boolean f2 = hwVar.m20078f();
        if ((f || f2) && (!f || !f2 || this.f53997a != hwVar.f53997a)) {
            return false;
        }
        boolean g = m20077g();
        boolean g2 = hwVar.m20077g();
        if ((g || g2) && (!g || !g2 || !this.f54005e.equals(hwVar.f54005e))) {
            return false;
        }
        boolean h = m20076h();
        boolean h2 = hwVar.m20076h();
        if ((h || h2) && (!h || !h2 || !this.f54001a.equals(hwVar.f54001a))) {
            return false;
        }
        boolean i = m20075i();
        boolean i2 = hwVar.m20075i();
        if ((i || i2) && (!i || !i2 || !this.f54006f.equals(hwVar.f54006f))) {
            return false;
        }
        boolean j = m20074j();
        boolean j2 = hwVar.m20074j();
        if (j || j2) {
            return j && j2 && this.f54007g.equals(hwVar.f54007g);
        }
        return true;
    }

    /* renamed from: b */
    public C17039hw m20085b(String str) {
        this.f54003c = str;
        return this;
    }

    /* renamed from: b */
    public String m20087b() {
        return this.f54004d;
    }

    @Override // com.xiaomi.push.AbstractC17060iq
    /* renamed from: b */
    public void mo19719b(AbstractC17015gz gzVar) {
        m20095a();
        gzVar.mo19685a(f53986h);
        if (this.f53999a != null && m20094a()) {
            gzVar.mo19688a(f53987i);
            gzVar.mo19684a(this.f53999a);
            gzVar.mo19679b();
        }
        if (this.f53998a != null && m20086b()) {
            gzVar.mo19688a(f53988j);
            this.f53998a.mo19719b(gzVar);
            gzVar.mo19679b();
        }
        if (this.f54002b != null) {
            gzVar.mo19688a(f53989k);
            gzVar.mo19684a(this.f54002b);
            gzVar.mo19679b();
        }
        if (this.f54003c != null && m20082d()) {
            gzVar.mo19688a(f53990l);
            gzVar.mo19684a(this.f54003c);
            gzVar.mo19679b();
        }
        if (this.f54004d != null && m20080e()) {
            gzVar.mo19688a(f53991m);
            gzVar.mo19684a(this.f54004d);
            gzVar.mo19679b();
        }
        if (m20078f()) {
            gzVar.mo19688a(f53992n);
            gzVar.mo19689a(this.f53997a);
            gzVar.mo19679b();
        }
        if (this.f54005e != null && m20077g()) {
            gzVar.mo19688a(f53993o);
            gzVar.mo19684a(this.f54005e);
            gzVar.mo19679b();
        }
        if (this.f54001a != null && m20076h()) {
            gzVar.mo19688a(f53994p);
            gzVar.mo19686a(new C17014gy((byte) 11, (byte) 11, this.f54001a.size()));
            for (Map.Entry<String, String> entry : this.f54001a.entrySet()) {
                gzVar.mo19684a(entry.getKey());
                gzVar.mo19684a(entry.getValue());
            }
            gzVar.mo19675d();
            gzVar.mo19679b();
        }
        if (this.f54006f != null && m20075i()) {
            gzVar.mo19688a(f53995q);
            gzVar.mo19684a(this.f54006f);
            gzVar.mo19679b();
        }
        if (this.f54007g != null && m20074j()) {
            gzVar.mo19688a(f53996r);
            gzVar.mo19684a(this.f54007g);
            gzVar.mo19679b();
        }
        gzVar.mo19677c();
        gzVar.mo19692a();
    }

    /* renamed from: b */
    public boolean m20086b() {
        return this.f53998a != null;
    }

    /* renamed from: c */
    public C17039hw m20083c(String str) {
        this.f54004d = str;
        return this;
    }

    /* renamed from: c */
    public boolean m20084c() {
        return this.f54002b != null;
    }

    /* renamed from: d */
    public C17039hw m20081d(String str) {
        this.f54005e = str;
        return this;
    }

    /* renamed from: d */
    public boolean m20082d() {
        return this.f54003c != null;
    }

    /* renamed from: e */
    public C17039hw m20079e(String str) {
        this.f54006f = str;
        return this;
    }

    /* renamed from: e */
    public boolean m20080e() {
        return this.f54004d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C17039hw)) {
            return m20090a((C17039hw) obj);
        }
        return false;
    }

    /* renamed from: f */
    public boolean m20078f() {
        return this.f54000a.get(0);
    }

    /* renamed from: g */
    public boolean m20077g() {
        return this.f54005e != null;
    }

    /* renamed from: h */
    public boolean m20076h() {
        return this.f54001a != null;
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: i */
    public boolean m20075i() {
        return this.f54006f != null;
    }

    /* renamed from: j */
    public boolean m20074j() {
        return this.f54007g != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionAckNotification(");
        if (m20094a()) {
            sb.append("debug:");
            String str = this.f53999a;
            if (str == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m20086b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            C17037hu huVar = this.f53998a;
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
        String str2 = this.f54002b;
        if (str2 == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str2);
        }
        if (m20082d()) {
            sb.append(", ");
            sb.append("appId:");
            String str3 = this.f54003c;
            if (str3 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str3);
            }
        }
        if (m20080e()) {
            sb.append(", ");
            sb.append("type:");
            String str4 = this.f54004d;
            if (str4 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str4);
            }
        }
        if (m20078f()) {
            sb.append(", ");
            sb.append("errorCode:");
            sb.append(this.f53997a);
        }
        if (m20077g()) {
            sb.append(", ");
            sb.append("reason:");
            String str5 = this.f54005e;
            if (str5 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str5);
            }
        }
        if (m20076h()) {
            sb.append(", ");
            sb.append("extra:");
            Map<String, String> map = this.f54001a;
            if (map == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(map);
            }
        }
        if (m20075i()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f54006f;
            if (str6 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str6);
            }
        }
        if (m20074j()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f54007g;
            if (str7 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str7);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
