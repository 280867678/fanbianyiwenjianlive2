package com.xiaomi.push;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.xiaomi.push.ie */
/* loaded from: classes2.dex */
public class C6570ie implements AbstractC6582iq<C6570ie, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public long f25403a;

    /* renamed from: a */
    public C6559hu f25404a;

    /* renamed from: a */
    public String f25405a;

    /* renamed from: a */
    public ByteBuffer f25406a;

    /* renamed from: a */
    private BitSet f25407a;

    /* renamed from: a */
    public Map<String, String> f25408a;

    /* renamed from: a */
    public boolean f25409a;

    /* renamed from: b */
    public String f25410b;

    /* renamed from: b */
    public boolean f25411b;

    /* renamed from: c */
    public String f25412c;

    /* renamed from: d */
    public String f25413d;

    /* renamed from: e */
    public String f25414e;

    /* renamed from: f */
    public String f25415f;

    /* renamed from: g */
    public String f25416g;

    /* renamed from: h */
    public String f25417h;

    /* renamed from: i */
    public String f25418i;

    /* renamed from: a */
    private static final C6604jg f25388a = new C6604jg("XmPushActionNotification");

    /* renamed from: a */
    private static final C6592iy f25387a = new C6592iy("", (byte) 11, 1);

    /* renamed from: b */
    private static final C6592iy f25389b = new C6592iy("", (byte) 12, 2);

    /* renamed from: c */
    private static final C6592iy f25390c = new C6592iy("", (byte) 11, 3);

    /* renamed from: d */
    private static final C6592iy f25391d = new C6592iy("", (byte) 11, 4);

    /* renamed from: e */
    private static final C6592iy f25392e = new C6592iy("", (byte) 11, 5);

    /* renamed from: f */
    private static final C6592iy f25393f = new C6592iy("", (byte) 2, 6);

    /* renamed from: g */
    private static final C6592iy f25394g = new C6592iy("", (byte) 11, 7);

    /* renamed from: h */
    private static final C6592iy f25395h = new C6592iy("", (byte) 13, 8);

    /* renamed from: i */
    private static final C6592iy f25396i = new C6592iy("", (byte) 11, 9);

    /* renamed from: j */
    private static final C6592iy f25397j = new C6592iy("", (byte) 11, 10);

    /* renamed from: k */
    private static final C6592iy f25398k = new C6592iy("", (byte) 11, 12);

    /* renamed from: l */
    private static final C6592iy f25399l = new C6592iy("", (byte) 11, 13);

    /* renamed from: m */
    private static final C6592iy f25400m = new C6592iy("", (byte) 11, 14);

    /* renamed from: n */
    private static final C6592iy f25401n = new C6592iy("", (byte) 10, 15);

    /* renamed from: o */
    private static final C6592iy f25402o = new C6592iy("", (byte) 2, 20);

    public C6570ie() {
        this.f25407a = new BitSet(3);
        this.f25409a = true;
        this.f25411b = false;
    }

    public C6570ie(String str, boolean z) {
        this();
        this.f25410b = str;
        this.f25409a = z;
        m1262a(true);
    }

    /* renamed from: a */
    public int compareTo(C6570ie ieVar) {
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
        int compareTo = Boolean.valueOf(m1271a()).compareTo(Boolean.valueOf(ieVar.m1271a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m1271a() && (a15 = C6583ir.m1008a(this.f25405a, ieVar.f25405a)) != 0) {
            return a15;
        }
        int compareTo2 = Boolean.valueOf(m1259b()).compareTo(Boolean.valueOf(ieVar.m1259b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m1259b() && (a14 = C6583ir.m1009a(this.f25404a, ieVar.f25404a)) != 0) {
            return a14;
        }
        int compareTo3 = Boolean.valueOf(m1255c()).compareTo(Boolean.valueOf(ieVar.m1255c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m1255c() && (a13 = C6583ir.m1008a(this.f25410b, ieVar.f25410b)) != 0) {
            return a13;
        }
        int compareTo4 = Boolean.valueOf(m1252d()).compareTo(Boolean.valueOf(ieVar.m1252d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (m1252d() && (a12 = C6583ir.m1008a(this.f25412c, ieVar.f25412c)) != 0) {
            return a12;
        }
        int compareTo5 = Boolean.valueOf(m1250e()).compareTo(Boolean.valueOf(ieVar.m1250e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (m1250e() && (a11 = C6583ir.m1008a(this.f25413d, ieVar.f25413d)) != 0) {
            return a11;
        }
        int compareTo6 = Boolean.valueOf(m1249f()).compareTo(Boolean.valueOf(ieVar.m1249f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (m1249f() && (a10 = C6583ir.m998a(this.f25409a, ieVar.f25409a)) != 0) {
            return a10;
        }
        int compareTo7 = Boolean.valueOf(m1248g()).compareTo(Boolean.valueOf(ieVar.m1248g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (m1248g() && (a9 = C6583ir.m1008a(this.f25414e, ieVar.f25414e)) != 0) {
            return a9;
        }
        int compareTo8 = Boolean.valueOf(m1247h()).compareTo(Boolean.valueOf(ieVar.m1247h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (m1247h() && (a8 = C6583ir.m1001a(this.f25408a, ieVar.f25408a)) != 0) {
            return a8;
        }
        int compareTo9 = Boolean.valueOf(m1246i()).compareTo(Boolean.valueOf(ieVar.m1246i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (m1246i() && (a7 = C6583ir.m1008a(this.f25415f, ieVar.f25415f)) != 0) {
            return a7;
        }
        int compareTo10 = Boolean.valueOf(m1245j()).compareTo(Boolean.valueOf(ieVar.m1245j()));
        if (compareTo10 != 0) {
            return compareTo10;
        }
        if (m1245j() && (a6 = C6583ir.m1008a(this.f25416g, ieVar.f25416g)) != 0) {
            return a6;
        }
        int compareTo11 = Boolean.valueOf(m1244k()).compareTo(Boolean.valueOf(ieVar.m1244k()));
        if (compareTo11 != 0) {
            return compareTo11;
        }
        if (m1244k() && (a5 = C6583ir.m1008a(this.f25417h, ieVar.f25417h)) != 0) {
            return a5;
        }
        int compareTo12 = Boolean.valueOf(m1243l()).compareTo(Boolean.valueOf(ieVar.m1243l()));
        if (compareTo12 != 0) {
            return compareTo12;
        }
        if (m1243l() && (a4 = C6583ir.m1008a(this.f25418i, ieVar.f25418i)) != 0) {
            return a4;
        }
        int compareTo13 = Boolean.valueOf(m1242m()).compareTo(Boolean.valueOf(ieVar.m1242m()));
        if (compareTo13 != 0) {
            return compareTo13;
        }
        if (m1242m() && (a3 = C6583ir.m1009a(this.f25406a, ieVar.f25406a)) != 0) {
            return a3;
        }
        int compareTo14 = Boolean.valueOf(m1241n()).compareTo(Boolean.valueOf(ieVar.m1241n()));
        if (compareTo14 != 0) {
            return compareTo14;
        }
        if (m1241n() && (a2 = C6583ir.m1010a(this.f25403a, ieVar.f25403a)) != 0) {
            return a2;
        }
        int compareTo15 = Boolean.valueOf(m1240o()).compareTo(Boolean.valueOf(ieVar.m1240o()));
        if (compareTo15 != 0) {
            return compareTo15;
        }
        if (!m1240o() || (a = C6583ir.m998a(this.f25411b, ieVar.f25411b)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public C6559hu m1275a() {
        return this.f25404a;
    }

    /* renamed from: a */
    public C6570ie m1267a(String str) {
        this.f25410b = str;
        return this;
    }

    /* renamed from: a */
    public C6570ie m1265a(ByteBuffer byteBuffer) {
        this.f25406a = byteBuffer;
        return this;
    }

    /* renamed from: a */
    public C6570ie m1264a(Map<String, String> map) {
        this.f25408a = map;
        return this;
    }

    /* renamed from: a */
    public C6570ie m1263a(boolean z) {
        this.f25409a = z;
        m1262a(true);
        return this;
    }

    /* renamed from: a */
    public C6570ie m1261a(byte[] bArr) {
        m1265a(ByteBuffer.wrap(bArr));
        return this;
    }

    /* renamed from: a */
    public String m1274a() {
        return this.f25410b;
    }

    /* renamed from: a */
    public Map<String, String> m1273a() {
        return this.f25408a;
    }

    /* renamed from: a */
    public void m1272a() {
        if (this.f25410b == null) {
            throw new C6600jc("Required field 'id' was not present! Struct: " + toString());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.xiaomi.push.AbstractC6582iq
    /* renamed from: a */
    public void mo1015a(AbstractC6599jb jbVar) {
        jbVar.m978a();
        while (true) {
            C6592iy a = jbVar.m982a();
            if (a.f25701a == 0) {
                jbVar.mo957f();
                if (m1249f()) {
                    m1272a();
                    return;
                }
                throw new C6600jc("Required field 'requireAck' was not found in serialized data! Struct: " + toString());
            }
            short s = a.f25703a;
            if (s != 20) {
                switch (s) {
                    case 1:
                        if (a.f25701a == 11) {
                            this.f25405a = jbVar.m977a();
                            break;
                        }
                        C6602je.m951a(jbVar, a.f25701a);
                        break;
                    case 2:
                        if (a.f25701a == 12) {
                            this.f25404a = new C6559hu();
                            this.f25404a.mo1015a(jbVar);
                            break;
                        }
                        C6602je.m951a(jbVar, a.f25701a);
                        break;
                    case 3:
                        if (a.f25701a == 11) {
                            this.f25410b = jbVar.m977a();
                            break;
                        }
                        C6602je.m951a(jbVar, a.f25701a);
                        break;
                    case 4:
                        if (a.f25701a == 11) {
                            this.f25412c = jbVar.m977a();
                            break;
                        }
                        C6602je.m951a(jbVar, a.f25701a);
                        break;
                    case 5:
                        if (a.f25701a == 11) {
                            this.f25413d = jbVar.m977a();
                            break;
                        }
                        C6602je.m951a(jbVar, a.f25701a);
                        break;
                    case 6:
                        if (a.f25701a == 2) {
                            this.f25409a = jbVar.m973a();
                            m1262a(true);
                            break;
                        }
                        C6602je.m951a(jbVar, a.f25701a);
                        break;
                    case 7:
                        if (a.f25701a == 11) {
                            this.f25414e = jbVar.m977a();
                            break;
                        }
                        C6602je.m951a(jbVar, a.f25701a);
                        break;
                    case 8:
                        if (a.f25701a == 13) {
                            C6598ja a2 = jbVar.m980a();
                            this.f25408a = new HashMap(a2.f25712a * 2);
                            for (int i = 0; i < a2.f25712a; i++) {
                                this.f25408a.put(jbVar.m977a(), jbVar.m977a());
                            }
                            jbVar.mo955h();
                            break;
                        }
                        C6602je.m951a(jbVar, a.f25701a);
                        break;
                    case 9:
                        if (a.f25701a == 11) {
                            this.f25415f = jbVar.m977a();
                            break;
                        }
                        C6602je.m951a(jbVar, a.f25701a);
                        break;
                    case 10:
                        if (a.f25701a == 11) {
                            this.f25416g = jbVar.m977a();
                            break;
                        }
                        C6602je.m951a(jbVar, a.f25701a);
                        break;
                    default:
                        switch (s) {
                            case 12:
                                if (a.f25701a == 11) {
                                    this.f25417h = jbVar.m977a();
                                    break;
                                }
                                C6602je.m951a(jbVar, a.f25701a);
                                break;
                            case 13:
                                if (a.f25701a == 11) {
                                    this.f25418i = jbVar.m977a();
                                    break;
                                }
                                C6602je.m951a(jbVar, a.f25701a);
                                break;
                            case 14:
                                if (a.f25701a == 11) {
                                    this.f25406a = jbVar.m976a();
                                    break;
                                }
                                C6602je.m951a(jbVar, a.f25701a);
                                break;
                            case 15:
                                if (a.f25701a == 10) {
                                    this.f25403a = jbVar.m983a();
                                    m1257b(true);
                                    break;
                                }
                                C6602je.m951a(jbVar, a.f25701a);
                                break;
                            default:
                                C6602je.m951a(jbVar, a.f25701a);
                                break;
                        }
                }
                jbVar.mo956g();
            } else {
                if (a.f25701a == 2) {
                    this.f25411b = jbVar.m973a();
                    m1253c(true);
                    jbVar.mo956g();
                }
                C6602je.m951a(jbVar, a.f25701a);
                jbVar.mo956g();
            }
        }
    }

    /* renamed from: a */
    public void m1266a(String str, String str2) {
        if (this.f25408a == null) {
            this.f25408a = new HashMap();
        }
        this.f25408a.put(str, str2);
    }

    /* renamed from: a */
    public void m1262a(boolean z) {
        this.f25407a.set(0, z);
    }

    /* renamed from: a */
    public boolean m1271a() {
        return this.f25405a != null;
    }

    /* renamed from: a */
    public boolean m1268a(C6570ie ieVar) {
        if (ieVar == null) {
            return false;
        }
        boolean a = m1271a();
        boolean a2 = ieVar.m1271a();
        if ((a || a2) && (!a || !a2 || !this.f25405a.equals(ieVar.f25405a))) {
            return false;
        }
        boolean b = m1259b();
        boolean b2 = ieVar.m1259b();
        if ((b || b2) && (!b || !b2 || !this.f25404a.m1473a(ieVar.f25404a))) {
            return false;
        }
        boolean c = m1255c();
        boolean c2 = ieVar.m1255c();
        if ((c || c2) && (!c || !c2 || !this.f25410b.equals(ieVar.f25410b))) {
            return false;
        }
        boolean d = m1252d();
        boolean d2 = ieVar.m1252d();
        if ((d || d2) && (!d || !d2 || !this.f25412c.equals(ieVar.f25412c))) {
            return false;
        }
        boolean e = m1250e();
        boolean e2 = ieVar.m1250e();
        if (((e || e2) && (!e || !e2 || !this.f25413d.equals(ieVar.f25413d))) || this.f25409a != ieVar.f25409a) {
            return false;
        }
        boolean g = m1248g();
        boolean g2 = ieVar.m1248g();
        if ((g || g2) && (!g || !g2 || !this.f25414e.equals(ieVar.f25414e))) {
            return false;
        }
        boolean h = m1247h();
        boolean h2 = ieVar.m1247h();
        if ((h || h2) && (!h || !h2 || !this.f25408a.equals(ieVar.f25408a))) {
            return false;
        }
        boolean i = m1246i();
        boolean i2 = ieVar.m1246i();
        if ((i || i2) && (!i || !i2 || !this.f25415f.equals(ieVar.f25415f))) {
            return false;
        }
        boolean j = m1245j();
        boolean j2 = ieVar.m1245j();
        if ((j || j2) && (!j || !j2 || !this.f25416g.equals(ieVar.f25416g))) {
            return false;
        }
        boolean k = m1244k();
        boolean k2 = ieVar.m1244k();
        if ((k || k2) && (!k || !k2 || !this.f25417h.equals(ieVar.f25417h))) {
            return false;
        }
        boolean l = m1243l();
        boolean l2 = ieVar.m1243l();
        if ((l || l2) && (!l || !l2 || !this.f25418i.equals(ieVar.f25418i))) {
            return false;
        }
        boolean m = m1242m();
        boolean m2 = ieVar.m1242m();
        if ((m || m2) && (!m || !m2 || !this.f25406a.equals(ieVar.f25406a))) {
            return false;
        }
        boolean n = m1241n();
        boolean n2 = ieVar.m1241n();
        if ((n || n2) && (!n || !n2 || this.f25403a != ieVar.f25403a)) {
            return false;
        }
        boolean o = m1240o();
        boolean o2 = ieVar.m1240o();
        if (o || o2) {
            return o && o2 && this.f25411b == ieVar.f25411b;
        }
        return true;
    }

    /* renamed from: a */
    public byte[] m1270a() {
        m1265a(C6583ir.m1007a(this.f25406a));
        return this.f25406a.array();
    }

    /* renamed from: b */
    public C6570ie m1258b(String str) {
        this.f25412c = str;
        return this;
    }

    /* renamed from: b */
    public String m1260b() {
        return this.f25412c;
    }

    @Override // com.xiaomi.push.AbstractC6582iq
    /* renamed from: b */
    public void mo1014b(AbstractC6599jb jbVar) {
        m1272a();
        jbVar.mo966a(f25388a);
        if (this.f25405a != null && m1271a()) {
            jbVar.mo969a(f25387a);
            jbVar.mo965a(this.f25405a);
            jbVar.mo961b();
        }
        if (this.f25404a != null && m1259b()) {
            jbVar.mo969a(f25389b);
            this.f25404a.mo1014b(jbVar);
            jbVar.mo961b();
        }
        if (this.f25410b != null) {
            jbVar.mo969a(f25390c);
            jbVar.mo965a(this.f25410b);
            jbVar.mo961b();
        }
        if (this.f25412c != null && m1252d()) {
            jbVar.mo969a(f25391d);
            jbVar.mo965a(this.f25412c);
            jbVar.mo961b();
        }
        if (this.f25413d != null && m1250e()) {
            jbVar.mo969a(f25392e);
            jbVar.mo965a(this.f25413d);
            jbVar.mo961b();
        }
        jbVar.mo969a(f25393f);
        jbVar.mo962a(this.f25409a);
        jbVar.mo961b();
        if (this.f25414e != null && m1248g()) {
            jbVar.mo969a(f25394g);
            jbVar.mo965a(this.f25414e);
            jbVar.mo961b();
        }
        if (this.f25408a != null && m1247h()) {
            jbVar.mo969a(f25395h);
            jbVar.mo967a(new C6598ja((byte) 11, (byte) 11, this.f25408a.size()));
            for (Map.Entry<String, String> entry : this.f25408a.entrySet()) {
                jbVar.mo965a(entry.getKey());
                jbVar.mo965a(entry.getValue());
            }
            jbVar.mo959d();
            jbVar.mo961b();
        }
        if (this.f25415f != null && m1246i()) {
            jbVar.mo969a(f25396i);
            jbVar.mo965a(this.f25415f);
            jbVar.mo961b();
        }
        if (this.f25416g != null && m1245j()) {
            jbVar.mo969a(f25397j);
            jbVar.mo965a(this.f25416g);
            jbVar.mo961b();
        }
        if (this.f25417h != null && m1244k()) {
            jbVar.mo969a(f25398k);
            jbVar.mo965a(this.f25417h);
            jbVar.mo961b();
        }
        if (this.f25418i != null && m1243l()) {
            jbVar.mo969a(f25399l);
            jbVar.mo965a(this.f25418i);
            jbVar.mo961b();
        }
        if (this.f25406a != null && m1242m()) {
            jbVar.mo969a(f25400m);
            jbVar.mo964a(this.f25406a);
            jbVar.mo961b();
        }
        if (m1241n()) {
            jbVar.mo969a(f25401n);
            jbVar.mo970a(this.f25403a);
            jbVar.mo961b();
        }
        if (m1240o()) {
            jbVar.mo969a(f25402o);
            jbVar.mo962a(this.f25411b);
            jbVar.mo961b();
        }
        jbVar.mo960c();
        jbVar.m974a();
    }

    /* renamed from: b */
    public void m1257b(boolean z) {
        this.f25407a.set(1, z);
    }

    /* renamed from: b */
    public boolean m1259b() {
        return this.f25404a != null;
    }

    /* renamed from: c */
    public C6570ie m1254c(String str) {
        this.f25413d = str;
        return this;
    }

    /* renamed from: c */
    public String m1256c() {
        return this.f25415f;
    }

    /* renamed from: c */
    public void m1253c(boolean z) {
        this.f25407a.set(2, z);
    }

    /* renamed from: c */
    public boolean m1255c() {
        return this.f25410b != null;
    }

    /* renamed from: d */
    public C6570ie m1251d(String str) {
        this.f25415f = str;
        return this;
    }

    /* renamed from: d */
    public boolean m1252d() {
        return this.f25412c != null;
    }

    /* renamed from: e */
    public boolean m1250e() {
        return this.f25413d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C6570ie)) {
            return m1268a((C6570ie) obj);
        }
        return false;
    }

    /* renamed from: f */
    public boolean m1249f() {
        return this.f25407a.get(0);
    }

    /* renamed from: g */
    public boolean m1248g() {
        return this.f25414e != null;
    }

    /* renamed from: h */
    public boolean m1247h() {
        return this.f25408a != null;
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: i */
    public boolean m1246i() {
        return this.f25415f != null;
    }

    /* renamed from: j */
    public boolean m1245j() {
        return this.f25416g != null;
    }

    /* renamed from: k */
    public boolean m1244k() {
        return this.f25417h != null;
    }

    /* renamed from: l */
    public boolean m1243l() {
        return this.f25418i != null;
    }

    /* renamed from: m */
    public boolean m1242m() {
        return this.f25406a != null;
    }

    /* renamed from: n */
    public boolean m1241n() {
        return this.f25407a.get(1);
    }

    /* renamed from: o */
    public boolean m1240o() {
        return this.f25407a.get(2);
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionNotification(");
        if (m1271a()) {
            sb.append("debug:");
            String str = this.f25405a;
            if (str == null) {
                str = "null";
            }
            sb.append(str);
            z = false;
        } else {
            z = true;
        }
        if (m1259b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            C6559hu huVar = this.f25404a;
            if (huVar == null) {
                sb.append("null");
            } else {
                sb.append(huVar);
            }
            z = false;
        }
        if (!z) {
            sb.append(", ");
        }
        sb.append("id:");
        String str2 = this.f25410b;
        if (str2 == null) {
            str2 = "null";
        }
        sb.append(str2);
        if (m1252d()) {
            sb.append(", ");
            sb.append("appId:");
            String str3 = this.f25412c;
            if (str3 == null) {
                str3 = "null";
            }
            sb.append(str3);
        }
        if (m1250e()) {
            sb.append(", ");
            sb.append("type:");
            String str4 = this.f25413d;
            if (str4 == null) {
                str4 = "null";
            }
            sb.append(str4);
        }
        sb.append(", ");
        sb.append("requireAck:");
        sb.append(this.f25409a);
        if (m1248g()) {
            sb.append(", ");
            sb.append("payload:");
            String str5 = this.f25414e;
            if (str5 == null) {
                str5 = "null";
            }
            sb.append(str5);
        }
        if (m1247h()) {
            sb.append(", ");
            sb.append("extra:");
            Map<String, String> map = this.f25408a;
            if (map == null) {
                sb.append("null");
            } else {
                sb.append(map);
            }
        }
        if (m1246i()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f25415f;
            if (str6 == null) {
                str6 = "null";
            }
            sb.append(str6);
        }
        if (m1245j()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f25416g;
            if (str7 == null) {
                str7 = "null";
            }
            sb.append(str7);
        }
        if (m1244k()) {
            sb.append(", ");
            sb.append("regId:");
            String str8 = this.f25417h;
            if (str8 == null) {
                str8 = "null";
            }
            sb.append(str8);
        }
        if (m1243l()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str9 = this.f25418i;
            if (str9 == null) {
                str9 = "null";
            }
            sb.append(str9);
        }
        if (m1242m()) {
            sb.append(", ");
            sb.append("binaryExtra:");
            ByteBuffer byteBuffer = this.f25406a;
            if (byteBuffer == null) {
                sb.append("null");
            } else {
                C6583ir.m1004a(byteBuffer, sb);
            }
        }
        if (m1241n()) {
            sb.append(", ");
            sb.append("createdTs:");
            sb.append(this.f25403a);
        }
        if (m1240o()) {
            sb.append(", ");
            sb.append("alreadyLogClickInXmq:");
            sb.append(this.f25411b);
        }
        sb.append(")");
        return sb.toString();
    }
}
