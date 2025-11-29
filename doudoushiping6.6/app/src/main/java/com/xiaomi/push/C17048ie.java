package com.xiaomi.push;

import com.amazonaws.services.p092s3.internal.Constants;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.xiaomi.push.ie */
/* loaded from: classes3.dex */
public class C17048ie implements AbstractC17060iq<C17048ie, Object>, Serializable, Cloneable {

    /* renamed from: j */
    private static final C17019hc f54087j = new C17019hc("XmPushActionNotification");

    /* renamed from: k */
    private static final C17008gv f54088k = new C17008gv("", (byte) 11, 1);

    /* renamed from: l */
    private static final C17008gv f54089l = new C17008gv("", (byte) 12, 2);

    /* renamed from: m */
    private static final C17008gv f54090m = new C17008gv("", (byte) 11, 3);

    /* renamed from: n */
    private static final C17008gv f54091n = new C17008gv("", (byte) 11, 4);

    /* renamed from: o */
    private static final C17008gv f54092o = new C17008gv("", (byte) 11, 5);

    /* renamed from: p */
    private static final C17008gv f54093p = new C17008gv("", (byte) 2, 6);

    /* renamed from: q */
    private static final C17008gv f54094q = new C17008gv("", (byte) 11, 7);

    /* renamed from: r */
    private static final C17008gv f54095r = new C17008gv("", (byte) 13, 8);

    /* renamed from: s */
    private static final C17008gv f54096s = new C17008gv("", (byte) 11, 9);

    /* renamed from: t */
    private static final C17008gv f54097t = new C17008gv("", (byte) 11, 10);

    /* renamed from: u */
    private static final C17008gv f54098u = new C17008gv("", (byte) 11, 12);

    /* renamed from: v */
    private static final C17008gv f54099v = new C17008gv("", (byte) 11, 13);

    /* renamed from: w */
    private static final C17008gv f54100w = new C17008gv("", (byte) 11, 14);

    /* renamed from: x */
    private static final C17008gv f54101x = new C17008gv("", (byte) 10, 15);

    /* renamed from: y */
    private static final C17008gv f54102y = new C17008gv("", (byte) 2, 20);

    /* renamed from: a */
    public long f54103a;

    /* renamed from: a */
    public C17037hu f54104a;

    /* renamed from: a */
    public String f54105a;

    /* renamed from: a */
    public ByteBuffer f54106a;

    /* renamed from: a */
    private BitSet f54107a;

    /* renamed from: a */
    public Map<String, String> f54108a;

    /* renamed from: a */
    public boolean f54109a;

    /* renamed from: b */
    public String f54110b;

    /* renamed from: b */
    public boolean f54111b;

    /* renamed from: c */
    public String f54112c;

    /* renamed from: d */
    public String f54113d;

    /* renamed from: e */
    public String f54114e;

    /* renamed from: f */
    public String f54115f;

    /* renamed from: g */
    public String f54116g;

    /* renamed from: h */
    public String f54117h;

    /* renamed from: i */
    public String f54118i;

    public C17048ie() {
        this.f54107a = new BitSet(3);
        this.f54109a = true;
        this.f54111b = false;
    }

    public C17048ie(String str, boolean z) {
        this();
        this.f54110b = str;
        this.f54109a = z;
        m19966a(true);
    }

    /* renamed from: a */
    public int compareTo(C17048ie ieVar) {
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
        int a11;
        int a12;
        int a13;
        int a14;
        int a15;
        if (!getClass().equals(ieVar.getClass())) {
            return getClass().getName().compareTo(ieVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m19975a()).compareTo(Boolean.valueOf(ieVar.m19975a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m19975a() && (a15 = C17002gq.m20334a(this.f54105a, ieVar.f54105a)) != 0) {
            return a15;
        }
        int compareTo2 = Boolean.valueOf(m19963b()).compareTo(Boolean.valueOf(ieVar.m19963b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m19963b() && (a14 = C17002gq.m20335a(this.f54104a, ieVar.f54104a)) != 0) {
            return a14;
        }
        int compareTo3 = Boolean.valueOf(m19959c()).compareTo(Boolean.valueOf(ieVar.m19959c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m19959c() && (a13 = C17002gq.m20334a(this.f54110b, ieVar.f54110b)) != 0) {
            return a13;
        }
        int compareTo4 = Boolean.valueOf(m19956d()).compareTo(Boolean.valueOf(ieVar.m19956d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (m19956d() && (a12 = C17002gq.m20334a(this.f54112c, ieVar.f54112c)) != 0) {
            return a12;
        }
        int compareTo5 = Boolean.valueOf(m19954e()).compareTo(Boolean.valueOf(ieVar.m19954e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (m19954e() && (a11 = C17002gq.m20334a(this.f54113d, ieVar.f54113d)) != 0) {
            return a11;
        }
        int compareTo6 = Boolean.valueOf(m19953f()).compareTo(Boolean.valueOf(ieVar.m19953f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (m19953f() && (a10 = C17002gq.m20326a(this.f54109a, ieVar.f54109a)) != 0) {
            return a10;
        }
        int compareTo7 = Boolean.valueOf(m19952g()).compareTo(Boolean.valueOf(ieVar.m19952g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (m19952g() && (a9 = C17002gq.m20334a(this.f54114e, ieVar.f54114e)) != 0) {
            return a9;
        }
        int compareTo8 = Boolean.valueOf(m19951h()).compareTo(Boolean.valueOf(ieVar.m19951h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (m19951h() && (a8 = C17002gq.m20329a(this.f54108a, ieVar.f54108a)) != 0) {
            return a8;
        }
        int compareTo9 = Boolean.valueOf(m19950i()).compareTo(Boolean.valueOf(ieVar.m19950i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (m19950i() && (a7 = C17002gq.m20334a(this.f54115f, ieVar.f54115f)) != 0) {
            return a7;
        }
        int compareTo10 = Boolean.valueOf(m19949j()).compareTo(Boolean.valueOf(ieVar.m19949j()));
        if (compareTo10 != 0) {
            return compareTo10;
        }
        if (m19949j() && (a6 = C17002gq.m20334a(this.f54116g, ieVar.f54116g)) != 0) {
            return a6;
        }
        int compareTo11 = Boolean.valueOf(m19948k()).compareTo(Boolean.valueOf(ieVar.m19948k()));
        if (compareTo11 != 0) {
            return compareTo11;
        }
        if (m19948k() && (a5 = C17002gq.m20334a(this.f54117h, ieVar.f54117h)) != 0) {
            return a5;
        }
        int compareTo12 = Boolean.valueOf(m19947l()).compareTo(Boolean.valueOf(ieVar.m19947l()));
        if (compareTo12 != 0) {
            return compareTo12;
        }
        if (m19947l() && (a4 = C17002gq.m20334a(this.f54118i, ieVar.f54118i)) != 0) {
            return a4;
        }
        int compareTo13 = Boolean.valueOf(m19946m()).compareTo(Boolean.valueOf(ieVar.m19946m()));
        if (compareTo13 != 0) {
            return compareTo13;
        }
        if (m19946m() && (a3 = C17002gq.m20335a(this.f54106a, ieVar.f54106a)) != 0) {
            return a3;
        }
        int compareTo14 = Boolean.valueOf(m19945n()).compareTo(Boolean.valueOf(ieVar.m19945n()));
        if (compareTo14 != 0) {
            return compareTo14;
        }
        if (m19945n() && (a2 = C17002gq.m20336a(this.f54103a, ieVar.f54103a)) != 0) {
            return a2;
        }
        int compareTo15 = Boolean.valueOf(m19944o()).compareTo(Boolean.valueOf(ieVar.m19944o()));
        if (compareTo15 != 0) {
            return compareTo15;
        }
        if (!m19944o() || (a = C17002gq.m20326a(this.f54111b, ieVar.f54111b)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public C17037hu m19979a() {
        return this.f54104a;
    }

    /* renamed from: a */
    public C17048ie m19971a(String str) {
        this.f54110b = str;
        return this;
    }

    /* renamed from: a */
    public C17048ie m19969a(ByteBuffer byteBuffer) {
        this.f54106a = byteBuffer;
        return this;
    }

    /* renamed from: a */
    public C17048ie m19968a(Map<String, String> map) {
        this.f54108a = map;
        return this;
    }

    /* renamed from: a */
    public C17048ie m19967a(boolean z) {
        this.f54109a = z;
        m19966a(true);
        return this;
    }

    /* renamed from: a */
    public C17048ie m19965a(byte[] bArr) {
        m19969a(ByteBuffer.wrap(bArr));
        return this;
    }

    /* renamed from: a */
    public String m19978a() {
        return this.f54110b;
    }

    /* renamed from: a */
    public Map<String, String> m19977a() {
        return this.f54108a;
    }

    /* renamed from: a */
    public void m19976a() {
        if (this.f54110b == null) {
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
                if (m19953f()) {
                    m19976a();
                    return;
                }
                throw new C17074jc("Required field 'requireAck' was not found in serialized data! Struct: " + toString());
            }
            switch (h.f53528c) {
                case 1:
                    if (h.f53527b == 11) {
                        this.f54105a = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 2:
                    if (h.f53527b == 12) {
                        this.f54104a = new C17037hu();
                        this.f54104a.mo19720a(gzVar);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 3:
                    if (h.f53527b == 11) {
                        this.f54110b = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 4:
                    if (h.f53527b == 11) {
                        this.f54112c = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 5:
                    if (h.f53527b == 11) {
                        this.f54113d = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 6:
                    if (h.f53527b == 2) {
                        this.f54109a = gzVar.mo19665p();
                        m19966a(true);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 7:
                    if (h.f53527b == 11) {
                        this.f54114e = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 8:
                    if (h.f53527b == 13) {
                        C17014gy j = gzVar.mo19634j();
                        this.f54108a = new HashMap(j.f53538c * 2);
                        for (int i = 0; i < j.f53538c; i++) {
                            this.f54108a.put(gzVar.mo19631v(), gzVar.mo19631v());
                        }
                        gzVar.mo19668k();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 9:
                    if (h.f53527b == 11) {
                        this.f54115f = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 10:
                    if (h.f53527b == 11) {
                        this.f54116g = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 12:
                    if (h.f53527b == 11) {
                        this.f54117h = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 13:
                    if (h.f53527b == 11) {
                        this.f54118i = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 14:
                    if (h.f53527b == 11) {
                        this.f54106a = gzVar.mo19630w();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 15:
                    if (h.f53527b == 10) {
                        this.f54103a = gzVar.mo19661t();
                        m19961b(true);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 20:
                    if (h.f53527b == 2) {
                        this.f54111b = gzVar.mo19665p();
                        m19957c(true);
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
    public void m19970a(String str, String str2) {
        if (this.f54108a == null) {
            this.f54108a = new HashMap();
        }
        this.f54108a.put(str, str2);
    }

    /* renamed from: a */
    public void m19966a(boolean z) {
        this.f54107a.set(0, z);
    }

    /* renamed from: a */
    public boolean m19975a() {
        return this.f54105a != null;
    }

    /* renamed from: a */
    public boolean m19972a(C17048ie ieVar) {
        if (ieVar == null) {
            return false;
        }
        boolean a = m19975a();
        boolean a2 = ieVar.m19975a();
        if ((a || a2) && (!a || !a2 || !this.f54105a.equals(ieVar.f54105a))) {
            return false;
        }
        boolean b = m19963b();
        boolean b2 = ieVar.m19963b();
        if ((b || b2) && (!b || !b2 || !this.f54104a.m20139a(ieVar.f54104a))) {
            return false;
        }
        boolean c = m19959c();
        boolean c2 = ieVar.m19959c();
        if ((c || c2) && (!c || !c2 || !this.f54110b.equals(ieVar.f54110b))) {
            return false;
        }
        boolean d = m19956d();
        boolean d2 = ieVar.m19956d();
        if ((d || d2) && (!d || !d2 || !this.f54112c.equals(ieVar.f54112c))) {
            return false;
        }
        boolean e = m19954e();
        boolean e2 = ieVar.m19954e();
        if (((e || e2) && (!e || !e2 || !this.f54113d.equals(ieVar.f54113d))) || this.f54109a != ieVar.f54109a) {
            return false;
        }
        boolean g = m19952g();
        boolean g2 = ieVar.m19952g();
        if ((g || g2) && (!g || !g2 || !this.f54114e.equals(ieVar.f54114e))) {
            return false;
        }
        boolean h = m19951h();
        boolean h2 = ieVar.m19951h();
        if ((h || h2) && (!h || !h2 || !this.f54108a.equals(ieVar.f54108a))) {
            return false;
        }
        boolean i = m19950i();
        boolean i2 = ieVar.m19950i();
        if ((i || i2) && (!i || !i2 || !this.f54115f.equals(ieVar.f54115f))) {
            return false;
        }
        boolean j = m19949j();
        boolean j2 = ieVar.m19949j();
        if ((j || j2) && (!j || !j2 || !this.f54116g.equals(ieVar.f54116g))) {
            return false;
        }
        boolean k = m19948k();
        boolean k2 = ieVar.m19948k();
        if ((k || k2) && (!k || !k2 || !this.f54117h.equals(ieVar.f54117h))) {
            return false;
        }
        boolean l = m19947l();
        boolean l2 = ieVar.m19947l();
        if ((l || l2) && (!l || !l2 || !this.f54118i.equals(ieVar.f54118i))) {
            return false;
        }
        boolean m = m19946m();
        boolean m2 = ieVar.m19946m();
        if ((m || m2) && (!m || !m2 || !this.f54106a.equals(ieVar.f54106a))) {
            return false;
        }
        boolean n = m19945n();
        boolean n2 = ieVar.m19945n();
        if ((n || n2) && (!n || !n2 || this.f54103a != ieVar.f54103a)) {
            return false;
        }
        boolean o = m19944o();
        boolean o2 = ieVar.m19944o();
        if (o || o2) {
            return o && o2 && this.f54111b == ieVar.f54111b;
        }
        return true;
    }

    /* renamed from: a */
    public byte[] m19974a() {
        m19969a(C17002gq.m20323c(this.f54106a));
        return this.f54106a.array();
    }

    /* renamed from: b */
    public C17048ie m19962b(String str) {
        this.f54112c = str;
        return this;
    }

    /* renamed from: b */
    public String m19964b() {
        return this.f54112c;
    }

    @Override // com.xiaomi.push.AbstractC17060iq
    /* renamed from: b */
    public void mo19719b(AbstractC17015gz gzVar) {
        m19976a();
        gzVar.mo19685a(f54087j);
        if (this.f54105a != null && m19975a()) {
            gzVar.mo19688a(f54088k);
            gzVar.mo19684a(this.f54105a);
            gzVar.mo19679b();
        }
        if (this.f54104a != null && m19963b()) {
            gzVar.mo19688a(f54089l);
            this.f54104a.mo19719b(gzVar);
            gzVar.mo19679b();
        }
        if (this.f54110b != null) {
            gzVar.mo19688a(f54090m);
            gzVar.mo19684a(this.f54110b);
            gzVar.mo19679b();
        }
        if (this.f54112c != null && m19956d()) {
            gzVar.mo19688a(f54091n);
            gzVar.mo19684a(this.f54112c);
            gzVar.mo19679b();
        }
        if (this.f54113d != null && m19954e()) {
            gzVar.mo19688a(f54092o);
            gzVar.mo19684a(this.f54113d);
            gzVar.mo19679b();
        }
        gzVar.mo19688a(f54093p);
        gzVar.mo19681a(this.f54109a);
        gzVar.mo19679b();
        if (this.f54114e != null && m19952g()) {
            gzVar.mo19688a(f54094q);
            gzVar.mo19684a(this.f54114e);
            gzVar.mo19679b();
        }
        if (this.f54108a != null && m19951h()) {
            gzVar.mo19688a(f54095r);
            gzVar.mo19686a(new C17014gy((byte) 11, (byte) 11, this.f54108a.size()));
            for (Map.Entry<String, String> entry : this.f54108a.entrySet()) {
                gzVar.mo19684a(entry.getKey());
                gzVar.mo19684a(entry.getValue());
            }
            gzVar.mo19675d();
            gzVar.mo19679b();
        }
        if (this.f54115f != null && m19950i()) {
            gzVar.mo19688a(f54096s);
            gzVar.mo19684a(this.f54115f);
            gzVar.mo19679b();
        }
        if (this.f54116g != null && m19949j()) {
            gzVar.mo19688a(f54097t);
            gzVar.mo19684a(this.f54116g);
            gzVar.mo19679b();
        }
        if (this.f54117h != null && m19948k()) {
            gzVar.mo19688a(f54098u);
            gzVar.mo19684a(this.f54117h);
            gzVar.mo19679b();
        }
        if (this.f54118i != null && m19947l()) {
            gzVar.mo19688a(f54099v);
            gzVar.mo19684a(this.f54118i);
            gzVar.mo19679b();
        }
        if (this.f54106a != null && m19946m()) {
            gzVar.mo19688a(f54100w);
            gzVar.mo19683a(this.f54106a);
            gzVar.mo19679b();
        }
        if (m19945n()) {
            gzVar.mo19688a(f54101x);
            gzVar.mo19689a(this.f54103a);
            gzVar.mo19679b();
        }
        if (m19944o()) {
            gzVar.mo19688a(f54102y);
            gzVar.mo19681a(this.f54111b);
            gzVar.mo19679b();
        }
        gzVar.mo19677c();
        gzVar.mo19692a();
    }

    /* renamed from: b */
    public void m19961b(boolean z) {
        this.f54107a.set(1, z);
    }

    /* renamed from: b */
    public boolean m19963b() {
        return this.f54104a != null;
    }

    /* renamed from: c */
    public C17048ie m19958c(String str) {
        this.f54113d = str;
        return this;
    }

    /* renamed from: c */
    public String m19960c() {
        return this.f54115f;
    }

    /* renamed from: c */
    public void m19957c(boolean z) {
        this.f54107a.set(2, z);
    }

    /* renamed from: c */
    public boolean m19959c() {
        return this.f54110b != null;
    }

    /* renamed from: d */
    public C17048ie m19955d(String str) {
        this.f54115f = str;
        return this;
    }

    /* renamed from: d */
    public boolean m19956d() {
        return this.f54112c != null;
    }

    /* renamed from: e */
    public boolean m19954e() {
        return this.f54113d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C17048ie)) {
            return m19972a((C17048ie) obj);
        }
        return false;
    }

    /* renamed from: f */
    public boolean m19953f() {
        return this.f54107a.get(0);
    }

    /* renamed from: g */
    public boolean m19952g() {
        return this.f54114e != null;
    }

    /* renamed from: h */
    public boolean m19951h() {
        return this.f54108a != null;
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: i */
    public boolean m19950i() {
        return this.f54115f != null;
    }

    /* renamed from: j */
    public boolean m19949j() {
        return this.f54116g != null;
    }

    /* renamed from: k */
    public boolean m19948k() {
        return this.f54117h != null;
    }

    /* renamed from: l */
    public boolean m19947l() {
        return this.f54118i != null;
    }

    /* renamed from: m */
    public boolean m19946m() {
        return this.f54106a != null;
    }

    /* renamed from: n */
    public boolean m19945n() {
        return this.f54107a.get(1);
    }

    /* renamed from: o */
    public boolean m19944o() {
        return this.f54107a.get(2);
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionNotification(");
        if (m19975a()) {
            sb.append("debug:");
            String str = this.f54105a;
            if (str == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m19963b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            C17037hu huVar = this.f54104a;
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
        String str2 = this.f54110b;
        if (str2 == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str2);
        }
        if (m19956d()) {
            sb.append(", ");
            sb.append("appId:");
            String str3 = this.f54112c;
            if (str3 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str3);
            }
        }
        if (m19954e()) {
            sb.append(", ");
            sb.append("type:");
            String str4 = this.f54113d;
            if (str4 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str4);
            }
        }
        sb.append(", ");
        sb.append("requireAck:");
        sb.append(this.f54109a);
        if (m19952g()) {
            sb.append(", ");
            sb.append("payload:");
            String str5 = this.f54114e;
            if (str5 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str5);
            }
        }
        if (m19951h()) {
            sb.append(", ");
            sb.append("extra:");
            Map<String, String> map = this.f54108a;
            if (map == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(map);
            }
        }
        if (m19950i()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f54115f;
            if (str6 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str6);
            }
        }
        if (m19949j()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f54116g;
            if (str7 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str7);
            }
        }
        if (m19948k()) {
            sb.append(", ");
            sb.append("regId:");
            String str8 = this.f54117h;
            if (str8 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str8);
            }
        }
        if (m19947l()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str9 = this.f54118i;
            if (str9 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str9);
            }
        }
        if (m19946m()) {
            sb.append(", ");
            sb.append("binaryExtra:");
            ByteBuffer byteBuffer = this.f54106a;
            if (byteBuffer == null) {
                sb.append(Constants.f8361n);
            } else {
                C17002gq.m20332a(byteBuffer, sb);
            }
        }
        if (m19945n()) {
            sb.append(", ");
            sb.append("createdTs:");
            sb.append(this.f54103a);
        }
        if (m19944o()) {
            sb.append(", ");
            sb.append("alreadyLogClickInXmq:");
            sb.append(this.f54111b);
        }
        sb.append(")");
        return sb.toString();
    }
}
