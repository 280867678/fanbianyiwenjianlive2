package d.l.c;

import java.io.Serializable;
import java.util.BitSet;

/* loaded from: classes.dex */
public class z6 implements a8<z6, Object>, Serializable, Cloneable {

    /* renamed from: i  reason: collision with root package name */
    private static final r8 f11087i = new r8("OnlineConfigItem");

    /* renamed from: j  reason: collision with root package name */
    private static final i8 f11088j = new i8("", (byte) 8, 1);

    /* renamed from: k  reason: collision with root package name */
    private static final i8 f11089k = new i8("", (byte) 8, 2);
    private static final i8 l = new i8("", (byte) 2, 3);
    private static final i8 m = new i8("", (byte) 8, 4);
    private static final i8 n = new i8("", (byte) 10, 5);
    private static final i8 o = new i8("", (byte) 11, 6);
    private static final i8 p = new i8("", (byte) 2, 7);

    /* renamed from: a  reason: collision with root package name */
    public int f11090a;

    /* renamed from: b  reason: collision with root package name */
    public int f11091b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f11092c;

    /* renamed from: d  reason: collision with root package name */
    public int f11093d;

    /* renamed from: e  reason: collision with root package name */
    public long f11094e;

    /* renamed from: f  reason: collision with root package name */
    public String f11095f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f11096g;

    /* renamed from: h  reason: collision with root package name */
    private BitSet f11097h = new BitSet(6);

    public int a() {
        return this.f11090a;
    }

    /* renamed from: a */
    public int compareTo(z6 z6Var) {
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        int a8;
        if (!z6.class.equals(z6Var.getClass())) {
            return z6.class.getName().compareTo(z6Var.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m6011a()).compareTo(Boolean.valueOf(z6Var.m6011a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m6011a() && (a8 = b8.a(this.f11090a, z6Var.f11090a)) != 0) {
            return a8;
        }
        int compareTo2 = Boolean.valueOf(m6013b()).compareTo(Boolean.valueOf(z6Var.m6013b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m6013b() && (a7 = b8.a(this.f11091b, z6Var.f11091b)) != 0) {
            return a7;
        }
        int compareTo3 = Boolean.valueOf(m6014c()).compareTo(Boolean.valueOf(z6Var.m6014c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m6014c() && (a6 = b8.a(this.f11092c, z6Var.f11092c)) != 0) {
            return a6;
        }
        int compareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(z6Var.d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (d() && (a5 = b8.a(this.f11093d, z6Var.f11093d)) != 0) {
            return a5;
        }
        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(z6Var.e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (e() && (a4 = b8.a(this.f11094e, z6Var.f11094e)) != 0) {
            return a4;
        }
        int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(z6Var.f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (f() && (a3 = b8.a(this.f11095f, z6Var.f11095f)) != 0) {
            return a3;
        }
        int compareTo7 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(z6Var.h()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (!h() || (a2 = b8.a(this.f11096g, z6Var.f11096g)) == 0) {
            return 0;
        }
        return a2;
    }

    /* renamed from: a  reason: collision with other method in class */
    public long m6008a() {
        return this.f11094e;
    }

    /* renamed from: a  reason: collision with other method in class */
    public String m6009a() {
        return this.f11095f;
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m6010a() {
    }

    @Override // d.l.c.a8
    public void a(m8 m8Var) {
        m6010a();
        m8Var.a(f11087i);
        if (m6011a()) {
            m8Var.a(f11088j);
            m8Var.mo5728a(this.f11090a);
            m8Var.b();
        }
        if (m6013b()) {
            m8Var.a(f11089k);
            m8Var.mo5728a(this.f11091b);
            m8Var.b();
        }
        if (m6014c()) {
            m8Var.a(l);
            m8Var.a(this.f11092c);
            m8Var.b();
        }
        if (d()) {
            m8Var.a(m);
            m8Var.mo5728a(this.f11093d);
            m8Var.b();
        }
        if (e()) {
            m8Var.a(n);
            m8Var.a(this.f11094e);
            m8Var.b();
        }
        if (this.f11095f != null && f()) {
            m8Var.a(o);
            m8Var.a(this.f11095f);
            m8Var.b();
        }
        if (h()) {
            m8Var.a(p);
            m8Var.a(this.f11096g);
            m8Var.b();
        }
        m8Var.c();
        m8Var.m5854a();
    }

    public void a(boolean z) {
        this.f11097h.set(0, z);
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m6011a() {
        return this.f11097h.get(0);
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m6012a(z6 z6Var) {
        if (z6Var == null) {
            return false;
        }
        boolean a2 = m6011a();
        boolean a3 = z6Var.m6011a();
        if ((a2 || a3) && (!a2 || !a3 || this.f11090a != z6Var.f11090a)) {
            return false;
        }
        boolean b2 = m6013b();
        boolean b3 = z6Var.m6013b();
        if ((b2 || b3) && (!b2 || !b3 || this.f11091b != z6Var.f11091b)) {
            return false;
        }
        boolean c2 = m6014c();
        boolean c3 = z6Var.m6014c();
        if ((c2 || c3) && (!c2 || !c3 || this.f11092c != z6Var.f11092c)) {
            return false;
        }
        boolean d2 = d();
        boolean d3 = z6Var.d();
        if ((d2 || d3) && (!d2 || !d3 || this.f11093d != z6Var.f11093d)) {
            return false;
        }
        boolean e2 = e();
        boolean e3 = z6Var.e();
        if ((e2 || e3) && (!e2 || !e3 || this.f11094e != z6Var.f11094e)) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = z6Var.f();
        if ((f2 || f3) && (!f2 || !f3 || !this.f11095f.equals(z6Var.f11095f))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = z6Var.h();
        if (h2 || h3) {
            return h2 && h3 && this.f11096g == z6Var.f11096g;
        }
        return true;
    }

    public int b() {
        return this.f11091b;
    }

    @Override // d.l.c.a8
    public void b(m8 m8Var) {
        m8Var.m5850a();
        while (true) {
            i8 a2 = m8Var.m5846a();
            byte b2 = a2.f10369b;
            if (b2 == 0) {
                m8Var.f();
                m6010a();
                return;
            }
            switch (a2.f10370c) {
                case 1:
                    if (b2 == 8) {
                        this.f11090a = m8Var.m5844a();
                        a(true);
                        continue;
                        m8Var.g();
                    }
                    break;
                case 2:
                    if (b2 == 8) {
                        this.f11091b = m8Var.m5844a();
                        b(true);
                        continue;
                        m8Var.g();
                    }
                    break;
                case 3:
                    if (b2 == 2) {
                        this.f11092c = m8Var.m5855a();
                        c(true);
                        continue;
                        m8Var.g();
                    }
                    break;
                case 4:
                    if (b2 == 8) {
                        this.f11093d = m8Var.m5844a();
                        d(true);
                        continue;
                        m8Var.g();
                    }
                    break;
                case 5:
                    if (b2 == 10) {
                        this.f11094e = m8Var.m5845a();
                        e(true);
                        continue;
                        m8Var.g();
                    }
                    break;
                case 6:
                    if (b2 == 11) {
                        this.f11095f = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 7:
                    if (b2 == 2) {
                        this.f11096g = m8Var.m5855a();
                        f(true);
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
        this.f11097h.set(1, z);
    }

    /* renamed from: b  reason: collision with other method in class */
    public boolean m6013b() {
        return this.f11097h.get(1);
    }

    public int c() {
        return this.f11093d;
    }

    public void c(boolean z) {
        this.f11097h.set(2, z);
    }

    /* renamed from: c  reason: collision with other method in class */
    public boolean m6014c() {
        return this.f11097h.get(2);
    }

    public void d(boolean z) {
        this.f11097h.set(3, z);
    }

    public boolean d() {
        return this.f11097h.get(3);
    }

    public void e(boolean z) {
        this.f11097h.set(4, z);
    }

    public boolean e() {
        return this.f11097h.get(4);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof z6)) {
            return m6012a((z6) obj);
        }
        return false;
    }

    public void f(boolean z) {
        this.f11097h.set(5, z);
    }

    public boolean f() {
        return this.f11095f != null;
    }

    public boolean g() {
        return this.f11096g;
    }

    public boolean h() {
        return this.f11097h.get(5);
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("OnlineConfigItem(");
        if (m6011a()) {
            sb.append("key:");
            sb.append(this.f11090a);
            z = false;
        } else {
            z = true;
        }
        if (m6013b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("type:");
            sb.append(this.f11091b);
            z = false;
        }
        if (m6014c()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("clear:");
            sb.append(this.f11092c);
            z = false;
        }
        if (d()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("intValue:");
            sb.append(this.f11093d);
            z = false;
        }
        if (e()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("longValue:");
            sb.append(this.f11094e);
            z = false;
        }
        if (f()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("stringValue:");
            String str = this.f11095f;
            if (str == null) {
                str = "null";
            }
            sb.append(str);
            z = false;
        }
        if (h()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("boolValue:");
            sb.append(this.f11096g);
        }
        sb.append(")");
        return sb.toString();
    }
}
