package d.l.c;

import java.io.Serializable;
import java.util.BitSet;

/* loaded from: classes.dex */
public class w7 implements a8<w7, Object>, Serializable, Cloneable {

    /* renamed from: k  reason: collision with root package name */
    private static final r8 f10977k = new r8("XmPushActionUnRegistrationResult");
    private static final i8 l = new i8("", (byte) 11, 1);
    private static final i8 m = new i8("", (byte) 12, 2);
    private static final i8 n = new i8("", (byte) 11, 3);
    private static final i8 o = new i8("", (byte) 11, 4);
    private static final i8 p = new i8("", (byte) 10, 6);
    private static final i8 q = new i8("", (byte) 11, 7);
    private static final i8 r = new i8("", (byte) 11, 8);
    private static final i8 s = new i8("", (byte) 10, 9);
    private static final i8 t = new i8("", (byte) 10, 10);

    /* renamed from: a  reason: collision with root package name */
    public String f10978a;

    /* renamed from: b  reason: collision with root package name */
    public d7 f10979b;

    /* renamed from: c  reason: collision with root package name */
    public String f10980c;

    /* renamed from: d  reason: collision with root package name */
    public String f10981d;

    /* renamed from: e  reason: collision with root package name */
    public long f10982e;

    /* renamed from: f  reason: collision with root package name */
    public String f10983f;

    /* renamed from: g  reason: collision with root package name */
    public String f10984g;

    /* renamed from: h  reason: collision with root package name */
    public long f10985h;

    /* renamed from: i  reason: collision with root package name */
    public long f10986i;

    /* renamed from: j  reason: collision with root package name */
    private BitSet f10987j = new BitSet(3);

    /* renamed from: a */
    public int compareTo(w7 w7Var) {
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        int a8;
        int a9;
        int a10;
        if (!w7.class.equals(w7Var.getClass())) {
            return w7.class.getName().compareTo(w7Var.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m5966a()).compareTo(Boolean.valueOf(w7Var.m5966a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m5966a() && (a10 = b8.a(this.f10978a, w7Var.f10978a)) != 0) {
            return a10;
        }
        int compareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(w7Var.b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (b() && (a9 = b8.a(this.f10979b, w7Var.f10979b)) != 0) {
            return a9;
        }
        int compareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(w7Var.c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (c() && (a8 = b8.a(this.f10980c, w7Var.f10980c)) != 0) {
            return a8;
        }
        int compareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(w7Var.d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (d() && (a7 = b8.a(this.f10981d, w7Var.f10981d)) != 0) {
            return a7;
        }
        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(w7Var.e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (e() && (a6 = b8.a(this.f10982e, w7Var.f10982e)) != 0) {
            return a6;
        }
        int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(w7Var.f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (f() && (a5 = b8.a(this.f10983f, w7Var.f10983f)) != 0) {
            return a5;
        }
        int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(w7Var.g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (g() && (a4 = b8.a(this.f10984g, w7Var.f10984g)) != 0) {
            return a4;
        }
        int compareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(w7Var.h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (h() && (a3 = b8.a(this.f10985h, w7Var.f10985h)) != 0) {
            return a3;
        }
        int compareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(w7Var.i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (!i() || (a2 = b8.a(this.f10986i, w7Var.f10986i)) == 0) {
            return 0;
        }
        return a2;
    }

    public String a() {
        return this.f10984g;
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m5965a() {
        if (this.f10980c == null) {
            throw new n8("Required field 'id' was not present! Struct: " + toString());
        } else if (this.f10981d == null) {
            throw new n8("Required field 'appId' was not present! Struct: " + toString());
        }
    }

    @Override // d.l.c.a8
    public void a(m8 m8Var) {
        m5965a();
        m8Var.a(f10977k);
        if (this.f10978a != null && m5966a()) {
            m8Var.a(l);
            m8Var.a(this.f10978a);
            m8Var.b();
        }
        if (this.f10979b != null && b()) {
            m8Var.a(m);
            this.f10979b.a(m8Var);
            m8Var.b();
        }
        if (this.f10980c != null) {
            m8Var.a(n);
            m8Var.a(this.f10980c);
            m8Var.b();
        }
        if (this.f10981d != null) {
            m8Var.a(o);
            m8Var.a(this.f10981d);
            m8Var.b();
        }
        m8Var.a(p);
        m8Var.a(this.f10982e);
        m8Var.b();
        if (this.f10983f != null && f()) {
            m8Var.a(q);
            m8Var.a(this.f10983f);
            m8Var.b();
        }
        if (this.f10984g != null && g()) {
            m8Var.a(r);
            m8Var.a(this.f10984g);
            m8Var.b();
        }
        if (h()) {
            m8Var.a(s);
            m8Var.a(this.f10985h);
            m8Var.b();
        }
        if (i()) {
            m8Var.a(t);
            m8Var.a(this.f10986i);
            m8Var.b();
        }
        m8Var.c();
        m8Var.m5854a();
    }

    public void a(boolean z) {
        this.f10987j.set(0, z);
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5966a() {
        return this.f10978a != null;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5967a(w7 w7Var) {
        if (w7Var == null) {
            return false;
        }
        boolean a2 = m5966a();
        boolean a3 = w7Var.m5966a();
        if ((a2 || a3) && (!a2 || !a3 || !this.f10978a.equals(w7Var.f10978a))) {
            return false;
        }
        boolean b2 = b();
        boolean b3 = w7Var.b();
        if ((b2 || b3) && (!b2 || !b3 || !this.f10979b.m5682a(w7Var.f10979b))) {
            return false;
        }
        boolean c2 = c();
        boolean c3 = w7Var.c();
        if ((c2 || c3) && (!c2 || !c3 || !this.f10980c.equals(w7Var.f10980c))) {
            return false;
        }
        boolean d2 = d();
        boolean d3 = w7Var.d();
        if (((d2 || d3) && (!d2 || !d3 || !this.f10981d.equals(w7Var.f10981d))) || this.f10982e != w7Var.f10982e) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = w7Var.f();
        if ((f2 || f3) && (!f2 || !f3 || !this.f10983f.equals(w7Var.f10983f))) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = w7Var.g();
        if ((g2 || g3) && (!g2 || !g3 || !this.f10984g.equals(w7Var.f10984g))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = w7Var.h();
        if ((h2 || h3) && (!h2 || !h3 || this.f10985h != w7Var.f10985h)) {
            return false;
        }
        boolean i2 = i();
        boolean i3 = w7Var.i();
        if (i2 || i3) {
            return i2 && i3 && this.f10986i == w7Var.f10986i;
        }
        return true;
    }

    @Override // d.l.c.a8
    public void b(m8 m8Var) {
        m8Var.m5850a();
        while (true) {
            i8 a2 = m8Var.m5846a();
            byte b2 = a2.f10369b;
            if (b2 == 0) {
                m8Var.f();
                if (e()) {
                    m5965a();
                    return;
                }
                throw new n8("Required field 'errorCode' was not found in serialized data! Struct: " + toString());
            }
            switch (a2.f10370c) {
                case 1:
                    if (b2 == 11) {
                        this.f10978a = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 2:
                    if (b2 == 12) {
                        this.f10979b = new d7();
                        this.f10979b.b(m8Var);
                        continue;
                        m8Var.g();
                    }
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f10980c = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f10981d = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 6:
                    if (b2 == 10) {
                        this.f10982e = m8Var.m5845a();
                        a(true);
                        continue;
                        m8Var.g();
                    }
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f10983f = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 8:
                    if (b2 == 11) {
                        this.f10984g = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 9:
                    if (b2 == 10) {
                        this.f10985h = m8Var.m5845a();
                        b(true);
                        continue;
                        m8Var.g();
                    }
                    break;
                case 10:
                    if (b2 == 10) {
                        this.f10986i = m8Var.m5845a();
                        c(true);
                        continue;
                        m8Var.g();
                    }
                    break;
            }
            p8.a(m8Var, b2);
            m8Var.g();
        }
    }

    public void b(boolean z) {
        this.f10987j.set(1, z);
    }

    public boolean b() {
        return this.f10979b != null;
    }

    public void c(boolean z) {
        this.f10987j.set(2, z);
    }

    public boolean c() {
        return this.f10980c != null;
    }

    public boolean d() {
        return this.f10981d != null;
    }

    public boolean e() {
        return this.f10987j.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof w7)) {
            return m5967a((w7) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f10983f != null;
    }

    public boolean g() {
        return this.f10984g != null;
    }

    public boolean h() {
        return this.f10987j.get(1);
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f10987j.get(2);
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionUnRegistrationResult(");
        if (m5966a()) {
            sb.append("debug:");
            String str = this.f10978a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            d7 d7Var = this.f10979b;
            if (d7Var == null) {
                sb.append("null");
            } else {
                sb.append(d7Var);
            }
            z = false;
        }
        if (!z) {
            sb.append(", ");
        }
        sb.append("id:");
        String str2 = this.f10980c;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f10981d;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("errorCode:");
        sb.append(this.f10982e);
        if (f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f10983f;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f10984g;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("unRegisteredAt:");
            sb.append(this.f10985h);
        }
        if (i()) {
            sb.append(", ");
            sb.append("costTime:");
            sb.append(this.f10986i);
        }
        sb.append(")");
        return sb.toString();
    }
}
