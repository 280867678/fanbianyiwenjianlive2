package d.l.c;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class f7 implements a8<f7, Object>, Serializable, Cloneable {
    private static final r8 l = new r8("XmPushActionAckNotification");
    private static final i8 m = new i8("", (byte) 11, 1);
    private static final i8 n = new i8("", (byte) 12, 2);
    private static final i8 o = new i8("", (byte) 11, 3);
    private static final i8 p = new i8("", (byte) 11, 4);
    private static final i8 q = new i8("", (byte) 11, 5);
    private static final i8 r = new i8("", (byte) 10, 7);
    private static final i8 s = new i8("", (byte) 11, 8);
    private static final i8 t = new i8("", (byte) 13, 9);
    private static final i8 u = new i8("", (byte) 11, 10);
    private static final i8 v = new i8("", (byte) 11, 11);

    /* renamed from: a  reason: collision with root package name */
    public String f10214a;

    /* renamed from: b  reason: collision with root package name */
    public d7 f10215b;

    /* renamed from: c  reason: collision with root package name */
    public String f10216c;

    /* renamed from: d  reason: collision with root package name */
    public String f10217d;

    /* renamed from: e  reason: collision with root package name */
    public String f10218e;

    /* renamed from: g  reason: collision with root package name */
    public String f10220g;

    /* renamed from: h  reason: collision with root package name */
    public Map<String, String> f10221h;

    /* renamed from: i  reason: collision with root package name */
    public String f10222i;

    /* renamed from: j  reason: collision with root package name */
    public String f10223j;

    /* renamed from: k  reason: collision with root package name */
    private BitSet f10224k = new BitSet(1);

    /* renamed from: f  reason: collision with root package name */
    public long f10219f = 0;

    /* renamed from: a */
    public int compareTo(f7 f7Var) {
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
        if (!f7.class.equals(f7Var.getClass())) {
            return f7.class.getName().compareTo(f7Var.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m5699a()).compareTo(Boolean.valueOf(f7Var.m5699a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m5699a() && (a11 = b8.a(this.f10214a, f7Var.f10214a)) != 0) {
            return a11;
        }
        int compareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(f7Var.b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (b() && (a10 = b8.a(this.f10215b, f7Var.f10215b)) != 0) {
            return a10;
        }
        int compareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(f7Var.c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (c() && (a9 = b8.a(this.f10216c, f7Var.f10216c)) != 0) {
            return a9;
        }
        int compareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(f7Var.d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (d() && (a8 = b8.a(this.f10217d, f7Var.f10217d)) != 0) {
            return a8;
        }
        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(f7Var.e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (e() && (a7 = b8.a(this.f10218e, f7Var.f10218e)) != 0) {
            return a7;
        }
        int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(f7Var.f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (f() && (a6 = b8.a(this.f10219f, f7Var.f10219f)) != 0) {
            return a6;
        }
        int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(f7Var.g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (g() && (a5 = b8.a(this.f10220g, f7Var.f10220g)) != 0) {
            return a5;
        }
        int compareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(f7Var.h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (h() && (a4 = b8.a(this.f10221h, f7Var.f10221h)) != 0) {
            return a4;
        }
        int compareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(f7Var.i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (i() && (a3 = b8.a(this.f10222i, f7Var.f10222i)) != 0) {
            return a3;
        }
        int compareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(f7Var.j()));
        if (compareTo10 != 0) {
            return compareTo10;
        }
        if (!j() || (a2 = b8.a(this.f10223j, f7Var.f10223j)) == 0) {
            return 0;
        }
        return a2;
    }

    public String a() {
        return this.f10216c;
    }

    /* renamed from: a  reason: collision with other method in class */
    public Map<String, String> m5697a() {
        return this.f10221h;
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m5698a() {
        if (this.f10216c == null) {
            throw new n8("Required field 'id' was not present! Struct: " + toString());
        }
    }

    @Override // d.l.c.a8
    public void a(m8 m8Var) {
        m5698a();
        m8Var.a(l);
        if (this.f10214a != null && m5699a()) {
            m8Var.a(m);
            m8Var.a(this.f10214a);
            m8Var.b();
        }
        if (this.f10215b != null && b()) {
            m8Var.a(n);
            this.f10215b.a(m8Var);
            m8Var.b();
        }
        if (this.f10216c != null) {
            m8Var.a(o);
            m8Var.a(this.f10216c);
            m8Var.b();
        }
        if (this.f10217d != null && d()) {
            m8Var.a(p);
            m8Var.a(this.f10217d);
            m8Var.b();
        }
        if (this.f10218e != null && e()) {
            m8Var.a(q);
            m8Var.a(this.f10218e);
            m8Var.b();
        }
        if (f()) {
            m8Var.a(r);
            m8Var.a(this.f10219f);
            m8Var.b();
        }
        if (this.f10220g != null && g()) {
            m8Var.a(s);
            m8Var.a(this.f10220g);
            m8Var.b();
        }
        if (this.f10221h != null && h()) {
            m8Var.a(t);
            m8Var.a(new l8((byte) 11, (byte) 11, this.f10221h.size()));
            for (Map.Entry<String, String> entry : this.f10221h.entrySet()) {
                m8Var.a(entry.getKey());
                m8Var.a(entry.getValue());
            }
            m8Var.d();
            m8Var.b();
        }
        if (this.f10222i != null && i()) {
            m8Var.a(u);
            m8Var.a(this.f10222i);
            m8Var.b();
        }
        if (this.f10223j != null && j()) {
            m8Var.a(v);
            m8Var.a(this.f10223j);
            m8Var.b();
        }
        m8Var.c();
        m8Var.m5854a();
    }

    public void a(boolean z) {
        this.f10224k.set(0, z);
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5699a() {
        return this.f10214a != null;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5700a(f7 f7Var) {
        if (f7Var == null) {
            return false;
        }
        boolean a2 = m5699a();
        boolean a3 = f7Var.m5699a();
        if ((a2 || a3) && (!a2 || !a3 || !this.f10214a.equals(f7Var.f10214a))) {
            return false;
        }
        boolean b2 = b();
        boolean b3 = f7Var.b();
        if ((b2 || b3) && (!b2 || !b3 || !this.f10215b.m5682a(f7Var.f10215b))) {
            return false;
        }
        boolean c2 = c();
        boolean c3 = f7Var.c();
        if ((c2 || c3) && (!c2 || !c3 || !this.f10216c.equals(f7Var.f10216c))) {
            return false;
        }
        boolean d2 = d();
        boolean d3 = f7Var.d();
        if ((d2 || d3) && (!d2 || !d3 || !this.f10217d.equals(f7Var.f10217d))) {
            return false;
        }
        boolean e2 = e();
        boolean e3 = f7Var.e();
        if ((e2 || e3) && (!e2 || !e3 || !this.f10218e.equals(f7Var.f10218e))) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = f7Var.f();
        if ((f2 || f3) && (!f2 || !f3 || this.f10219f != f7Var.f10219f)) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = f7Var.g();
        if ((g2 || g3) && (!g2 || !g3 || !this.f10220g.equals(f7Var.f10220g))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = f7Var.h();
        if ((h2 || h3) && (!h2 || !h3 || !this.f10221h.equals(f7Var.f10221h))) {
            return false;
        }
        boolean i2 = i();
        boolean i3 = f7Var.i();
        if ((i2 || i3) && (!i2 || !i3 || !this.f10222i.equals(f7Var.f10222i))) {
            return false;
        }
        boolean j2 = j();
        boolean j3 = f7Var.j();
        if (j2 || j3) {
            return j2 && j3 && this.f10223j.equals(f7Var.f10223j);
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
                m5698a();
                return;
            }
            switch (a2.f10370c) {
                case 1:
                    if (b2 == 11) {
                        this.f10214a = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 2:
                    if (b2 == 12) {
                        this.f10215b = new d7();
                        this.f10215b.b(m8Var);
                        continue;
                        m8Var.g();
                    }
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f10216c = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f10217d = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 5:
                    if (b2 == 11) {
                        this.f10218e = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 7:
                    if (b2 == 10) {
                        this.f10219f = m8Var.m5845a();
                        a(true);
                        continue;
                        m8Var.g();
                    }
                    break;
                case 8:
                    if (b2 == 11) {
                        this.f10220g = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 9:
                    if (b2 == 13) {
                        l8 a3 = m8Var.m5848a();
                        this.f10221h = new HashMap(a3.f10583c * 2);
                        for (int i2 = 0; i2 < a3.f10583c; i2++) {
                            this.f10221h.put(m8Var.m5851a(), m8Var.m5851a());
                        }
                        m8Var.h();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 10:
                    if (b2 == 11) {
                        this.f10222i = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 11:
                    if (b2 == 11) {
                        this.f10223j = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
            }
            p8.a(m8Var, b2);
            m8Var.g();
        }
    }

    public boolean b() {
        return this.f10215b != null;
    }

    public boolean c() {
        return this.f10216c != null;
    }

    public boolean d() {
        return this.f10217d != null;
    }

    public boolean e() {
        return this.f10218e != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof f7)) {
            return m5700a((f7) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f10224k.get(0);
    }

    public boolean g() {
        return this.f10220g != null;
    }

    public boolean h() {
        return this.f10221h != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f10222i != null;
    }

    public boolean j() {
        return this.f10223j != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionAckNotification(");
        if (m5699a()) {
            sb.append("debug:");
            String str = this.f10214a;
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
            d7 d7Var = this.f10215b;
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
        String str2 = this.f10216c;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        if (d()) {
            sb.append(", ");
            sb.append("appId:");
            String str3 = this.f10217d;
            if (str3 == null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
        }
        if (e()) {
            sb.append(", ");
            sb.append("type:");
            String str4 = this.f10218e;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (f()) {
            sb.append(", ");
            sb.append("errorCode:");
            sb.append(this.f10219f);
        }
        if (g()) {
            sb.append(", ");
            sb.append("reason:");
            String str5 = this.f10220g;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("extra:");
            Map<String, String> map = this.f10221h;
            if (map == null) {
                sb.append("null");
            } else {
                sb.append(map);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f10222i;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (j()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f10223j;
            if (str7 == null) {
                sb.append("null");
            } else {
                sb.append(str7);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
