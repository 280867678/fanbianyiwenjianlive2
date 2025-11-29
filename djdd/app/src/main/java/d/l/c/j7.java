package d.l.c;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

/* loaded from: classes.dex */
public class j7 implements a8<j7, Object>, Serializable, Cloneable {
    private static final r8 l = new r8("XmPushActionCommand");
    private static final i8 m = new i8("", (byte) 12, 2);
    private static final i8 n = new i8("", (byte) 11, 3);
    private static final i8 o = new i8("", (byte) 11, 4);
    private static final i8 p = new i8("", (byte) 11, 5);
    private static final i8 q = new i8("", (byte) 15, 6);
    private static final i8 r = new i8("", (byte) 11, 7);
    private static final i8 s = new i8("", (byte) 11, 9);
    private static final i8 t = new i8("", (byte) 2, 10);
    private static final i8 u = new i8("", (byte) 2, 11);
    private static final i8 v = new i8("", (byte) 10, 12);

    /* renamed from: a  reason: collision with root package name */
    public d7 f10489a;

    /* renamed from: b  reason: collision with root package name */
    public String f10490b;

    /* renamed from: c  reason: collision with root package name */
    public String f10491c;

    /* renamed from: d  reason: collision with root package name */
    public String f10492d;

    /* renamed from: e  reason: collision with root package name */
    public List<String> f10493e;

    /* renamed from: f  reason: collision with root package name */
    public String f10494f;

    /* renamed from: g  reason: collision with root package name */
    public String f10495g;

    /* renamed from: j  reason: collision with root package name */
    public long f10498j;

    /* renamed from: k  reason: collision with root package name */
    private BitSet f10499k = new BitSet(3);

    /* renamed from: h  reason: collision with root package name */
    public boolean f10496h = false;

    /* renamed from: i  reason: collision with root package name */
    public boolean f10497i = true;

    /* renamed from: a */
    public int compareTo(j7 j7Var) {
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        int a8;
        int a9;
        int a10;
        int a11;
        if (!j7.class.equals(j7Var.getClass())) {
            return j7.class.getName().compareTo(j7Var.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m5808a()).compareTo(Boolean.valueOf(j7Var.m5808a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m5808a() && (a11 = b8.a(this.f10489a, j7Var.f10489a)) != 0) {
            return a11;
        }
        int compareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(j7Var.b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (b() && (a10 = b8.a(this.f10490b, j7Var.f10490b)) != 0) {
            return a10;
        }
        int compareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(j7Var.c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (c() && (a9 = b8.a(this.f10491c, j7Var.f10491c)) != 0) {
            return a9;
        }
        int compareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(j7Var.d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (d() && (a8 = b8.a(this.f10492d, j7Var.f10492d)) != 0) {
            return a8;
        }
        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(j7Var.e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (e() && (a7 = b8.a(this.f10493e, j7Var.f10493e)) != 0) {
            return a7;
        }
        int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(j7Var.f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (f() && (a6 = b8.a(this.f10494f, j7Var.f10494f)) != 0) {
            return a6;
        }
        int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(j7Var.g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (g() && (a5 = b8.a(this.f10495g, j7Var.f10495g)) != 0) {
            return a5;
        }
        int compareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(j7Var.h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (h() && (a4 = b8.a(this.f10496h, j7Var.f10496h)) != 0) {
            return a4;
        }
        int compareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(j7Var.i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (i() && (a3 = b8.a(this.f10497i, j7Var.f10497i)) != 0) {
            return a3;
        }
        int compareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(j7Var.j()));
        if (compareTo10 != 0) {
            return compareTo10;
        }
        if (!j() || (a2 = b8.a(this.f10498j, j7Var.f10498j)) == 0) {
            return 0;
        }
        return a2;
    }

    public j7 a(String str) {
        this.f10490b = str;
        return this;
    }

    public j7 a(List<String> list) {
        this.f10493e = list;
        return this;
    }

    public String a() {
        return this.f10492d;
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m5806a() {
        if (this.f10490b == null) {
            throw new n8("Required field 'id' was not present! Struct: " + toString());
        } else if (this.f10491c == null) {
            throw new n8("Required field 'appId' was not present! Struct: " + toString());
        } else if (this.f10492d == null) {
            throw new n8("Required field 'cmdName' was not present! Struct: " + toString());
        }
    }

    @Override // d.l.c.a8
    public void a(m8 m8Var) {
        m5806a();
        m8Var.a(l);
        if (this.f10489a != null && m5808a()) {
            m8Var.a(m);
            this.f10489a.a(m8Var);
            m8Var.b();
        }
        if (this.f10490b != null) {
            m8Var.a(n);
            m8Var.a(this.f10490b);
            m8Var.b();
        }
        if (this.f10491c != null) {
            m8Var.a(o);
            m8Var.a(this.f10491c);
            m8Var.b();
        }
        if (this.f10492d != null) {
            m8Var.a(p);
            m8Var.a(this.f10492d);
            m8Var.b();
        }
        if (this.f10493e != null && e()) {
            m8Var.a(q);
            m8Var.a(new k8((byte) 11, this.f10493e.size()));
            for (String str : this.f10493e) {
                m8Var.a(str);
            }
            m8Var.e();
            m8Var.b();
        }
        if (this.f10494f != null && f()) {
            m8Var.a(r);
            m8Var.a(this.f10494f);
            m8Var.b();
        }
        if (this.f10495g != null && g()) {
            m8Var.a(s);
            m8Var.a(this.f10495g);
            m8Var.b();
        }
        if (h()) {
            m8Var.a(t);
            m8Var.a(this.f10496h);
            m8Var.b();
        }
        if (i()) {
            m8Var.a(u);
            m8Var.a(this.f10497i);
            m8Var.b();
        }
        if (j()) {
            m8Var.a(v);
            m8Var.a(this.f10498j);
            m8Var.b();
        }
        m8Var.c();
        m8Var.m5854a();
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m5807a(String str) {
        if (this.f10493e == null) {
            this.f10493e = new ArrayList();
        }
        this.f10493e.add(str);
    }

    public void a(boolean z) {
        this.f10499k.set(0, z);
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5808a() {
        return this.f10489a != null;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5809a(j7 j7Var) {
        if (j7Var == null) {
            return false;
        }
        boolean a2 = m5808a();
        boolean a3 = j7Var.m5808a();
        if ((a2 || a3) && (!a2 || !a3 || !this.f10489a.m5682a(j7Var.f10489a))) {
            return false;
        }
        boolean b2 = b();
        boolean b3 = j7Var.b();
        if ((b2 || b3) && (!b2 || !b3 || !this.f10490b.equals(j7Var.f10490b))) {
            return false;
        }
        boolean c2 = c();
        boolean c3 = j7Var.c();
        if ((c2 || c3) && (!c2 || !c3 || !this.f10491c.equals(j7Var.f10491c))) {
            return false;
        }
        boolean d2 = d();
        boolean d3 = j7Var.d();
        if ((d2 || d3) && (!d2 || !d3 || !this.f10492d.equals(j7Var.f10492d))) {
            return false;
        }
        boolean e2 = e();
        boolean e3 = j7Var.e();
        if ((e2 || e3) && (!e2 || !e3 || !this.f10493e.equals(j7Var.f10493e))) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = j7Var.f();
        if ((f2 || f3) && (!f2 || !f3 || !this.f10494f.equals(j7Var.f10494f))) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = j7Var.g();
        if ((g2 || g3) && (!g2 || !g3 || !this.f10495g.equals(j7Var.f10495g))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = j7Var.h();
        if ((h2 || h3) && (!h2 || !h3 || this.f10496h != j7Var.f10496h)) {
            return false;
        }
        boolean i2 = i();
        boolean i3 = j7Var.i();
        if ((i2 || i3) && (!i2 || !i3 || this.f10497i != j7Var.f10497i)) {
            return false;
        }
        boolean j2 = j();
        boolean j3 = j7Var.j();
        if (j2 || j3) {
            return j2 && j3 && this.f10498j == j7Var.f10498j;
        }
        return true;
    }

    public j7 b(String str) {
        this.f10491c = str;
        return this;
    }

    @Override // d.l.c.a8
    public void b(m8 m8Var) {
        m8Var.m5850a();
        while (true) {
            i8 a2 = m8Var.m5846a();
            byte b2 = a2.f10369b;
            if (b2 == 0) {
                m8Var.f();
                m5806a();
                return;
            }
            switch (a2.f10370c) {
                case 2:
                    if (b2 == 12) {
                        this.f10489a = new d7();
                        this.f10489a.b(m8Var);
                        continue;
                        m8Var.g();
                    }
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f10490b = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f10491c = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 5:
                    if (b2 == 11) {
                        this.f10492d = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 6:
                    if (b2 == 15) {
                        k8 a3 = m8Var.m5847a();
                        this.f10493e = new ArrayList(a3.f10550b);
                        for (int i2 = 0; i2 < a3.f10550b; i2++) {
                            this.f10493e.add(m8Var.m5851a());
                        }
                        m8Var.i();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f10494f = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 9:
                    if (b2 == 11) {
                        this.f10495g = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 10:
                    if (b2 == 2) {
                        this.f10496h = m8Var.m5855a();
                        a(true);
                        continue;
                        m8Var.g();
                    }
                    break;
                case 11:
                    if (b2 == 2) {
                        this.f10497i = m8Var.m5855a();
                        b(true);
                        continue;
                        m8Var.g();
                    }
                    break;
                case 12:
                    if (b2 == 10) {
                        this.f10498j = m8Var.m5845a();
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
        this.f10499k.set(1, z);
    }

    public boolean b() {
        return this.f10490b != null;
    }

    public j7 c(String str) {
        this.f10492d = str;
        return this;
    }

    public void c(boolean z) {
        this.f10499k.set(2, z);
    }

    public boolean c() {
        return this.f10491c != null;
    }

    public j7 d(String str) {
        this.f10494f = str;
        return this;
    }

    public boolean d() {
        return this.f10492d != null;
    }

    public j7 e(String str) {
        this.f10495g = str;
        return this;
    }

    public boolean e() {
        return this.f10493e != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof j7)) {
            return m5809a((j7) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f10494f != null;
    }

    public boolean g() {
        return this.f10495g != null;
    }

    public boolean h() {
        return this.f10499k.get(0);
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f10499k.get(1);
    }

    public boolean j() {
        return this.f10499k.get(2);
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionCommand(");
        if (m5808a()) {
            sb.append("target:");
            d7 d7Var = this.f10489a;
            if (d7Var == null) {
                sb.append("null");
            } else {
                sb.append(d7Var);
            }
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            sb.append(", ");
        }
        sb.append("id:");
        String str = this.f10490b;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("appId:");
        String str2 = this.f10491c;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("cmdName:");
        String str3 = this.f10492d;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        if (e()) {
            sb.append(", ");
            sb.append("cmdArgs:");
            List<String> list = this.f10493e;
            if (list == null) {
                sb.append("null");
            } else {
                sb.append(list);
            }
        }
        if (f()) {
            sb.append(", ");
            sb.append("packageName:");
            String str4 = this.f10494f;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("category:");
            String str5 = this.f10495g;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("updateCache:");
            sb.append(this.f10496h);
        }
        if (i()) {
            sb.append(", ");
            sb.append("response2Client:");
            sb.append(this.f10497i);
        }
        if (j()) {
            sb.append(", ");
            sb.append("createdTs:");
            sb.append(this.f10498j);
        }
        sb.append(")");
        return sb.toString();
    }
}
