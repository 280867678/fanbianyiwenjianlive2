package com.xiaomi.push;

import com.amazonaws.services.p092s3.internal.Constants;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.BitSet;

/* renamed from: com.xiaomi.push.ib */
/* loaded from: classes3.dex */
public class C17045ib implements AbstractC17060iq<C17045ib, Object>, Serializable, Cloneable {

    /* renamed from: c */
    private static final C17019hc f54063c = new C17019hc("XmPushActionContainer");

    /* renamed from: d */
    private static final C17008gv f54064d = new C17008gv("", (byte) 8, 1);

    /* renamed from: e */
    private static final C17008gv f54065e = new C17008gv("", (byte) 2, 2);

    /* renamed from: f */
    private static final C17008gv f54066f = new C17008gv("", (byte) 2, 3);

    /* renamed from: g */
    private static final C17008gv f54067g = new C17008gv("", (byte) 11, 4);

    /* renamed from: h */
    private static final C17008gv f54068h = new C17008gv("", (byte) 11, 5);

    /* renamed from: i */
    private static final C17008gv f54069i = new C17008gv("", (byte) 11, 6);

    /* renamed from: j */
    private static final C17008gv f54070j = new C17008gv("", (byte) 12, 7);

    /* renamed from: k */
    private static final C17008gv f54071k = new C17008gv("", (byte) 12, 8);

    /* renamed from: a */
    public EnumC17022hf f54072a;

    /* renamed from: a */
    public C17035hs f54073a;

    /* renamed from: a */
    public C17037hu f54074a;

    /* renamed from: a */
    public String f54075a;

    /* renamed from: a */
    public ByteBuffer f54076a;

    /* renamed from: b */
    public String f54079b;

    /* renamed from: a */
    private BitSet f54077a = new BitSet(2);

    /* renamed from: a */
    public boolean f54078a = true;

    /* renamed from: b */
    public boolean f54080b = true;

    /* renamed from: a */
    public int compareTo(C17045ib ibVar) {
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
        int compareTo = Boolean.valueOf(m20012a()).compareTo(Boolean.valueOf(ibVar.m20012a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m20012a() && (a8 = C17002gq.m20335a(this.f54072a, ibVar.f54072a)) != 0) {
            return a8;
        }
        int compareTo2 = Boolean.valueOf(m19996c()).compareTo(Boolean.valueOf(ibVar.m19996c()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m19996c() && (a7 = C17002gq.m20326a(this.f54078a, ibVar.f54078a)) != 0) {
            return a7;
        }
        int compareTo3 = Boolean.valueOf(m19995d()).compareTo(Boolean.valueOf(ibVar.m19995d()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m19995d() && (a6 = C17002gq.m20326a(this.f54080b, ibVar.f54080b)) != 0) {
            return a6;
        }
        int compareTo4 = Boolean.valueOf(m19994e()).compareTo(Boolean.valueOf(ibVar.m19994e()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (m19994e() && (a5 = C17002gq.m20335a(this.f54076a, ibVar.f54076a)) != 0) {
            return a5;
        }
        int compareTo5 = Boolean.valueOf(m19993f()).compareTo(Boolean.valueOf(ibVar.m19993f()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (m19993f() && (a4 = C17002gq.m20334a(this.f54075a, ibVar.f54075a)) != 0) {
            return a4;
        }
        int compareTo6 = Boolean.valueOf(m19992g()).compareTo(Boolean.valueOf(ibVar.m19992g()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (m19992g() && (a3 = C17002gq.m20334a(this.f54079b, ibVar.f54079b)) != 0) {
            return a3;
        }
        int compareTo7 = Boolean.valueOf(m19991h()).compareTo(Boolean.valueOf(ibVar.m19991h()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (m19991h() && (a2 = C17002gq.m20335a(this.f54074a, ibVar.f54074a)) != 0) {
            return a2;
        }
        int compareTo8 = Boolean.valueOf(m19990i()).compareTo(Boolean.valueOf(ibVar.m19990i()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (!m19990i() || (a = C17002gq.m20335a(this.f54073a, ibVar.f54073a)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public EnumC17022hf m20016a() {
        return this.f54072a;
    }

    /* renamed from: a */
    public C17035hs m20015a() {
        return this.f54073a;
    }

    /* renamed from: a */
    public C17045ib m20010a(EnumC17022hf hfVar) {
        this.f54072a = hfVar;
        return this;
    }

    /* renamed from: a */
    public C17045ib m20009a(C17035hs hsVar) {
        this.f54073a = hsVar;
        return this;
    }

    /* renamed from: a */
    public C17045ib m20008a(C17037hu huVar) {
        this.f54074a = huVar;
        return this;
    }

    /* renamed from: a */
    public C17045ib m20005a(String str) {
        this.f54075a = str;
        return this;
    }

    /* renamed from: a */
    public C17045ib m20004a(ByteBuffer byteBuffer) {
        this.f54076a = byteBuffer;
        return this;
    }

    /* renamed from: a */
    public C17045ib m20003a(boolean z) {
        this.f54078a = z;
        m20002a(true);
        return this;
    }

    /* renamed from: a */
    public String m20014a() {
        return this.f54075a;
    }

    /* renamed from: a */
    public void m20013a() {
        if (this.f54072a == null) {
            throw new C17074jc("Required field 'action' was not present! Struct: " + toString());
        } else if (this.f54076a == null) {
            throw new C17074jc("Required field 'pushAction' was not present! Struct: " + toString());
        } else if (this.f54074a == null) {
            throw new C17074jc("Required field 'target' was not present! Struct: " + toString());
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
                if (!m19996c()) {
                    throw new C17074jc("Required field 'encryptAction' was not found in serialized data! Struct: " + toString());
                } else if (m19995d()) {
                    m20013a();
                    return;
                } else {
                    throw new C17074jc("Required field 'isRequest' was not found in serialized data! Struct: " + toString());
                }
            } else {
                switch (h.f53528c) {
                    case 1:
                        if (h.f53527b == 8) {
                            this.f54072a = EnumC17022hf.m20308a(gzVar.mo19662s());
                            continue;
                            gzVar.mo19669i();
                        }
                        break;
                    case 2:
                        if (h.f53527b == 2) {
                            this.f54078a = gzVar.mo19665p();
                            m20002a(true);
                            continue;
                            gzVar.mo19669i();
                        }
                        break;
                    case 3:
                        if (h.f53527b == 2) {
                            this.f54080b = gzVar.mo19665p();
                            m19997b(true);
                            continue;
                            gzVar.mo19669i();
                        }
                        break;
                    case 4:
                        if (h.f53527b == 11) {
                            this.f54076a = gzVar.mo19630w();
                            continue;
                            gzVar.mo19669i();
                        }
                        break;
                    case 5:
                        if (h.f53527b == 11) {
                            this.f54075a = gzVar.mo19631v();
                            continue;
                            gzVar.mo19669i();
                        }
                        break;
                    case 6:
                        if (h.f53527b == 11) {
                            this.f54079b = gzVar.mo19631v();
                            continue;
                            gzVar.mo19669i();
                        }
                        break;
                    case 7:
                        if (h.f53527b == 12) {
                            this.f54074a = new C17037hu();
                            this.f54074a.mo19720a(gzVar);
                            continue;
                            gzVar.mo19669i();
                        }
                        break;
                    case 8:
                        if (h.f53527b == 12) {
                            this.f54073a = new C17035hs();
                            this.f54073a.mo19720a(gzVar);
                            continue;
                            gzVar.mo19669i();
                        }
                        break;
                }
                C17017ha.m20312a(gzVar, h.f53527b);
                gzVar.mo19669i();
            }
        }
    }

    /* renamed from: a */
    public void m20002a(boolean z) {
        this.f54077a.set(0, z);
    }

    /* renamed from: a */
    public boolean m20012a() {
        return this.f54072a != null;
    }

    /* renamed from: a */
    public boolean m20006a(C17045ib ibVar) {
        if (ibVar == null) {
            return false;
        }
        boolean a = m20012a();
        boolean a2 = ibVar.m20012a();
        if (((a || a2) && (!a || !a2 || !this.f54072a.equals(ibVar.f54072a))) || this.f54078a != ibVar.f54078a || this.f54080b != ibVar.f54080b) {
            return false;
        }
        boolean e = m19994e();
        boolean e2 = ibVar.m19994e();
        if ((e || e2) && (!e || !e2 || !this.f54076a.equals(ibVar.f54076a))) {
            return false;
        }
        boolean f = m19993f();
        boolean f2 = ibVar.m19993f();
        if ((f || f2) && (!f || !f2 || !this.f54075a.equals(ibVar.f54075a))) {
            return false;
        }
        boolean g = m19992g();
        boolean g2 = ibVar.m19992g();
        if ((g || g2) && (!g || !g2 || !this.f54079b.equals(ibVar.f54079b))) {
            return false;
        }
        boolean h = m19991h();
        boolean h2 = ibVar.m19991h();
        if ((h || h2) && (!h || !h2 || !this.f54074a.m20139a(ibVar.f54074a))) {
            return false;
        }
        boolean i = m19990i();
        boolean i2 = ibVar.m19990i();
        if (i || i2) {
            return i && i2 && this.f54073a.m20178a(ibVar.f54073a);
        }
        return true;
    }

    /* renamed from: a */
    public byte[] m20011a() {
        m20004a(C17002gq.m20323c(this.f54076a));
        return this.f54076a.array();
    }

    /* renamed from: b */
    public C17045ib m19999b(String str) {
        this.f54079b = str;
        return this;
    }

    /* renamed from: b */
    public C17045ib m19998b(boolean z) {
        this.f54080b = z;
        m19997b(true);
        return this;
    }

    /* renamed from: b */
    public String m20001b() {
        return this.f54079b;
    }

    @Override // com.xiaomi.push.AbstractC17060iq
    /* renamed from: b */
    public void mo19719b(AbstractC17015gz gzVar) {
        m20013a();
        gzVar.mo19685a(f54063c);
        if (this.f54072a != null) {
            gzVar.mo19688a(f54064d);
            gzVar.mo19690a(this.f54072a.m20309a());
            gzVar.mo19679b();
        }
        gzVar.mo19688a(f54065e);
        gzVar.mo19681a(this.f54078a);
        gzVar.mo19679b();
        gzVar.mo19688a(f54066f);
        gzVar.mo19681a(this.f54080b);
        gzVar.mo19679b();
        if (this.f54076a != null) {
            gzVar.mo19688a(f54067g);
            gzVar.mo19683a(this.f54076a);
            gzVar.mo19679b();
        }
        if (this.f54075a != null && m19993f()) {
            gzVar.mo19688a(f54068h);
            gzVar.mo19684a(this.f54075a);
            gzVar.mo19679b();
        }
        if (this.f54079b != null && m19992g()) {
            gzVar.mo19688a(f54069i);
            gzVar.mo19684a(this.f54079b);
            gzVar.mo19679b();
        }
        if (this.f54074a != null) {
            gzVar.mo19688a(f54070j);
            this.f54074a.mo19719b(gzVar);
            gzVar.mo19679b();
        }
        if (this.f54073a != null && m19990i()) {
            gzVar.mo19688a(f54071k);
            this.f54073a.mo19719b(gzVar);
            gzVar.mo19679b();
        }
        gzVar.mo19677c();
        gzVar.mo19692a();
    }

    /* renamed from: b */
    public void m19997b(boolean z) {
        this.f54077a.set(1, z);
    }

    /* renamed from: b */
    public boolean m20000b() {
        return this.f54078a;
    }

    /* renamed from: c */
    public boolean m19996c() {
        return this.f54077a.get(0);
    }

    /* renamed from: d */
    public boolean m19995d() {
        return this.f54077a.get(1);
    }

    /* renamed from: e */
    public boolean m19994e() {
        return this.f54076a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C17045ib)) {
            return m20006a((C17045ib) obj);
        }
        return false;
    }

    /* renamed from: f */
    public boolean m19993f() {
        return this.f54075a != null;
    }

    /* renamed from: g */
    public boolean m19992g() {
        return this.f54079b != null;
    }

    /* renamed from: h */
    public boolean m19991h() {
        return this.f54074a != null;
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: i */
    public boolean m19990i() {
        return this.f54073a != null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("XmPushActionContainer(");
        sb.append("action:");
        EnumC17022hf hfVar = this.f54072a;
        if (hfVar == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(hfVar);
        }
        sb.append(", ");
        sb.append("encryptAction:");
        sb.append(this.f54078a);
        sb.append(", ");
        sb.append("isRequest:");
        sb.append(this.f54080b);
        sb.append(", ");
        sb.append("pushAction:");
        ByteBuffer byteBuffer = this.f54076a;
        if (byteBuffer == null) {
            sb.append(Constants.f8361n);
        } else {
            C17002gq.m20332a(byteBuffer, sb);
        }
        if (m19993f()) {
            sb.append(", ");
            sb.append("appid:");
            String str = this.f54075a;
            if (str == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str);
            }
        }
        if (m19992g()) {
            sb.append(", ");
            sb.append("packageName:");
            String str2 = this.f54079b;
            if (str2 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str2);
            }
        }
        sb.append(", ");
        sb.append("target:");
        C17037hu huVar = this.f54074a;
        if (huVar == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(huVar);
        }
        if (m19990i()) {
            sb.append(", ");
            sb.append("metaInfo:");
            C17035hs hsVar = this.f54073a;
            if (hsVar == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(hsVar);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
