package com.xiaomi.push;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.BitSet;

/* renamed from: com.xiaomi.push.ib */
/* loaded from: classes2.dex */
public class C6567ib implements AbstractC6582iq<C6567ib, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public EnumC6544hf f25372a;

    /* renamed from: a */
    public C6557hs f25373a;

    /* renamed from: a */
    public C6559hu f25374a;

    /* renamed from: a */
    public String f25375a;

    /* renamed from: a */
    public ByteBuffer f25376a;

    /* renamed from: b */
    public String f25379b;

    /* renamed from: a */
    private static final C6604jg f25364a = new C6604jg("XmPushActionContainer");

    /* renamed from: a */
    private static final C6592iy f25363a = new C6592iy("", (byte) 8, 1);

    /* renamed from: b */
    private static final C6592iy f25365b = new C6592iy("", (byte) 2, 2);

    /* renamed from: c */
    private static final C6592iy f25366c = new C6592iy("", (byte) 2, 3);

    /* renamed from: d */
    private static final C6592iy f25367d = new C6592iy("", (byte) 11, 4);

    /* renamed from: e */
    private static final C6592iy f25368e = new C6592iy("", (byte) 11, 5);

    /* renamed from: f */
    private static final C6592iy f25369f = new C6592iy("", (byte) 11, 6);

    /* renamed from: g */
    private static final C6592iy f25370g = new C6592iy("", (byte) 12, 7);

    /* renamed from: h */
    private static final C6592iy f25371h = new C6592iy("", (byte) 12, 8);

    /* renamed from: a */
    private BitSet f25377a = new BitSet(2);

    /* renamed from: a */
    public boolean f25378a = true;

    /* renamed from: b */
    public boolean f25380b = true;

    /* renamed from: a */
    public int compareTo(C6567ib ibVar) {
        int a;
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        int a8;
        if (!getClass().equals(ibVar.getClass())) {
            return getClass().getName().compareTo(ibVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m1308a()).compareTo(Boolean.valueOf(ibVar.m1308a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m1308a() && (a8 = C6583ir.m1009a(this.f25372a, ibVar.f25372a)) != 0) {
            return a8;
        }
        int compareTo2 = Boolean.valueOf(m1292c()).compareTo(Boolean.valueOf(ibVar.m1292c()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m1292c() && (a7 = C6583ir.m998a(this.f25378a, ibVar.f25378a)) != 0) {
            return a7;
        }
        int compareTo3 = Boolean.valueOf(m1291d()).compareTo(Boolean.valueOf(ibVar.m1291d()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m1291d() && (a6 = C6583ir.m998a(this.f25380b, ibVar.f25380b)) != 0) {
            return a6;
        }
        int compareTo4 = Boolean.valueOf(m1290e()).compareTo(Boolean.valueOf(ibVar.m1290e()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (m1290e() && (a5 = C6583ir.m1009a(this.f25376a, ibVar.f25376a)) != 0) {
            return a5;
        }
        int compareTo5 = Boolean.valueOf(m1289f()).compareTo(Boolean.valueOf(ibVar.m1289f()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (m1289f() && (a4 = C6583ir.m1008a(this.f25375a, ibVar.f25375a)) != 0) {
            return a4;
        }
        int compareTo6 = Boolean.valueOf(m1288g()).compareTo(Boolean.valueOf(ibVar.m1288g()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (m1288g() && (a3 = C6583ir.m1008a(this.f25379b, ibVar.f25379b)) != 0) {
            return a3;
        }
        int compareTo7 = Boolean.valueOf(m1287h()).compareTo(Boolean.valueOf(ibVar.m1287h()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (m1287h() && (a2 = C6583ir.m1009a(this.f25374a, ibVar.f25374a)) != 0) {
            return a2;
        }
        int compareTo8 = Boolean.valueOf(m1286i()).compareTo(Boolean.valueOf(ibVar.m1286i()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (!m1286i() || (a = C6583ir.m1009a(this.f25373a, ibVar.f25373a)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public EnumC6544hf m1312a() {
        return this.f25372a;
    }

    /* renamed from: a */
    public C6557hs m1311a() {
        return this.f25373a;
    }

    /* renamed from: a */
    public C6567ib m1306a(EnumC6544hf hfVar) {
        this.f25372a = hfVar;
        return this;
    }

    /* renamed from: a */
    public C6567ib m1305a(C6557hs hsVar) {
        this.f25373a = hsVar;
        return this;
    }

    /* renamed from: a */
    public C6567ib m1304a(C6559hu huVar) {
        this.f25374a = huVar;
        return this;
    }

    /* renamed from: a */
    public C6567ib m1301a(String str) {
        this.f25375a = str;
        return this;
    }

    /* renamed from: a */
    public C6567ib m1300a(ByteBuffer byteBuffer) {
        this.f25376a = byteBuffer;
        return this;
    }

    /* renamed from: a */
    public C6567ib m1299a(boolean z) {
        this.f25378a = z;
        m1298a(true);
        return this;
    }

    /* renamed from: a */
    public String m1310a() {
        return this.f25375a;
    }

    /* renamed from: a */
    public void m1309a() {
        if (this.f25372a == null) {
            throw new C6600jc("Required field 'action' was not present! Struct: " + toString());
        } else if (this.f25376a == null) {
            throw new C6600jc("Required field 'pushAction' was not present! Struct: " + toString());
        } else if (this.f25374a == null) {
            throw new C6600jc("Required field 'target' was not present! Struct: " + toString());
        }
    }

    @Override // com.xiaomi.push.AbstractC6582iq
    /* renamed from: a */
    public void mo1015a(AbstractC6599jb jbVar) {
        jbVar.m978a();
        while (true) {
            C6592iy a = jbVar.m982a();
            if (a.f25701a == 0) {
                jbVar.mo957f();
                if (!m1292c()) {
                    throw new C6600jc("Required field 'encryptAction' was not found in serialized data! Struct: " + toString());
                } else if (m1291d()) {
                    m1309a();
                    return;
                } else {
                    throw new C6600jc("Required field 'isRequest' was not found in serialized data! Struct: " + toString());
                }
            } else {
                switch (a.f25703a) {
                    case 1:
                        if (a.f25701a == 8) {
                            this.f25372a = EnumC6544hf.m1642a(jbVar.m984a());
                            continue;
                            jbVar.mo956g();
                        }
                        break;
                    case 2:
                        if (a.f25701a == 2) {
                            this.f25378a = jbVar.m973a();
                            m1298a(true);
                            continue;
                            jbVar.mo956g();
                        }
                        break;
                    case 3:
                        if (a.f25701a == 2) {
                            this.f25380b = jbVar.m973a();
                            m1293b(true);
                            continue;
                            jbVar.mo956g();
                        }
                        break;
                    case 4:
                        if (a.f25701a == 11) {
                            this.f25376a = jbVar.m976a();
                            continue;
                            jbVar.mo956g();
                        }
                        break;
                    case 5:
                        if (a.f25701a == 11) {
                            this.f25375a = jbVar.m977a();
                            continue;
                            jbVar.mo956g();
                        }
                        break;
                    case 6:
                        if (a.f25701a == 11) {
                            this.f25379b = jbVar.m977a();
                            continue;
                            jbVar.mo956g();
                        }
                        break;
                    case 7:
                        if (a.f25701a == 12) {
                            this.f25374a = new C6559hu();
                            this.f25374a.mo1015a(jbVar);
                            continue;
                            jbVar.mo956g();
                        }
                        break;
                    case 8:
                        if (a.f25701a == 12) {
                            this.f25373a = new C6557hs();
                            this.f25373a.mo1015a(jbVar);
                            continue;
                            jbVar.mo956g();
                        }
                        break;
                }
                C6602je.m951a(jbVar, a.f25701a);
                jbVar.mo956g();
            }
        }
    }

    /* renamed from: a */
    public void m1298a(boolean z) {
        this.f25377a.set(0, z);
    }

    /* renamed from: a */
    public boolean m1308a() {
        return this.f25372a != null;
    }

    /* renamed from: a */
    public boolean m1302a(C6567ib ibVar) {
        if (ibVar == null) {
            return false;
        }
        boolean a = m1308a();
        boolean a2 = ibVar.m1308a();
        if (((a || a2) && (!a || !a2 || !this.f25372a.equals(ibVar.f25372a))) || this.f25378a != ibVar.f25378a || this.f25380b != ibVar.f25380b) {
            return false;
        }
        boolean e = m1290e();
        boolean e2 = ibVar.m1290e();
        if ((e || e2) && (!e || !e2 || !this.f25376a.equals(ibVar.f25376a))) {
            return false;
        }
        boolean f = m1289f();
        boolean f2 = ibVar.m1289f();
        if ((f || f2) && (!f || !f2 || !this.f25375a.equals(ibVar.f25375a))) {
            return false;
        }
        boolean g = m1288g();
        boolean g2 = ibVar.m1288g();
        if ((g || g2) && (!g || !g2 || !this.f25379b.equals(ibVar.f25379b))) {
            return false;
        }
        boolean h = m1287h();
        boolean h2 = ibVar.m1287h();
        if ((h || h2) && (!h || !h2 || !this.f25374a.m1473a(ibVar.f25374a))) {
            return false;
        }
        boolean i = m1286i();
        boolean i2 = ibVar.m1286i();
        if (i || i2) {
            return i && i2 && this.f25373a.m1512a(ibVar.f25373a);
        }
        return true;
    }

    /* renamed from: a */
    public byte[] m1307a() {
        m1300a(C6583ir.m1007a(this.f25376a));
        return this.f25376a.array();
    }

    /* renamed from: b */
    public C6567ib m1295b(String str) {
        this.f25379b = str;
        return this;
    }

    /* renamed from: b */
    public C6567ib m1294b(boolean z) {
        this.f25380b = z;
        m1293b(true);
        return this;
    }

    /* renamed from: b */
    public String m1297b() {
        return this.f25379b;
    }

    @Override // com.xiaomi.push.AbstractC6582iq
    /* renamed from: b */
    public void mo1014b(AbstractC6599jb jbVar) {
        m1309a();
        jbVar.mo966a(f25364a);
        if (this.f25372a != null) {
            jbVar.mo969a(f25363a);
            jbVar.mo26351a(this.f25372a.m1643a());
            jbVar.mo961b();
        }
        jbVar.mo969a(f25365b);
        jbVar.mo962a(this.f25378a);
        jbVar.mo961b();
        jbVar.mo969a(f25366c);
        jbVar.mo962a(this.f25380b);
        jbVar.mo961b();
        if (this.f25376a != null) {
            jbVar.mo969a(f25367d);
            jbVar.mo964a(this.f25376a);
            jbVar.mo961b();
        }
        if (this.f25375a != null && m1289f()) {
            jbVar.mo969a(f25368e);
            jbVar.mo965a(this.f25375a);
            jbVar.mo961b();
        }
        if (this.f25379b != null && m1288g()) {
            jbVar.mo969a(f25369f);
            jbVar.mo965a(this.f25379b);
            jbVar.mo961b();
        }
        if (this.f25374a != null) {
            jbVar.mo969a(f25370g);
            this.f25374a.mo1014b(jbVar);
            jbVar.mo961b();
        }
        if (this.f25373a != null && m1286i()) {
            jbVar.mo969a(f25371h);
            this.f25373a.mo1014b(jbVar);
            jbVar.mo961b();
        }
        jbVar.mo960c();
        jbVar.m974a();
    }

    /* renamed from: b */
    public void m1293b(boolean z) {
        this.f25377a.set(1, z);
    }

    /* renamed from: b */
    public boolean m1296b() {
        return this.f25378a;
    }

    /* renamed from: c */
    public boolean m1292c() {
        return this.f25377a.get(0);
    }

    /* renamed from: d */
    public boolean m1291d() {
        return this.f25377a.get(1);
    }

    /* renamed from: e */
    public boolean m1290e() {
        return this.f25376a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C6567ib)) {
            return m1302a((C6567ib) obj);
        }
        return false;
    }

    /* renamed from: f */
    public boolean m1289f() {
        return this.f25375a != null;
    }

    /* renamed from: g */
    public boolean m1288g() {
        return this.f25379b != null;
    }

    /* renamed from: h */
    public boolean m1287h() {
        return this.f25374a != null;
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: i */
    public boolean m1286i() {
        return this.f25373a != null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("XmPushActionContainer(");
        sb.append("action:");
        EnumC6544hf hfVar = this.f25372a;
        if (hfVar == null) {
            sb.append("null");
        } else {
            sb.append(hfVar);
        }
        sb.append(", ");
        sb.append("encryptAction:");
        sb.append(this.f25378a);
        sb.append(", ");
        sb.append("isRequest:");
        sb.append(this.f25380b);
        sb.append(", ");
        sb.append("pushAction:");
        ByteBuffer byteBuffer = this.f25376a;
        if (byteBuffer == null) {
            sb.append("null");
        } else {
            C6583ir.m1004a(byteBuffer, sb);
        }
        if (m1289f()) {
            sb.append(", ");
            sb.append("appid:");
            String str = this.f25375a;
            if (str == null) {
                str = "null";
            }
            sb.append(str);
        }
        if (m1288g()) {
            sb.append(", ");
            sb.append("packageName:");
            String str2 = this.f25379b;
            if (str2 == null) {
                str2 = "null";
            }
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("target:");
        C6559hu huVar = this.f25374a;
        if (huVar == null) {
            sb.append("null");
        } else {
            sb.append(huVar);
        }
        if (m1286i()) {
            sb.append(", ");
            sb.append("metaInfo:");
            C6557hs hsVar = this.f25373a;
            if (hsVar == null) {
                sb.append("null");
            } else {
                sb.append(hsVar);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
